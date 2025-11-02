package rag.chat.app.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.Refill;
import io.github.bucket4j.distributed.proxy.ProxyManager;
import io.github.bucket4j.grid.hazelcast.HazelcastProxyManager;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.core.Hazelcast;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class RateLimitConfig {

    @Value("${ratelimit.capacity}")
    private long requestsPerMinute;

    // Hazelcast instance for distributed storage
    @Bean
    public HazelcastInstance hazelcastInstance() {
        return Hazelcast.newHazelcastInstance();
    }

    // ProxyManager for Bucket4j to manage buckets in Hazelcast
    @Bean
    public ProxyManager<String> proxyManager(HazelcastInstance hazelcastInstance) {
        return new HazelcastProxyManager<>(hazelcastInstance.getMap("buckets"));
    }

    // Bucket configuration
    @Bean
    public BucketConfiguration bucketConfiguration() {
        Refill refill = Refill.intervally(requestsPerMinute, Duration.ofMinutes(1));
        Bandwidth limit = Bandwidth.classic(requestsPerMinute, refill);
        return BucketConfiguration.builder()
                .addLimit(limit)
                .build();
    }
}
