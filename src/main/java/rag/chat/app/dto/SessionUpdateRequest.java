package rag.chat.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Objects;

@Schema(name = "SessionUpdateRequest", description = "Payload to update a session")
public class SessionUpdateRequest {

    @Schema(description = "New title for the session")
    private String title;

    public SessionUpdateRequest() {
    }

    private SessionUpdateRequest(Builder b) {
        this.title = b.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public static final class Builder {
        private String title;

        private Builder() {
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public SessionUpdateRequest build() {
            return new SessionUpdateRequest(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SessionUpdateRequest that = (SessionUpdateRequest) o;
        return Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }

    @Override
    public String toString() {
        return "SessionUpdateRequest{" +
                "title='" + title + '\'' +
                '}';
    }
}

