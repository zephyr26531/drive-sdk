package com.drive.core.model;

import lombok.Data;

import java.io.InputStream;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
@Data
public class UploadReq {

    private String accessToken;

    private String fileName;

    private InputStream inputStream;

    private long fileSize;

    private String path;
}