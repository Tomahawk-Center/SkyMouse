package com.skymouse.skymouseclient.data

enum class VolumeButtonsAction {
    SYSTEM_VOLUME,
    APP_CONTROL
}

enum class ThemeMode {
    AUTO,
    LIGHT,
    DARK
}

enum class ScrollMode {
    BUTTONS,
    VIRTUAL_AREA
}

data class SettingsState(
    val gyroSensitivity: Float = 4.0f,
    val gyroAcceleration: Float = 2.0f,

    val touchpadSensitivity: Float = 1.0f,
    val touchpadAcceleration: Float = 0.05f,

    val vibrationEnabled: Boolean = true,
    val longPressVibrationEnabled: Boolean = true,
    val longPressVibrationLevel: Int = 1,

    val scrollMultiplier: Int = 1,
    val scrollMode: ScrollMode = ScrollMode.BUTTONS,
    val scrollInertiaEnabled: Boolean = false,
    val virtualScrollSensitivity: Float = 1.0f,
    val scrollInverted: Boolean = false,

    val autoReconnect: Boolean = true,

    val autoConnectOnStartup: Boolean = false,

    val volumeButtonsAction: VolumeButtonsAction = VolumeButtonsAction.SYSTEM_VOLUME,

    val themeMode: ThemeMode = ThemeMode.AUTO,

    val amoledDarkTheme: Boolean = false
)
