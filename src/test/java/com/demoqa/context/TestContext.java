package com.demoqa.context;

import java.util.HashMap;
import java.util.Map;

public class TestContext {
    private final Map<String, Object> scenarioData = new HashMap<>();

    public void set(String key, Object value) {
        scenarioData.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key, Class<T> type) {
        Object value = scenarioData.get(key);
        if (value == null) {
            throw new IllegalStateException("No scenario data found for key: " + key);
        }
        return (T) value;
    }

    public boolean contains(String key) {
        return scenarioData.containsKey(key);
    }
}
