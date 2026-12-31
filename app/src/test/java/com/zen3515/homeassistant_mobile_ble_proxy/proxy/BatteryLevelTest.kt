package com.zen3515.homeassistant_mobile_ble_proxy.proxy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BatteryLevelTest {
    @Test
    fun `converts the reported level to a percentage of its scale`() {
        assertEquals(61, batteryPercent(level = 61, scale = 100))
        assertEquals(0, batteryPercent(level = 0, scale = 100))
        assertEquals(100, batteryPercent(level = 255, scale = 255))
        assertEquals(50, batteryPercent(level = 100, scale = 200))
    }

    @Test
    fun `has no percentage without a usable reading`() {
        assertNull(batteryPercent(level = -1, scale = 100))
        assertNull(batteryPercent(level = 61, scale = 0))
        assertNull(batteryPercent(level = 61, scale = -1))
        assertNull(batteryPercent(level = 120, scale = 100))
    }
}
