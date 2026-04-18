package com.incidents.authservice.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.util.*;

@Service
public class TokenService {
    private final StringRedisTemplate redis;
    public TokenService(StringRedisTemplate redis) { this.redis = redis; }

    public String createToken(String userId) {
        String token = UUID.randomUUID().toString();
        redis.opsForValue().set("session:" + token, userId, Duration.ofHours(1));
        return token;
    }

    public String validateToken(String token) {
        return redis.opsForValue().get("session:" + token);
    }

    public void revokeToken(String token) {
        redis.delete("session:" + token);
    }
}
