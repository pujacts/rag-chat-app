package rag.chat.app.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rag.chat.app.dto.ChatDto;
import rag.chat.app.dto.MessageDto;
import rag.chat.app.entity.ChatMessage;
import rag.chat.app.service.ChatService;
import rag.chat.app.service.RAGService;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sessions/{sessionId}/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final RAGService ragService;
   // private final Bucket bucket;

    @PostMapping
    public ResponseEntity<ChatDto.Response> chat(
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            @RequestBody ChatDto.Request request,
            HttpServletRequest httpRequest) {

/*        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }*/

        try {
            // Save user message
            MessageDto.CreateRequest userMessage = new MessageDto.CreateRequest();
            userMessage.setSender(ChatMessage.SenderType.USER);
            userMessage.setContent(request.getMessage());
            userMessage.setContextMetadata(request.getContext());

            chatService.addMessage(sessionId, userId, userMessage);

            ChatDto.Response response = new ChatDto.Response();
            response.setUserMessage(request.getMessage());
            response.setSessionId(sessionId.toString());

            // Check if we should use RAG
            if (request.getUseRag() && chatService.sessionHasDocuments(sessionId)) {
                Map<String, Object> ragResult = ragService.queryWithRAG(
                        sessionId, request.getMessage(), true
                );

                response.setAiResponse((String) ragResult.get("answer"));
                response.setSources((List<Map<String, Object>>) ragResult.get("sources"));

                // Save AI response with sources
                MessageDto.CreateRequest aiMessage = new MessageDto.CreateRequest();
                aiMessage.setSender(ChatMessage.SenderType.ASSISTANT);
                aiMessage.setContent(response.getAiResponse());
                aiMessage.setContextMetadata(Map.of(
                        "type", "rag_response",
                        "sources", ragResult.get("sources")
                ));

                chatService.addMessage(sessionId, userId, aiMessage);

            } else {
                // Regular chat without RAG
                // This would need integration with OpenAI service
                // For now, return a placeholder response
                response.setAiResponse("This is a placeholder response. RAG is not enabled or no documents available.");

                MessageDto.CreateRequest aiMessage = new MessageDto.CreateRequest();
                aiMessage.setSender(ChatMessage.SenderType.ASSISTANT);
                aiMessage.setContent(response.getAiResponse());
                aiMessage.setContextMetadata(Map.of("type", "chat"));

                chatService.addMessage(sessionId, userId, aiMessage);
            }

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

/*    private boolean tryConsumeToken() {
        ConsumptionProbe probe = bucket.tryConsumeAndReturnRemaining(1);
        return probe.isConsumed();
    }*/
}
