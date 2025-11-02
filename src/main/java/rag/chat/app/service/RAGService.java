package rag.chat.app.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import rag.chat.app.entity.ChatMessage;
import rag.chat.app.entity.DocumentChunk;
import rag.chat.app.repository.DocumentChunkRepository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
@RequiredArgsConstructor
public class RAGService {

    private final OpenAIService openAIService;
    private final DocumentChunkRepository chunkRepository;

    // Simple in-memory conversation memory (in production, use Redis)
    private final Map<String, List<ChatMessage>> sessionMemory = new ConcurrentHashMap<>();

    public Map<String, Object> queryWithRAG(UUID sessionId, String query, boolean useMemory) {
        try {
            // Get similar document chunks
            float[] queryEmbedding = openAIService.getEmbedding(query);
            String embeddingStr = convertEmbeddingToString(queryEmbedding);

            List<DocumentChunk> similarChunks = chunkRepository.findSimilarChunks(
                    sessionId, embeddingStr, 5
            );

            if (similarChunks.isEmpty()) {
                return Map.of(
                        "answer", "No relevant information found in the documents.",
                        "sources", List.of()
                );
            }

            // Build context from chunks
            StringBuilder context = new StringBuilder();
            List<Map<String, Object>> sources = new ArrayList<>();

            for (DocumentChunk chunk : similarChunks) {
                context.append("From document: ").append(chunk.getDocument().getFilename()).append("\n");
                context.append("Content: ").append(chunk.getContent()).append("\n\n");

                sources.add(Map.of(
                        "filename", chunk.getDocument().getFilename(),
                        "content", chunk.getContent().length() > 200 ?
                                chunk.getContent().substring(0, 200) + "..." : chunk.getContent(),
                        "similarity", "N/A" // PGVector similarity calculation would go here
                ));
            }

            // Get conversation history if using memory
            List<com.theokanning.openai.completion.chat.ChatMessage> conversationHistory = null;
            if (useMemory) {
                conversationHistory = getConversationHistory(sessionId.toString());
            }

            // Build enhanced prompt
            String enhancedPrompt = buildEnhancedPrompt(context.toString(), query, conversationHistory);

            // Get AI response
            String answer = openAIService.getChatResponse(enhancedPrompt, conversationHistory, 0.7, 1000);

            // Update memory
            if (useMemory) {
                updateMemory(sessionId.toString(), query, answer);
            }

            return Map.of(
                    "answer", answer,
                    "sources", sources
            );

        } catch (Exception e) {
            log.error("Error in RAG query: {}", e.getMessage(), e);
            return Map.of(
                    "answer", "Sorry, I encountered an error while processing your question.",
                    "sources", List.of()
            );
        }
    }

    private String buildEnhancedPrompt(String context, String query,
                                       List<com.theokanning.openai.completion.chat.ChatMessage> history) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("Context from documents:\n");
        prompt.append(context);
        prompt.append("\n\nQuestion: ").append(query);
        prompt.append("\n\nPlease answer the question based on the context provided above. ");
        prompt.append("If the answer cannot be found in the context, say so clearly.");

        return prompt.toString();
    }

    private List<com.theokanning.openai.completion.chat.ChatMessage> getConversationHistory(String sessionId) {
        List<ChatMessage> memory = sessionMemory.getOrDefault(sessionId, new ArrayList<>());
        List<com.theokanning.openai.completion.chat.ChatMessage> history = new ArrayList<>();

        for (ChatMessage msg : memory) {
            String role = msg.getSender() == ChatMessage.SenderType.USER ? "user" : "assistant";
            history.add(new com.theokanning.openai.completion.chat.ChatMessage(role, msg.getContent()));
        }

        return history;
    }

    private void updateMemory(String sessionId, String userMessage, String aiResponse) {
        List<ChatMessage> memory = sessionMemory.computeIfAbsent(sessionId, k -> new ArrayList<>());

        // Add user message
        ChatMessage userMsg = new ChatMessage();
        userMsg.setSender(ChatMessage.SenderType.USER);
        userMsg.setContent(userMessage);
        memory.add(userMsg);

        // Add AI response
        ChatMessage aiMsg = new ChatMessage();
        aiMsg.setSender(ChatMessage.SenderType.ASSISTANT);
        aiMsg.setContent(aiResponse);
        memory.add(aiMsg);

        // Keep only last 10 exchanges (20 messages)
        if (memory.size() > 20) {
            sessionMemory.put(sessionId, new ArrayList<>(memory.subList(memory.size() - 20, memory.size())));
        }
    }

    public void clearMemory(String sessionId) {
        sessionMemory.remove(sessionId.toString());
    }

    private String convertEmbeddingToString(float[] embedding) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < embedding.length; i++) {
            if (i > 0) sb.append(",");
            sb.append(embedding[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}
