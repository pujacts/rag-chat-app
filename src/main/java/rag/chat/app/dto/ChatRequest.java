package rag.chat.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Map;
import java.util.Objects;

@Schema(name = "ChatRequest", description = "Request payload for chat endpoint")
public class ChatRequest {

    @Schema(description = "User message to send to the AI")
    private String message;

    @Schema(description = "Sampling temperature for generation", defaultValue = "0.7")
    private Double temperature = 0.7;

    @Schema(description = "Maximum tokens allowed for the response")
    private Integer maxTokens;

    @Schema(description = "Whether to use RAG (retrieval-augmented generation)")
    private Boolean useRag = false;

    @Schema(description = "Context metadata sent with the request")
    private Map<String, Object> context;

    public ChatRequest() {
    }

    private ChatRequest(Builder builder) {
        this.message = builder.message;
        this.temperature = builder.temperature;
        this.maxTokens = builder.maxTokens;
        this.useRag = builder.useRag;
        this.context = builder.context;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Integer getMaxTokens() {
        return maxTokens;
    }

    public void setMaxTokens(Integer maxTokens) {
        this.maxTokens = maxTokens;
    }

    public Boolean getUseRag() {
        return useRag;
    }

    public void setUseRag(Boolean useRag) {
        this.useRag = useRag;
    }

    public Map<String, Object> getContext() {
        return context;
    }

    public void setContext(Map<String, Object> context) {
        this.context = context;
    }

    public static final class Builder {
        private String message;
        private Double temperature = 0.7;
        private Integer maxTokens;
        private Boolean useRag = false;
        private Map<String, Object> context;

        private Builder() {
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder temperature(Double temperature) {
            this.temperature = temperature;
            return this;
        }

        public Builder maxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }

        public Builder useRag(Boolean useRag) {
            this.useRag = useRag;
            return this;
        }

        public Builder context(Map<String, Object> context) {
            this.context = context;
            return this;
        }

        public ChatRequest build() {
            return new ChatRequest(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChatRequest that = (ChatRequest) o;
        return Objects.equals(message, that.message) &&
                Objects.equals(temperature, that.temperature) &&
                Objects.equals(maxTokens, that.maxTokens) &&
                Objects.equals(useRag, that.useRag) &&
                Objects.equals(context, that.context);
    }

    @Override
    public int hashCode() {
        return Objects.hash(message, temperature, maxTokens, useRag, context);
    }

    @Override
    public String toString() {
        return "ChatRequest{" +
                "message='" + message + '\'' +
                ", temperature=" + temperature +
                ", maxTokens=" + maxTokens +
                ", useRag=" + useRag +
                ", context=" + context +
                '}';
    }
}

