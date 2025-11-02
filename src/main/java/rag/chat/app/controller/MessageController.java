package rag.chat.app.controller;

import io.github.bucket4j.Bucket;
import io.github.bucket4j.ConsumptionProbe;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rag.chat.app.dto.MessageDto;
import rag.chat.app.entity.ChatMessage;
import rag.chat.app.service.ChatService;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sessions/{sessionId}/messages")
@RequiredArgsConstructor
public class MessageController {

    private final ChatService chatService;
    private final Bucket bucket;

    @PostMapping
    public ResponseEntity<MessageDto> addMessage(
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            @RequestBody MessageDto.CreateRequest request,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        ChatMessage message = chatService.addMessage(sessionId, userId, request);
        return ResponseEntity.ok(convertToDto(message));
    }

    @GetMapping
    public ResponseEntity<MessageDto.PaginatedResponse> getMessages(
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "50") int limit,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        MessageDto.PaginatedResponse response = chatService.getMessages(sessionId, userId, skip, limit);
        return ResponseEntity.ok(response);
    }

    private MessageDto convertToDto(ChatMessage message) {
        MessageDto dto = new MessageDto();
        dto.setId(message.getId());
        dto.setSessionId(message.getSession().getId());
        dto.setSender(message.getSender());
        dto.setContent(message.getContent());
        dto.setContextMetadata(message.getContextMetadata());
        dto.setCreatedAt(message.getCreatedAt());
        return dto;
    }

    private boolean tryConsumeToken() {
        ConsumptionProbe probe = bucket.tryConsumeAndReturnRemaining(1);
        return probe.isConsumed();
    }
}