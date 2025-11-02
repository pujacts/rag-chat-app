package rag.chat.app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DocumentDto {
    private UUID id;
    private String filename;
    private Long fileSize;
    private Integer pageCount;
    private LocalDateTime uploadedAt;
}
