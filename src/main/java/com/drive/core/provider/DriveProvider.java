package com.drive.core.provider;

import com.drive.core.model.*;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
public interface DriveProvider {

    QueryUserCodeResp queryUserCodeResp(QueryUserCodeReq request);

    GetTokenResp getToken(AbstractGetTokenReq code);

    GetTokenResp refreshToken(String refreshToken);

    void uploadFile(UploadReq request);
}
