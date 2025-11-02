package rag.chat.app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Schema(name = "SessionDto", description = "Represents a chat session")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SessionDto {

    @Schema(description = "Session id")
    private UUID id;

    @Schema(description = "User id who owns the session")
    private String userId;

    @Schema(description = "Session title")
    private String title;

    @Schema(description = "Whether the session is favorited")
    private boolean favorite;

    @Schema(description = "Creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp")
    private LocalDateTime updatedAt;

    @Schema(description = "Whether session contains documents")
    private boolean hasDocuments;

    public SessionDto() {
    }

    private SessionDto(Builder b) {
        this.id = b.id;
        this.userId = b.userId;
        this.title = b.title;
        this.favorite = b.favorite;
        this.createdAt = b.createdAt;
        this.updatedAt = b.updatedAt;
        this.hasDocuments = b.hasDocuments;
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

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isHasDocuments() {
        return hasDocuments;
    }

    public void setHasDocuments(boolean hasDocuments) {
        this.hasDocuments = hasDocuments;
    }

    public static final class Builder {
        private UUID id;
        private String userId;
        private String title;
        private boolean favorite;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private boolean hasDocuments;

        private Builder() {
        }

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder favorite(boolean favorite) {
            this.favorite = favorite;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Builder hasDocuments(boolean hasDocuments) {
            this.hasDocuments = hasDocuments;
            return this;
        }

        public SessionDto build() {
            return new SessionDto(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SessionDto that = (SessionDto) o;
        return favorite == that.favorite && hasDocuments == that.hasDocuments && Objects.equals(id, that.id) && Objects.equals(userId, that.userId) && Objects.equals(title, that.title) && Objects.equals(createdAt, that.createdAt) && Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, title, favorite, createdAt, updatedAt, hasDocuments);
    }

    @Override
    public String toString() {
        return "SessionDto{" +
                "id=" + id +
                ", userId='" + userId + '\'' +
                ", title='" + title + '\'' +
                ", favorite=" + favorite +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", hasDocuments=" + hasDocuments +
                '}';
    }
}

