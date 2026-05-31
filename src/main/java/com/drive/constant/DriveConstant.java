package com.drive.constant;

import lombok.experimental.UtilityClass;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:47
 * @description:
 * @version: 1.0
 */
@UtilityClass
public class DriveConstant {

    public static final String ONEDRIVE_QUERY_USER_CODE_URL = "https://login.microsoftonline.com/common/oauth2/v2.0/devicecode";

    public static final String ONEDRIVE_GET_TOKEN_URL = "https://login.microsoftonline.com/common/oauth2/v2.0/token";

    public static final String ONEDRIVE_UPLOAD_FILE_URL = "https://graph.microsoft.com/v1.0/me/drive/root:/path/to/file.txt:/content";

    public static final String GOOGLE_DRIVE_QUERY_USER_CODE_URL = "https://oauth2.googleapis.com/device/code";

    public static final String GOOGLE_DRIVE_GET_TOKEN_URL = "https://oauth2.googleapis.com/token";

    public static final String DEFAULT_GRANT_TYPE = "urn:ietf:params:oauth:grant-type:device_code";

    public static final String DROPBOX_GET_TOKEN_URL = "https://api.dropboxapi.com/oauth2/token";

}
