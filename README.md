# Drive-sdk

集中管理你的网盘账户，支持主流的One Drive、Google Drive和Dropbox

一个使用 Java 实现的网盘客户端，支持网盘账户认证、绑定，以及文件上传等功能

引入依赖

```xml
<dependency>
    <groupId>org.drive</groupId>
    <artifactId>drive-sdk</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

绑定One Drive账号并获取token

```java
// 使用One Drive实现类
DriveProvider oneDriveProvider = DriveProviderFactory.getProvider(DriveTypeEnum.ONEDRIVE);

// 获取 UserCode 和 DeviceCode
QueryUserCodeReq request = new QueryUserCodeReq();
request.setClientId("190f000a-6df8-432d-b937-834545445085"); // your clientId
request.setScope("user.read openid profile"); // set scope
QueryUserCodeResp queryUserCodeResp = oneDriveProvider.queryUserCodeResp(request);

// 获取token
OneDriveGetTokenReq oneDriveGetTokenReq = new OneDriveGetTokenReq();
oneDriveGetTokenReq.setClientId("190f000a-6df8-432d-b937-834545445085"); // your clientId
oneDriveGetTokenReq.setDeviceCode(queryUserCodeResp.getDeviceCode());
GetTokenResp tokenResp = oneDriveProvider.getToken(oneDriveGetTokenReq);
```

绑定Google Drive账号并获取token

```java
// 使用Google Drive实现类
DriveProvider googleDriveProvider = DriveProviderFactory.getProvider(DriveTypeEnum.GOOGLE_DRIVE);

// 获取 UserCode 和 DeviceCode
QueryUserCodeReq request = new QueryUserCodeReq();
request.setClientId("190f000a-6df8-432d-b937-834545445085"); // your clientId
request.setScope("user.read openid profile");
QueryUserCodeResp queryUserCodeResp = googleDriveProvider.queryUserCodeResp(request);

// 获取token
GoogleDriveGetTokenReq googleDriveGetTokenReq = new GoogleDriveGetTokenReq();
googleDriveGetTokenReq.setClientId("190f000a-6df8-432d-b937-834545445085"); // your clientId
googleDriveGetTokenReq.setDeviceCode(queryUserCodeResp.getDeviceCode()); // set scope
googleDriveGetTokenReq.setClientSecret("18445465474131654"); // your secret
GetTokenResp tokenResp = googleDriveProvider.getToken(googleDriveGetTokenReq);
```

绑定Dropbox账号并获取token

```java
// 生成授权URL
String codeVerifier = PKCEUtil.generateCodeVerifier(64);
String authUrl = PKCEUtil.generateAuthUrl("your-client-id", codeVerifier, CodeVerifierEncode.S256);

// 使用 Dropbox 实现类
DropboxProvider dropboxProvider = DriveProviderFactory.getProvider(DriveTypeEnum.DROPBOX);

// 获取token
DropboxGetTokenReq dropboxGetTokenReq = new DropboxGetTokenReq();
dropboxGetTokenReq.setClientId("190f000a-6df8-432d-b937-834545445085");
dropboxGetTokenReq.setCodeVerifier(codeVerifier);
dropboxGetTokenReq.setCode("lI_bEa-gh7IAAAAAAAAAAL23EpfH40cqI");
```

