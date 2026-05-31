package com.drive.core.provider;

import com.drive.constant.DriveTypeEnum;
import com.drive.core.provider.impl.DropboxProvider;
import com.drive.core.provider.impl.GoogleDriveProvider;
import com.drive.core.provider.impl.OneDriveProvider;

/**
 * @author zephyr26531
 * @date 2026/5/31 17:46
 * @description:
 * @version: 1.0
 */
public class DriveProviderFactory {

    @SuppressWarnings("unchecked")
    public static <T extends DriveProvider> T getProvider(DriveTypeEnum type) {
        return (T) switch (type) {
            case ONEDRIVE -> new OneDriveProvider();
            case GOOGLE_DRIVE -> new GoogleDriveProvider();
            case DROPBOX -> new DropboxProvider();
        };
    }
}