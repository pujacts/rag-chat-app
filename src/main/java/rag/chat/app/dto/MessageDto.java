package rag.chat.app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import rag.chat.app.entity.ChatMessage;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageDto {
    private UUID id;
    private UUID sessionId;
    private ChatMessage.SenderType sender;
    private String content;
    private Map<String, Object> contextMetadata;
    private LocalDateTime createdAt;

    @Data
    public static class CreateRequest {
        private ChatMessage.SenderType sender;
        private String content;
        private Map<String, Object> contextMetadata;
    }

    @Data
    public static class PaginatedResponse {
        private java.util.List<MessageDto> messages;
        private long total;
        private int skip;
        private int limit;
    }
}
