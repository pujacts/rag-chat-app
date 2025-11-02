package rag.chat.app.controller;

import io.github.bucket4j.Bucket;
import io.github.bucket4j.ConsumptionProbe;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rag.chat.app.dto.*;
import rag.chat.app.entity.ChatSession;
import rag.chat.app.service.ChatService;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/sessions")
public class SessionController {

    private final ChatService chatService;
    private final Bucket bucket;

    public SessionController(ChatService chatService,
                             Bucket bucket) {
        this.chatService = chatService;
        this.bucket = bucket;
    }

    @PostMapping
    public ResponseEntity<SessionDto> createSession(
            @RequestBody SessionCreateRequest request,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        ChatSession session = chatService.createSession(request);
        return ResponseEntity.ok(convertToDto(session));
    }

    @PostMapping("/start")
    public ResponseEntity<SessionDto> startSessionAndMessage(
            @RequestParam String userId,
            @RequestBody StartChatRequest request,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        // create session
        SessionCreateRequest createReq = SessionCreateRequest.builder()
                .userId(userId)
                .title(request.getTitle())
                .build();

        ChatSession session = chatService.createSession(createReq);

        // optionally add the initial user message
        if (request.getInitialMessage() != null && !request.getInitialMessage().isBlank()) {
            MessageCreateRequest msgReq = MessageCreateRequest.builder()
                    .sender(ChatMessage.SenderType.USER)
                    .content(request.getInitialMessage())
                    .contextMetadata(request.getContext())
                    .build();

            chatService.addMessage(session.getId(), userId, msgReq);
        }

        return ResponseEntity.ok(convertToDto(session));
    }

    @GetMapping
    public ResponseEntity<List<SessionDto>> listSessions(
            @RequestParam String userId,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        List<ChatSession> sessions = chatService.getSessionsByUserId(userId);
        List<SessionDto> sessionDtos = sessions.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(sessionDtos);
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<SessionDto> getSession(
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        ChatSession session = chatService.getSession(sessionId, userId);
        return ResponseEntity.ok(convertToDto(session));
    }

    @PutMapping("/{sessionId}")
    public ResponseEntity<SessionDto> updateSession(
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            @RequestBody SessionUpdateRequest request,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        ChatSession session = chatService.updateSession(sessionId, userId, request);
        return ResponseEntity.ok(convertToDto(session));
    }

    @PatchMapping("/{sessionId}/favorite")
    public ResponseEntity<Void> toggleFavorite(
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        chatService.toggleFavorite(sessionId, userId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{sessionId}")
    public ResponseEntity<Void> deleteSession(
            @PathVariable UUID sessionId,
            @RequestParam String userId,
            HttpServletRequest httpRequest) {

        if (!tryConsumeToken()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }

        chatService.deleteSession(sessionId, userId);
        return ResponseEntity.ok().build();
    }

    private SessionDto convertToDto(ChatSession session) {
        SessionDto dto = new SessionDto();
        dto.setId(session.getId());
        dto.setUserId(session.getUserId());
        dto.setTitle(session.getTitle());
        dto.setFavorite(session.isFavorite());
        dto.setCreatedAt(session.getCreatedAt());
        dto.setUpdatedAt(session.getUpdatedAt());
        dto.setHasDocuments(!session.getDocuments().isEmpty());
        return dto;
    }

    private boolean tryConsumeToken() {
        ConsumptionProbe probe = bucket.tryConsumeAndReturnRemaining(1);
        return probe.isConsumed();
    }
}
