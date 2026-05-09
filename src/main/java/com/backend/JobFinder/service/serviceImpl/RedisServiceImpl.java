package com.backend.JobFinder.service.serviceImpl;

import com.backend.JobFinder.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisServiceImpl
        implements RedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public void save(
            String key,
            Object value,
            long timeout) {

        redisTemplate.opsForValue()
                .set(key, value, timeout, TimeUnit.MILLISECONDS);
    }

    @Override
    public Object get(String key) {

        return redisTemplate.opsForValue().get(key);
    }

    @Override
    public void delete(String key) {

        redisTemplate.delete(key);
    }
}