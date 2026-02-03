package org.jwt.redis.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.data.redis.core.RedisTemplate;

public class RedisHealthIndicator implements org.springframework.boot.actuate.health.HealthIndicator {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Override
    public Health health() {
        try {
            redisTemplate.hasKey("health");
            return Health.up().build();
        } catch (Exception e) {
            return Health.down(e).build();
        }
    }
}
