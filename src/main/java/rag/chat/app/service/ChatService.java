package rag.chat.app.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rag.chat.app.dto.MessageDto;
import rag.chat.app.dto.SessionDto;
import rag.chat.app.entity.ChatMessage;
import rag.chat.app.entity.ChatSession;
import rag.chat.app.repository.ChatMessageRepository;
import rag.chat.app.repository.ChatSessionRepository;
import rag.chat.app.repository.DocumentRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ChatService {

    private final ChatSessionRepository sessionRepository;
    private final ChatMessageRepository messageRepository;
    private final DocumentRepository documentRepository;

    public ChatSession createSession(SessionDto.CreateRequest request) {
        ChatSession session = new ChatSession();
        session.setUserId(request.getUserId());
        session.setTitle(request.getTitle());

        ChatSession savedSession = sessionRepository.save(session);
        log.info("Created new chat session: {} for user: {}", savedSession.getId(), request.getUserId());
        return savedSession;
    }

    @Transactional(readOnly = true)
    public List<ChatSession> getSessionsByUserId(String userId) {
        return sessionRepository.findByUserIdOrderByUpdatedAtDesc(userId);
    }

    @Transactional(readOnly = true)
    public ChatSession getSession(UUID sessionId, String userId) {
        return sessionRepository.findByIdAndUserId(sessionId, userId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }

    public ChatSession updateSession(UUID sessionId, String userId, SessionDto.UpdateRequest request) {
        ChatSession session = getSession(sessionId, userId);
        if (request.getTitle() != null) {
            session.setTitle(request.getTitle());
        }
        return sessionRepository.save(session);
    }

    public void toggleFavorite(UUID sessionId, String userId) {
        int updated = sessionRepository.toggleFavorite(sessionId, userId);
        if (updated == 0) {
            throw new RuntimeException("Session not found");
        }
        log.info("Toggled favorite for session: {}", sessionId);
    }

    public void deleteSession(UUID sessionId, String userId) {
        if (!sessionRepository.existsByIdAndUserId(sessionId, userId)) {
            throw new RuntimeException("Session not found");
        }
        sessionRepository.deleteById(sessionId);
        log.info("Deleted session: {}", sessionId);
    }

    public ChatMessage addMessage(UUID sessionId, String userId, MessageDto.CreateRequest request) {
        ChatSession session = getSession(sessionId, userId);

        ChatMessage message = new ChatMessage();
        message.setSession(session);
        message.setSender(request.getSender());
        message.setContent(request.getContent());
        message.setContextMetadata(request.getContextMetadata());

        ChatMessage savedMessage = messageRepository.save(message);
        log.info("Added message to session: {}", sessionId);
        return savedMessage;
    }

    @Transactional(readOnly = true)
    public MessageDto.PaginatedResponse getMessages(UUID sessionId, String userId, int skip, int limit) {
        // Verify session belongs to user
        getSession(sessionId, userId);

        Pageable pageable = PageRequest.of(skip / limit, limit);
        Page<ChatMessage> messagePage = messageRepository.findBySessionIdOrderByCreatedAtAsc(sessionId, pageable);

        List<MessageDto> messages = messagePage.getContent().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        MessageDto.PaginatedResponse response = new MessageDto.PaginatedResponse();
        response.setMessages(messages);
        response.setTotal(messagePage.getTotalElements());
        response.setSkip(skip);
        response.setLimit(limit);

        return response;
    }

    @Transactional(readOnly = true)
    public List<ChatMessage> getRecentMessages(UUID sessionId, int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return messageRepository.findRecentMessages(sessionId, pageable);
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

    public boolean sessionHasDocuments(UUID sessionId) {
        return documentRepository.existsBySessionId(sessionId);
    }
}