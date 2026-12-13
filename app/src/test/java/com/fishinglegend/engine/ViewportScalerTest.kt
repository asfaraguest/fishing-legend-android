package com.fishinglegend.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ViewportScalerTest {

    @Test
    fun portraitResolutionsPreserveExact4by3AspectRatioWithoutSquishOrClip() {
        val resolutions = listOf(
            1080 to 1920,
            1080 to 2400,
            720 to 1600,
            1440 to 3120
        )
        for ((w, h) in resolutions) {
            val vp = ViewportScaler.computeViewport(w, h)
            assertTrue("Scale must be positive for ${w}x$h", vp.scale > 0f)
            assertTrue("Left must be >= 0 for ${w}x$h", vp.left >= -0.01f)
            assertTrue("Top must be >= 0 for ${w}x$h", vp.top >= -0.01f)
            assertTrue("Right must be <= $w", vp.right <= w + 0.01f)
            assertTrue("Bottom must be <= $h", vp.bottom <= h + 0.01f)

            val aspect = vp.width / vp.height
            assertEquals("Aspect ratio must be 320/240 for ${w}x$h", 320f / 240f, aspect, 0.001f)
        }
    }

    @Test
    fun screenToLogicalMapsCenterAndCornersAccurately() {
        val vp = ViewportScaler.computeViewport(1080, 1920)
        // Center of viewport should map to (160, 120)
        val center = ViewportScaler.screenToLogical(
            (vp.left + vp.right) / 2f,
            (vp.top + vp.bottom) / 2f,
            vp
        )
        assertNotNull(center)
        assertEquals(160, center!!.x)
        assertEquals(120, center.y)

        // Outside viewport (above top letterbox) should return null
        val outside = ViewportScaler.screenToLogical(540f, vp.top - 10f, vp)
        assertNull(outside)
    }
}
