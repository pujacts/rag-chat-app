package rag.chat.app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SessionDto {
    private UUID id;
    private String userId;
    private String title;
    private boolean favorite;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean hasDocuments;

    @Data
    public static class CreateRequest {
        private String userId;
        private String title;
    }

    @Data
    public static class UpdateRequest {
        private String title;
    }
}
