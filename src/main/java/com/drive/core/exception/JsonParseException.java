package com.drive.core.exception;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
public class JsonParseException extends RuntimeException{

    public JsonParseException() {
        super("Json parse failed");
    }

    public JsonParseException(String message) {
        super(message);
    }

    public JsonParseException(String message, Throwable cause) {
        super(message, cause);
    }

}
