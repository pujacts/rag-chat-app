package rag.chat.app.service;

import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.service.OpenAiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import rag.chat.app.config.AppConfig;

//import javax.annotation.PreDestroy;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class OpenAIService {

    private final AppConfig appConfig;
    private final OpenAiService openAiService;

    public OpenAIService(AppConfig appConfig) {
        this.appConfig = appConfig;
        // Initialize service once during bean creation
        this.openAiService = new OpenAiService(
                appConfig.getOpenai().getApiKey(),
                Duration.ofSeconds(60)
        );
        log.info("OpenAI service initialized with model: {}", appConfig.getOpenai().getModel());
    }

    public String getChatResponse(String message,
                                  List<ChatMessage> conversationHistory,
                                  Double temperature,
                                  Integer maxTokens) {
        try {
            List<ChatMessage> messages = buildMessageList(message, conversationHistory);

            ChatCompletionRequest request = ChatCompletionRequest.builder()
                    .model(appConfig.getOpenai().getModel())
                    .messages(messages)
                    .temperature(temperature != null ? temperature : appConfig.getOpenai().getTemperature())
                    .maxTokens(maxTokens != null ? maxTokens : appConfig.getOpenai().getMaxTokens())
                    .build();

            String response = openAiService.createChatCompletion(request)
                    .getChoices()
                    .get(0)
                    .getMessage()
                    .getContent();

            log.debug("Successfully received response from OpenAI");
            return response;

        } catch (Exception e) {
            log.error("Error calling OpenAI API: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to get response from OpenAI: " + e.getMessage(), e);
        }
    }

    public float[] getEmbedding(String text) {
        try {
            com.theokanning.openai.embedding.EmbeddingRequest request =
                    com.theokanning.openai.embedding.EmbeddingRequest.builder()
                            .model("text-embedding-ada-002")
                            .input(List.of(text))
                            .build();

            List<Double> embedding = openAiService.createEmbeddings(request)
                    .getData()
                    .get(0)
                    .getEmbedding();

            return convertToFloatArray(embedding);

        } catch (Exception e) {
            log.error("Error getting embedding from OpenAI: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to get embedding: " + e.getMessage(), e);
        }
    }

    private List<ChatMessage> buildMessageList(String message, List<ChatMessage> conversationHistory) {
        List<ChatMessage> messages = new ArrayList<>();

        // Add system message
        messages.add(new ChatMessage(
                "system",
                "You are a helpful assistant. Provide clear, concise, and helpful responses."
        ));

        // Add conversation history
        if (conversationHistory != null && !conversationHistory.isEmpty()) {
            messages.addAll(conversationHistory);
        }

        // Add current message
        messages.add(new ChatMessage("user", message));

        return messages;
    }

    private float[] convertToFloatArray(List<Double> embedding) {
        float[] floatEmbedding = new float[embedding.size()];
        for (int i = 0; i < embedding.size(); i++) {
            floatEmbedding[i] = embedding.get(i).floatValue();
        }
        return floatEmbedding;
    }

/*    @PreDestroy
    public void cleanup() {
        try {
            if (openAiService != null) {
                openAiService.shutdownExecutor();
                log.info("OpenAI service shutdown successfully");
            }
        } catch (Exception e) {
            log.error("Error shutting down OpenAI service: {}", e.getMessage(), e);
        }
    }*/
}