package com.drive.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetTokenResp {

    private String accessToken;

    private String refreshToken;

    private Long expiresIn;

    private String scope;

    private String tokenType;
}
