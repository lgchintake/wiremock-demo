package com.home.practice.utils;

import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

public class CommonUtil {
    public static String generateId() {
        return UUID.randomUUID().toString();
    }

    public static <T> T convertJsonToObject(String data, Class<T> classType) {
        ObjectMapper objectMapper = new ObjectMapper();
        T object = null;
        try {
            object = objectMapper.readValue(data, classType);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return object;
    }
}
