package rag.chat.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Objects;

@Schema(name = "SessionCreateRequest", description = "Request payload to create a session")
public class SessionCreateRequest {

    @Schema(description = "User id for whom the session is created")
    private String userId;

    @Schema(description = "Session title")
    private String title;

    public SessionCreateRequest() {
    }

    private SessionCreateRequest(Builder b) {
        this.userId = b.userId;
        this.title = b.title;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {
        private String userId;
        private String title;

        private Builder() {
        }

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public SessionCreateRequest build() {
            return new SessionCreateRequest(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SessionCreateRequest that = (SessionCreateRequest) o;
        return Objects.equals(userId, that.userId) && Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, title);
    }

    @Override
    public String toString() {
        return "SessionCreateRequest{" +
                "userId='" + userId + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}

