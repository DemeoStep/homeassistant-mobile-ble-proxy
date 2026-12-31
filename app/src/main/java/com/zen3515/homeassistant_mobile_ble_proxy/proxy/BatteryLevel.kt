package com.zen3515.homeassistant_mobile_ble_proxy.proxy

import android.content.Intent
import android.os.BatteryManager

/** Battery percentage from an [Intent.ACTION_BATTERY_CHANGED] broadcast, or null if Android reports none. */
internal fun batteryPercent(intent: Intent): Int? = batteryPercent(
    level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1),
    scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1),
)

internal fun batteryPercent(level: Int, scale: Int): Int? {
    if (scale <= 0 || level !in 0..scale) return null
    return level * 100 / scale
}
