package com.fishinglegend.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ViewportScalerTest {

    @Test
    fun portraitResolutionsFillWidthWithoutSquishOrClip() {
        val resolutions = listOf(
            1080 to 1920,
            1080 to 2400,
            720 to 1600,
            1440 to 3120
        )
        for ((w, h) in resolutions) {
            val vp = ViewportScaler.computeViewport(w, h)
            assertTrue("Scale must be positive for ${w}x$h", vp.scale > 0f)
            assertEquals("Logical width must stay 320 for ${w}x$h", 320, vp.logicalWidth)
            assertTrue("Logical height must be >= 240 for ${w}x$h", vp.logicalHeight >= 240)
            assertTrue("Left must be >= 0 for ${w}x$h", vp.left >= -0.01f)
            assertTrue("Top must be >= 0 for ${w}x$h", vp.top >= -0.01f)
            assertTrue("Right must be <= $w", vp.right <= w + 0.01f)
            assertTrue("Bottom must be <= $h", vp.bottom <= h + 0.01f)

            val expectedAspect = vp.logicalWidth.toFloat() / vp.logicalHeight.toFloat()
            val actualAspect = vp.width / vp.height
            assertEquals("Rendered aspect ratio must match logical 320xH for ${w}x$h", expectedAspect, actualAspect, 0.001f)
        }
    }

    @Test
    fun screenToLogicalMapsCenterAndCornersAccurately() {
        val vp = ViewportScaler.computeViewport(1080, 1776)
        val center = ViewportScaler.screenToLogical(
            (vp.left + vp.right) / 2f,
            (vp.top + vp.bottom) / 2f,
            vp
        )
        assertNotNull(center)
        assertEquals(vp.logicalWidth / 2, center!!.x)
        assertEquals(vp.logicalHeight / 2, center.y)

        val outside = ViewportScaler.screenToLogical(-10f, 100f, vp)
        assertNull(outside)
    }
}
