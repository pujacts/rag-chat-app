package rag.chat.app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Schema(name = "DocumentDto", description = "Metadata for uploaded document files")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DocumentDto {

    @Schema(description = "Document unique identifier")
    private UUID id;

    @Schema(description = "Original filename")
    private String filename;

    @Schema(description = "Size of the file in bytes")
    private Long fileSize;

    @Schema(description = "Number of pages in the document")
    private Integer pageCount;

    @Schema(description = "Timestamp when the document was uploaded")
    private LocalDateTime uploadedAt;

    public DocumentDto() {
    }

    private DocumentDto(Builder b) {
        this.id = b.id;
        this.filename = b.filename;
        this.fileSize = b.fileSize;
        this.pageCount = b.pageCount;
        this.uploadedAt = b.uploadedAt;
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

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public static final class Builder {
        private UUID id;
        private String filename;
        private Long fileSize;
        private Integer pageCount;
        private LocalDateTime uploadedAt;

        private Builder() {
        }

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder filename(String filename) {
            this.filename = filename;
            return this;
        }

        public Builder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        public Builder pageCount(Integer pageCount) {
            this.pageCount = pageCount;
            return this;
        }

        public Builder uploadedAt(LocalDateTime uploadedAt) {
            this.uploadedAt = uploadedAt;
            return this;
        }

        public DocumentDto build() {
            return new DocumentDto(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DocumentDto that = (DocumentDto) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(filename, that.filename) &&
                Objects.equals(fileSize, that.fileSize) &&
                Objects.equals(pageCount, that.pageCount) &&
                Objects.equals(uploadedAt, that.uploadedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, filename, fileSize, pageCount, uploadedAt);
    }

    @Override
    public String toString() {
        return "DocumentDto{" +
                "id=" + id +
                ", filename='" + filename + '\'' +
                ", fileSize=" + fileSize +
                ", pageCount=" + pageCount +
                ", uploadedAt=" + uploadedAt +
                '}';
    }
}
