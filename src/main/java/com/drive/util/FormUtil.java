package com.drive.util;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
@UtilityClass
@Slf4j
public class FormUtil {

    public static String toFormData(Object obj) {

        StringBuilder form = new StringBuilder();

        try {
            Class<?> clazz = obj.getClass();

            while (clazz != null && clazz != Object.class) {
                Field[] fields = clazz.getDeclaredFields();

                for (Field field : fields) {
                    field.setAccessible(true);
                    Object value = field.get(obj);

                    if (value != null) {
                        if (!form.isEmpty()) {
                            form.append("&");
                        }
                        form.append(URLEncoder.encode(camelToSnake(field.getName()), StandardCharsets.UTF_8))
                            .append("=")
                            .append(URLEncoder.encode(value.toString(), StandardCharsets.UTF_8));
                    }
                }

                // 继续处理父类
                clazz = clazz.getSuperclass();
            }

        } catch (IllegalAccessException e) {
            log.error("parse object to form data failed, ", e);
            return null;
        }

        return form.toString();

    }

    private static String camelToSnake(String str) {
        return str.replaceAll("([a-z])([A-Z]+)", "$1_$2")
            .toLowerCase();
    }

}