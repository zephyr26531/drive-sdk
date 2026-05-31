package com.drive.core.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
@Getter
@Setter
public class GoogleDriveGetTokenReq extends AbstractGetTokenReq{

    private String clientSecret;

    private String deviceCode;
}
