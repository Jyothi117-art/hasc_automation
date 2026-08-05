package com.codecraft.saucedemo.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public final class JsonLoader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonLoader() {
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> load(String path) {
        try {
            return MAPPER.readValue(new File(path), Map.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load JSON test data: " + path, e);
        }
    }
}
