package com.drive.core.model;

import com.drive.constant.DriveConstant;
import lombok.Getter;
import lombok.Setter;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
@Getter
public abstract class AbstractGetTokenReq {

    @Setter
    private String clientId;

    private final String grantType;

    AbstractGetTokenReq() {
        this.grantType = DriveConstant.DEFAULT_GRANT_TYPE;
    }
}
