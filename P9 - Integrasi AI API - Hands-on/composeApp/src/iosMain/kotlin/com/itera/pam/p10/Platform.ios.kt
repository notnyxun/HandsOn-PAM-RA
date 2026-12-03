package com.itera.pam.p10

import platform.Foundation.NSProcessInfo
import platform.UIKit.UIDevice

actual fun getPlatformName(): String {
    val device = UIDevice.currentDevice
    return "${device.systemName} ${device.systemVersion}"
}

actual fun getGeminiApiKey(): String =
    NSProcessInfo.processInfo.environment["GEMINI_API_KEY"] as? String ?: ""
