package rag.chat.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Collections;

@Schema(name = "ChatResponse", description = "Response payload returned by chat endpoint")
public class ChatResponse {

    @Schema(description = "Original user message")
    private String userMessage;

    @Schema(description = "AI generated response")
    private String aiResponse;

    @Schema(description = "Session identifier")
    private String sessionId;

    @Schema(description = "List of source documents or metadata used as evidence")
    private List<Map<String, Object>> sources;

    public ChatResponse() {
    }

    private ChatResponse(Builder b) {
        this.userMessage = b.userMessage;
        this.aiResponse = b.aiResponse;
        this.sessionId = b.sessionId;
        this.sources = b.sources == null ? null : new ArrayList<>(b.sources);
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getUserMessage() {
        return userMessage;
    }

    public void setUserMessage(String userMessage) {
        this.userMessage = userMessage;
    }

    public String getAiResponse() {
        return aiResponse;
    }

    public void setAiResponse(String aiResponse) {
        this.aiResponse = aiResponse;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public List<Map<String, Object>> getSources() {
        return sources == null ? Collections.emptyList() : Collections.unmodifiableList(sources);
    }

    public void setSources(List<Map<String, Object>> sources) {
        this.sources = sources == null ? null : new ArrayList<>(sources);
    }

    public static final class Builder {
        private String userMessage;
        private String aiResponse;
        private String sessionId;
        private List<Map<String, Object>> sources;

        private Builder() {
        }

        public Builder userMessage(String userMessage) {
            this.userMessage = userMessage;
            return this;
        }

        public Builder aiResponse(String aiResponse) {
            this.aiResponse = aiResponse;
            return this;
        }

        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder sources(List<Map<String, Object>> sources) {
            this.sources = sources;
            return this;
        }

        public ChatResponse build() {
            return new ChatResponse(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChatResponse that = (ChatResponse) o;
        return Objects.equals(userMessage, that.userMessage) &&
                Objects.equals(aiResponse, that.aiResponse) &&
                Objects.equals(sessionId, that.sessionId) &&
                Objects.equals(sources, that.sources);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userMessage, aiResponse, sessionId, sources);
    }

    @Override
    public String toString() {
        return "ChatResponse{" +
                "userMessage='" + userMessage + '\'' +
                ", aiResponse='" + aiResponse + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", sources=" + sources +
                '}';
    }
}

