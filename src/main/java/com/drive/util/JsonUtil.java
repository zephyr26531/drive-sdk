package com.drive.util;

import com.drive.core.exception.JsonParseException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
@UtilityClass
@Slf4j
public class JsonUtil {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    static {
        MAPPER.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
    }

    public static <T> T fromJson(String json, Class<T> clazz) {

        try {
            return MAPPER.readValue(json, clazz);
        } catch (Exception e) {
            log.error("parse json to object failed, ", e);
            throw new JsonParseException("Json parse failed", e);
        }
    }
}