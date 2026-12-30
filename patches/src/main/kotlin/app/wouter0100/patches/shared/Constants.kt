package app.wouter0100.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_DONETICK = Compatibility(
        name = "Donetick",
        packageName = "com.donetick.app",
        apkFileType = ApkFileType.APK,
        appIconColor = 0x488AFF,
        targets = listOf(
            // The patch only touches Capacitor classes that the app keeps unobfuscated,
            // so it is expected to work with future versions too.
            AppTarget(
                version = null,
                isExperimental = true,
            ),
            AppTarget(
                version = "1.2.81",
                minSdk = 28,
            ),
        ),
    )

    val COMPATIBILITY_DAWARICH = Compatibility(
        name = "Dawarich",
        packageName = "app.dawarich.Dawarich",
        targets = listOf(
            // The patch finds OkHttp and react-native-webview by signatures and strings that
            // survive obfuscation, so it is expected to work with future versions too.
            AppTarget(
                version = null,
                isExperimental = true,
            ),
            AppTarget(
                version = "2.9",
                minSdk = 24,
            ),
            AppTarget(
                version = "2.8",
                minSdk = 24,
            ),
        ),
    )
}
