package rag.chat.app.controller;

import io.github.bucket4j.Bucket;
import io.github.bucket4j.ConsumptionProbe;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rag.chat.app.dto.MessageCreateRequest;
import rag.chat.app.dto.MessageDto;
import rag.chat.app.dto.MessagePaginatedResponse;
import rag.chat.app.entity.ChatMessage;
import rag.chat.app.mapper.MessageMapper;
import rag.chat.app.service.ChatService;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sessions/{sessionId}/messages")
public class MessageController {

    private final ChatService chatService;
    private final Bucket bucket;
    private final MessageMapper mapper;

    public MessageController(ChatService chatService,
                             Bucket bucket,
                             MessageMapper mapper) {
        this.chatService = chatService;
        this.bucket = bucket;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<MessageDto> addMessage(
            HttpServletRequest httpRequest,
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            @Valid @RequestBody MessageCreateRequest request) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        ChatMessage message = chatService.addMessage(sessionId, userId, request);
        return ResponseEntity.ok(mapper.toDto(message));
    }

    @GetMapping
    public ResponseEntity<MessagePaginatedResponse> getMessages(
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "50") int limit,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        // protect against invalid limit (avoid division by zero)
        int safeLimit = (limit <= 0) ? 50 : limit;
        int page = (safeLimit > 0) ? (skip / safeLimit) : 0;

        MessagePaginatedResponse response = chatService.getMessages(sessionId, userId, skip, safeLimit);
        return ResponseEntity.ok(response);
    }


    private boolean tryConsumeToken() {
        ConsumptionProbe probe = bucket.tryConsumeAndReturnRemaining(1);
        return probe.isConsumed();
    }
}