package rag.chat.app.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ChatDto {

    @Data
    public static class Request {
        private String message;
        private Double temperature = 0.7;
        private Integer maxTokens;
        private Boolean useRag = false;
        private Map<String, Object> context;
    }

    @Data
    public static class Response {
        private String userMessage;
        private String aiResponse;
        private String sessionId;
        private List<Map<String, Object>> sources;
    }
}
