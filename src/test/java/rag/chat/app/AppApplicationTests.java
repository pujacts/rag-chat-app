package rag.chat.app;

import io.github.bucket4j.Bucket;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.mockito.Mockito;

@SpringBootTest
class AppApplicationTests {

    @Test
    void contextLoads() {
    }

    @TestConfiguration
    static class TestConfig {
        @Bean
        public Bucket bucket() {
            return Mockito.mock(Bucket.class);
        }
    }

}
