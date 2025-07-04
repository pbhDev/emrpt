package com.patls.emrptbackend.security;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class TokenBlacklistService {

    private final StringRedisTemplate redis;

    /**
     * Blacklist the given token for the specified TTL (in seconds).
     */
    public void blacklist(String token, long ttlSeconds) {
        redis.opsForValue().set(token, "blacklisted", ttlSeconds, TimeUnit.SECONDS);
    }

    /**
     * Return true if the token has been blacklisted.
     */
    public boolean isBlacklisted(String token) {
        return Boolean.TRUE.equals(redis.hasKey(token));
    }
}
