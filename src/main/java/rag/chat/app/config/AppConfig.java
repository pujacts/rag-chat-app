package rag.chat.app.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "app")
public class AppConfig {
    private Security security = new Security();
    private OpenAi openai = new OpenAi();
    private Vector vector = new Vector();

    @Data
    public static class Security {
        private String apiKey;
        private RateLimit rateLimit = new RateLimit();

        @Data
        public static class RateLimit {
            private int requestsPerMinute = 60;
        }
    }

    @Data
    public static class OpenAi {
        private String apiKey;
        private String model = "gpt-3.5-turbo";
        private double temperature = 0.7;
        private int maxTokens = 1000;
    }

    @Data
    public static class Vector {
        private int dimension = 1536;
        private double similarityThreshold = 0.7;
    }
}