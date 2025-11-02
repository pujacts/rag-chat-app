package rag.chat.app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import rag.chat.app.entity.ChatMessage;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Schema(name = "MessageDto", description = "Data transfer object for chat messages")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageDto {

    @Schema(description = "Message id")
    private UUID id;

    @Schema(description = "Session id this message belongs to")
    private UUID sessionId;

    @Schema(description = "Sender of the message")
    private ChatMessage.SenderType sender;

    @Schema(description = "Message content")
    private String content;

    @Schema(description = "Context metadata")
    private Map<String, Object> contextMetadata;

    @Schema(description = "Creation timestamp")
    private LocalDateTime createdAt;

    public MessageDto() {
    }

    private MessageDto(Builder b) {
        this.id = b.id;
        this.sessionId = b.sessionId;
        this.sender = b.sender;
        this.content = b.content;
        this.contextMetadata = b.contextMetadata;
        this.createdAt = b.createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getSessionId() {
        return sessionId;
    }

    public void setSessionId(UUID sessionId) {
        this.sessionId = sessionId;
    }

    public ChatMessage.SenderType getSender() {
        return sender;
    }

    public void setSender(ChatMessage.SenderType sender) {
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Map<String, Object> getContextMetadata() {
        return contextMetadata;
    }

    public void setContextMetadata(Map<String, Object> contextMetadata) {
        this.contextMetadata = contextMetadata;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static final class Builder {
        private UUID id;
        private UUID sessionId;
        private ChatMessage.SenderType sender;
        private String content;
        private Map<String, Object> contextMetadata;
        private LocalDateTime createdAt;

        private Builder() {
        }

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder sessionId(UUID sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder sender(ChatMessage.SenderType sender) {
            this.sender = sender;
            return this;
        }

        public Builder content(String content) {
            this.content = content;
            return this;
        }

        public Builder contextMetadata(Map<String, Object> contextMetadata) {
            this.contextMetadata = contextMetadata;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public MessageDto build() {
            return new MessageDto(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MessageDto that = (MessageDto) o;
        return Objects.equals(id, that.id) && Objects.equals(sessionId, that.sessionId) && sender == that.sender && Objects.equals(content, that.content) && Objects.equals(contextMetadata, that.contextMetadata) && Objects.equals(createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sessionId, sender, content, contextMetadata, createdAt);
    }

    @Override
    public String toString() {
        return "MessageDto{" +
                "id=" + id +
                ", sessionId=" + sessionId +
                ", sender=" + sender +
                ", content='" + content + '\'' +
                ", contextMetadata=" + contextMetadata +
                ", createdAt=" + createdAt +
                '}';
    }
}
