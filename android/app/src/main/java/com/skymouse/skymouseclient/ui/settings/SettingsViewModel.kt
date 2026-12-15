package com.skymouse.skymouseclient.ui.settings

import android.app.Application
import android.content.Context
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import com.skymouse.skymouseclient.data.ScrollMode
import com.skymouse.skymouseclient.data.SettingsState
import com.skymouse.skymouseclient.data.SkyMouseManager
import com.skymouse.skymouseclient.data.ThemeMode
import com.skymouse.skymouseclient.data.VolumeButtonsAction
import kotlinx.coroutines.flow.StateFlow

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("settings", Context.MODE_PRIVATE)

    val settingsState: StateFlow<SettingsState> = SkyMouseManager.settingsState

    fun onSensitivityChange(newValue: Float) {
        SkyMouseManager.updateSettings(settingsState.value.copy(gyroSensitivity = newValue))
    }

    fun onAccelerationChange(newValue: Float) {
        SkyMouseManager.updateSettings(settingsState.value.copy(gyroAcceleration = newValue))
    }

    fun onTouchpadSensitivityChange(newValue: Float) {
        SkyMouseManager.updateSettings(settingsState.value.copy(touchpadSensitivity = newValue))
    }

    fun onTouchpadAccelerationChange(newValue: Float) {
        SkyMouseManager.updateSettings(settingsState.value.copy(touchpadAcceleration = newValue))
    }

    fun onVibrationEnabledChange(newValue: Boolean) {
        SkyMouseManager.updateSettings(settingsState.value.copy(vibrationEnabled = newValue))
    }

    fun onLongPressVibrationEnabledChange(newValue: Boolean) {
        SkyMouseManager.updateSettings(settingsState.value.copy(longPressVibrationEnabled = newValue))
    }

    fun onLongPressVibrationLevelChange(newValue: Int) {
        SkyMouseManager.updateSettings(settingsState.value.copy(longPressVibrationLevel = newValue))
    }

    fun onScrollMultiplierChange(newValue: Int) {
        SkyMouseManager.updateSettings(settingsState.value.copy(scrollMultiplier = newValue))
    }

    fun onScrollModeChange(newValue: ScrollMode) {
        SkyMouseManager.updateSettings(settingsState.value.copy(scrollMode = newValue))
    }

    fun onScrollInertiaEnabledChange(newValue: Boolean) {
        SkyMouseManager.updateSettings(settingsState.value.copy(scrollInertiaEnabled = newValue))
    }

    fun onVirtualScrollSensitivityChange(newValue: Float) {
        SkyMouseManager.updateSettings(settingsState.value.copy(virtualScrollSensitivity = newValue))
    }

    fun onScrollInvertedChange(newValue: Boolean) {
        SkyMouseManager.updateSettings(settingsState.value.copy(scrollInverted = newValue))
    }

    fun onAutoReconnectChange(newValue: Boolean) {
        SkyMouseManager.updateSettings(settingsState.value.copy(autoReconnect = newValue))
    }

    fun onAutoConnectOnStartupChange(newValue: Boolean) {
        SkyMouseManager.updateSettings(settingsState.value.copy(autoConnectOnStartup = newValue))
    }

    fun onVolumeButtonsActionChange(newValue: VolumeButtonsAction) {
        SkyMouseManager.updateSettings(settingsState.value.copy(volumeButtonsAction = newValue))
    }

    fun onThemeModeChange(newValue: ThemeMode) {
        SkyMouseManager.updateSettings(settingsState.value.copy(themeMode = newValue))
    }

    fun onAmoledDarkThemeChange(newValue: Boolean) {
        SkyMouseManager.updateSettings(settingsState.value.copy(amoledDarkTheme = newValue))
    }

    fun saveSettings() {
        val state = settingsState.value
        prefs.edit {
            putFloat("gyro_sensitivity", state.gyroSensitivity)
            putFloat("gyro_acceleration", state.gyroAcceleration)
            putFloat("touchpad_sensitivity", state.touchpadSensitivity)
            putFloat("touchpad_acceleration", state.touchpadAcceleration)
            putBoolean("vibration_enabled", state.vibrationEnabled)
            putBoolean("long_press_vibration_enabled", state.longPressVibrationEnabled)
            putInt("long_press_vibration", state.longPressVibrationLevel)
            putInt("scroll_multiplier", state.scrollMultiplier)
            putString("scroll_mode", state.scrollMode.name)
            putBoolean("scroll_inertia_enabled", state.scrollInertiaEnabled)
            putFloat("virtual_scroll_sensitivity", state.virtualScrollSensitivity)
            putBoolean("scroll_inverted", state.scrollInverted)
            putBoolean("auto_reconnect", state.autoReconnect)
            putBoolean("auto_connect_on_startup", state.autoConnectOnStartup)
            putString("volume_buttons_action", state.volumeButtonsAction.name)
            putString("theme_mode", state.themeMode.name)
            putBoolean("amoled_dark_theme", state.amoledDarkTheme)
        }
    }
}
