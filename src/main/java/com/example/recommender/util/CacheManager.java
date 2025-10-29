package com.example.recommender.util;

import java.util.HashMap;
import java.util.Map;

public class CacheManager {
    private Map<String, Object> cache;

    public CacheManager() {
        cache = new HashMap<>();
    }

    public void put(String key, Object value) {
        cache.put(key, value);
    }

    public Object get(String key) {
        return cache.get(key);
    }

    public void remove(String key) {
        cache.remove(key);
    }

    public void clear() {
        cache.clear();
    }

    public boolean containsKey(String key) {
        return cache.containsKey(key);
    }
}