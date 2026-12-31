package com.subhadip.dynamicisland

import android.os.BatteryManager
import android.telephony.TelephonyManager

/**
 * Pure, Android-light logic behind the island UI.
 *
 * Kept free of framework calls (only compile-time constants are referenced)
 * so it can be exercised by plain JVM unit tests — see IslandStateTest.
 */
object IslandState {

    const val MAX_TITLE_LENGTH = 80
    const val MAX_TEXT_LENGTH = 140

    /** At or below this percentage (and not charging) the island warns about low battery. */
    const val LOW_BATTERY_THRESHOLD = 20

    /**
     * Percentage for a BATTERY_CHANGED-style level/scale pair. `level` is out
     * of `scale` (usually 100, but not guaranteed), so it must be normalized.
     * Invalid input keeps [lastKnown]; the result is clamped to 0..100.
     */
    fun batteryPercent(level: Int, scale: Int, lastKnown: Int): Int =
        if (level >= 0 && scale > 0) {
            ((level.toLong() * 100L) / scale.toLong()).toInt().coerceIn(0, 100)
        } else {
            lastKnown
        }

    fun isLowBattery(percent: Int, charging: Boolean): Boolean =
        !charging && percent <= LOW_BATTERY_THRESHOLD

    fun isCharging(batteryStatus: Int): Boolean =
        batteryStatus == BatteryManager.BATTERY_STATUS_CHARGING ||
            batteryStatus == BatteryManager.BATTERY_STATUS_FULL

    /** Trim and truncate notification text for the compact island preview. */
    fun preview(title: String?, text: String?): Pair<String, String> =
        (title ?: "").trim().take(MAX_TITLE_LENGTH) to (text ?: "").trim().take(MAX_TEXT_LENGTH)

    fun callLabel(callState: Int): String = when (callState) {
        TelephonyManager.CALL_STATE_RINGING -> "Incoming call"
        TelephonyManager.CALL_STATE_OFFHOOK -> "Call in progress"
        else -> "No active call"
    }
}
