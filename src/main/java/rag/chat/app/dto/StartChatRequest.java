package rag.chat.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import rag.chat.app.entity.ChatMessage;

import java.util.Map;

@Schema(name = "StartChatRequest", description = "Payload to start a session and optionally send the first message")
public class StartChatRequest {

    @Schema(description = "Session title")
    private String title;

    @Schema(description = "Initial message content")
    private String initialMessage;

    @Schema(description = "Whether to use RAG for the initial message")
    private Boolean useRag = false;

    @Schema(description = "Context metadata for the initial message")
    private Map<String, Object> context;

    public StartChatRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInitialMessage() {
        return initialMessage;
    }

    public void setInitialMessage(String initialMessage) {
        this.initialMessage = initialMessage;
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
}

