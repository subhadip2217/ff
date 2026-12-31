package com.subhadip.dynamicisland

import android.os.BatteryManager
import android.telephony.TelephonyManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class IslandStateTest {

    // ---- batteryPercent ----

    @Test
    fun batteryPercent_standardScale() {
        assertEquals(50, IslandState.batteryPercent(level = 50, scale = 100, lastKnown = 0))
        assertEquals(0, IslandState.batteryPercent(level = 0, scale = 100, lastKnown = 42))
        assertEquals(100, IslandState.batteryPercent(level = 100, scale = 100, lastKnown = 42))
    }

    @Test
    fun batteryPercent_nonHundredScale() {
        // e.g. devices reporting level out of 500 instead of 100
        assertEquals(50, IslandState.batteryPercent(level = 250, scale = 500, lastKnown = 0))
        assertEquals(33, IslandState.batteryPercent(level = 1, scale = 3, lastKnown = 0))
    }

    @Test
    fun batteryPercent_clampsOutOfRange() {
        assertEquals(100, IslandState.batteryPercent(level = 110, scale = 100, lastKnown = 0))
    }

    @Test
    fun batteryPercent_invalidInputKeepsLastKnown() {
        assertEquals(73, IslandState.batteryPercent(level = -1, scale = 100, lastKnown = 73))
        assertEquals(73, IslandState.batteryPercent(level = 50, scale = 0, lastKnown = 73))
        assertEquals(73, IslandState.batteryPercent(level = 50, scale = -1, lastKnown = 73))
    }

    // ---- isLowBattery ----

    @Test
    fun isLowBattery_thresholdAndCharging() {
        assertTrue(IslandState.isLowBattery(percent = 20, charging = false))
        assertTrue(IslandState.isLowBattery(percent = 5, charging = false))
        assertTrue(IslandState.isLowBattery(percent = 0, charging = false))
        assertFalse(IslandState.isLowBattery(percent = 21, charging = false))
        assertFalse(IslandState.isLowBattery(percent = 100, charging = false))
        // Charging (even at low %) is not "low battery" — the island shows Charging instead.
        assertFalse(IslandState.isLowBattery(percent = 10, charging = true))
    }

    // ---- isCharging ----

    @Test
    fun isCharging_onlyForChargingOrFull() {
        assertTrue(IslandState.isCharging(BatteryManager.BATTERY_STATUS_CHARGING))
        assertTrue(IslandState.isCharging(BatteryManager.BATTERY_STATUS_FULL))
        assertFalse(IslandState.isCharging(BatteryManager.BATTERY_STATUS_DISCHARGING))
        assertFalse(IslandState.isCharging(BatteryManager.BATTERY_STATUS_NOT_CHARGING))
        assertFalse(IslandState.isCharging(BatteryManager.BATTERY_STATUS_UNKNOWN))
    }

    // ---- preview ----

    @Test
    fun preview_trimsAndTruncates() {
        val (title, text) = IslandState.preview("  hello  ", "x".repeat(200))
        assertEquals("hello", title)
        assertEquals(IslandState.MAX_TEXT_LENGTH, text.length)

        val (longTitle, _) = IslandState.preview("y".repeat(100), "")
        assertEquals(IslandState.MAX_TITLE_LENGTH, longTitle.length)
    }

    @Test
    fun preview_whitespaceOnlyBecomesEmpty() {
        val (title, text) = IslandState.preview(" \t ", "\n  \n")
        assertEquals("", title)
        assertEquals("", text)
    }

    @Test
    fun preview_handlesNulls() {
        val (title, text) = IslandState.preview(null, null)
        assertEquals("", title)
        assertEquals("", text)
    }

    // ---- callLabel ----

    @Test
    fun callLabel_mapsTelephonyStates() {
        assertEquals("Incoming call", IslandState.callLabel(TelephonyManager.CALL_STATE_RINGING))
        assertEquals("Call in progress", IslandState.callLabel(TelephonyManager.CALL_STATE_OFFHOOK))
        assertEquals("No active call", IslandState.callLabel(TelephonyManager.CALL_STATE_IDLE))
        assertEquals("No active call", IslandState.callLabel(99))
    }
}
