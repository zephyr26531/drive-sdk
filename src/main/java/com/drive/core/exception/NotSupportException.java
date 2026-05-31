package com.drive.core.exception;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
public class NotSupportException extends RuntimeException{

    public NotSupportException() {
        super("Not supported execution");
    }

    public NotSupportException(String message) {
        super(message);
    }

    public NotSupportException(String message, Throwable cause) {
        super(message, cause);
    }

}
