package rag.chat.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import rag.chat.app.entity.ChatMessage;

import java.util.Map;
import java.util.Objects;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(name = "MessageCreateRequest", description = "Payload sent when creating a message")
public class MessageCreateRequest {

    @Schema(description = "Sender of the message")
    @NotNull(message = "sender is required")
    private ChatMessage.SenderType sender;

    @Schema(description = "Message content")
    @NotBlank(message = "content must not be blank")
    private String content;

    @Schema(description = "Context metadata")
    private Map<String, Object> contextMetadata;

    public MessageCreateRequest() {
    }

    private MessageCreateRequest(Builder b) {
        this.sender = b.sender;
        this.content = b.content;
        this.contextMetadata = b.contextMetadata;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {
        private ChatMessage.SenderType sender;
        private String content;
        private Map<String, Object> contextMetadata;

        private Builder() {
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

        public MessageCreateRequest build() {
            return new MessageCreateRequest(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MessageCreateRequest that = (MessageCreateRequest) o;
        return sender == that.sender && Objects.equals(content, that.content) && Objects.equals(contextMetadata, that.contextMetadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sender, content, contextMetadata);
    }

    @Override
    public String toString() {
        return "MessageCreateRequest{" +
                "sender=" + sender +
                ", content='" + content + '\'' +
                ", contextMetadata=" + contextMetadata +
                '}';
    }
}
