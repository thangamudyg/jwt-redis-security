package org.jwt.redis.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class TokenStoreService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    public void storeToken(String token, long ttlMillis) {
        redisTemplate.opsForValue()
                .set(token, "VALID", ttlMillis, TimeUnit.MILLISECONDS);
    }

    public boolean isTokenValid(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(token));
    }

    public void revokeToken(String token) {
        redisTemplate.delete(token);
    }
}
