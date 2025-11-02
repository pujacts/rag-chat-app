package rag.chat.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;
import java.util.Objects;

@Schema(name = "MessagePaginatedResponse", description = "Paginated response for messages")
public class MessagePaginatedResponse {

    @Schema(description = "List of messages")
    private List<MessageDto> messages;

    @Schema(description = "Total number of messages matching query")
    private long total;

    @Schema(description = "Skip offset")
    private int skip;

    @Schema(description = "Limit per page")
    private int limit;

    public MessagePaginatedResponse() {
    }

    private MessagePaginatedResponse(Builder b) {
        this.messages = b.messages;
        this.total = b.total;
        this.skip = b.skip;
        this.limit = b.limit;
    }

    public static Builder builder() {
        return new Builder();
    }

    public List<MessageDto> getMessages() {
        return messages;
    }

    public void setMessages(List<MessageDto> messages) {
        this.messages = messages;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public int getSkip() {
        return skip;
    }

    public void setSkip(int skip) {
        this.skip = skip;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public static final class Builder {
        private java.util.List<MessageDto> messages;
        private long total;
        private int skip;
        private int limit;

        private Builder() {
        }

        public Builder messages(java.util.List<MessageDto> messages) {
            this.messages = messages;
            return this;
        }

        public Builder total(long total) {
            this.total = total;
            return this;
        }

        public Builder skip(int skip) {
            this.skip = skip;
            return this;
        }

        public Builder limit(int limit) {
            this.limit = limit;
            return this;
        }

        public MessagePaginatedResponse build() {
            return new MessagePaginatedResponse(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MessagePaginatedResponse that = (MessagePaginatedResponse) o;
        return total == that.total && skip == that.skip && limit == that.limit && Objects.equals(messages, that.messages);
    }

    @Override
    public int hashCode() {
        return Objects.hash(messages, total, skip, limit);
    }

    @Override
    public String toString() {
        return "MessagePaginatedResponse{" +
                "messages=" + messages +
                ", total=" + total +
                ", skip=" + skip +
                ", limit=" + limit +
                '}';
    }
}

