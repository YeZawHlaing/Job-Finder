package com.backend.JobFinder.service;

public interface RedisService {
    public void save(String key, Object value, long timeout);
    public Object get(String key);
    public void delete(String key);
}
