package com.drive.util;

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
public class StringUtil {

    public static boolean isEmpty(CharSequence str) {
        return str == null || str.isEmpty();
    }
}