# README

## app 配置

1. 配置 `com.tiocloud.chat.constant.TioConfig` 中的 `BASE_URL` 和 `HAND_SHAKE_KEY`
2. 修改 `buildSrc/src/main/groovy/Config.groovy` 中的 `applicationId` 和 `appName`

## jpush配置

### 小米、OPPO、VIVO消息推送

配置 jpush module 下的 `build.gradle` 文件

```java
android {
    defaultConfig {
        manifestPlaceholders = [
                JPUSH_APPKEY : "xxx",
                JPUSH_CHANNEL: "xxx",
                XIAOMI_APPID:"MI-xxx",
                XIAOMI_APPKEY:"MI-xxx",
                OPPO_APPKEY:"OP-xxx",
                OPPO_APPID:"OP-xxx",
                OPPO_APPSECRET:"OP-xxx",
                VIVO_APPKEY:"xxx",
                VIVO_APPID:"xxx"
        ]
		}
}
```

### 华为消息推送

1、将华为推送生成的 `agconnect-services.json` 文件放在 app module 根目录下。

2、引入华为 agcp 插件

```
// 根目录 buildApp.gradle
apply {
    if (Config.depConfig.plugin_agcp.isApply) {
        plugin Config.depConfig.plugin_agcp.pluginId
    }
}
```

### FCM消息推送

1、在 [Firebase](https://firebase.google.com) 上创建和 JPush 上同包名的待发布应用，创建完成后下载该应用的 google-services.json 配置文件并添加到应用的 module 目录下。

2、引入谷歌 gms 插件

```
// 根目录 buildApp.gradle
apply {
    if (Config.depConfig.plugin_gms.isApply) {
        plugin Config.depConfig.plugin_gms.pluginId
    }
}
```

**注1：** 使用 FCM 通道需要 Google Play 服务为系统服务且版本不低于17.3.4。

**注2：** 当设备网络环境为非中国时才会通过 FCM 通道进行推送。

## 轩聊社交配置

> 包含的module
>
> - `social-tio`
>
> - `social-lib`

1、在 `social-tio` -> `AndroidManifest.xml` 中将  `{qq_app_id}` 整体替换成自己的 qq_app_id

```java
<activity
    android:name="com.tencent.tauth.AuthActivity"
    android:launchMode="singleTask"
    android:noHistory="true">
    <intent-filter>
        <action android:name="android.intent.action.VIEW" />

        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />

        <data android:scheme="tencent{qq_app_id}" />
    </intent-filter>
</activity>
<activity
    android:name="com.tencent.connect.common.AssistActivity"
    android:configChanges="orientation|keyboardHidden|screenSize"
    android:theme="@android:style/Theme.Translucent.NoTitleBar" />
```

2、在 `com.tiocloud.social.TioSocial` 中

- 将  `{qq_app_id}` 整体替换成自己的 qq_app_id

- 将  `{wx_app_id}` 整体替换成自己的 wx_app_id
- 将  `{wx_app_secret}` 整体替换成自己的 wx_app_secret

```java
SocialHelper socialHelper = new SocialHelper.Builder()
        .setQqAppId({qq_app_id})
        .setWxAppId({wx_app_id})
        .setWxAppSecret({wx_app_secret})
        .build();
```

3、将 `com.tiocloud.chat.wxapi.WXEntryActivity` 移动至 `{yourPackageName}.wxapi.WXEntryActivity`

## 易支付钱包配置

> 包含的module
>
> - `wallet`
>
> - `payease`  
>
> - `common-silent` 

1、替换 `common-silent` 中的生物识别证书 "SenseID_Liveness_Silent.lic"（新证书命名，需要与老证书保持一致）

2、替换 `payease` 中的商户号证书 "894420924.cer"

3、修改 `payease` 中的商户ID  `com.tiocloud.payease.PayEase # MERCHANT_ID`

4、确保 app module 的 application 主题为 NoActionBar。否则易支付的 “拍照获取银行卡页面” 会崩溃。(此为易支付 v1.1.0 的 bug )

## 轩聊支持的SO库

易支付钱包版本：

```
ndk {
    abiFilters 'armeabi-v7a', 'arm64-v8a'
}
```

新生支付钱包版本：

```
ndk {
    abiFilters 'x86', 'x86_64', 'arm64-v8a', 'armeabi-v7a'
}
```
