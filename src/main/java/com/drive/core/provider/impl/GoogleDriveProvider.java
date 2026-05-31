package com.drive.core.provider.impl;

import com.drive.constant.DriveConstant;
import com.drive.core.model.*;
import com.drive.core.provider.DriveProvider;
import com.drive.util.FormUtil;
import com.drive.util.HttpClientUtil;
import com.drive.util.JsonUtil;

import java.net.http.HttpResponse;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
public class GoogleDriveProvider implements DriveProvider {

    @Override
    public QueryUserCodeResp queryUserCodeResp(QueryUserCodeReq request) {
        String bodyString = FormUtil.toFormData(request);
        HttpResponse<String> userCodeResp = HttpClientUtil.sendPostRequest(
            DriveConstant.GOOGLE_DRIVE_QUERY_USER_CODE_URL, bodyString);

        String body = userCodeResp.body();
        return JsonUtil.fromJson(body, QueryUserCodeResp.class);
    }

    @Override
    public GetTokenResp getToken(AbstractGetTokenReq request) {
        String bodyString = FormUtil.toFormData(request);
        HttpResponse<String> userCodeResp = HttpClientUtil.sendPostRequest(
            DriveConstant.GOOGLE_DRIVE_GET_TOKEN_URL, bodyString);

        String body = userCodeResp.body();
        return JsonUtil.fromJson(body, GetTokenResp.class);
    }

    @Override
    public GetTokenResp refreshToken(String refreshToken) {
        return null;
    }

    @Override
    public void uploadFile(UploadReq request) {

    }
}
