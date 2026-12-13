package com.fishinglegend.engine

import com.fishinglegend.j2me.lcdui.Canvas
import com.fishinglegend.j2me.lcdui.Graphics
import defpackage.e
import defpackage.h
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class VerificationSuiteTest {

    private class RecordingCanvas(w: Int = 320, h: Int = 533) : Canvas() {
        val pressedKeys = mutableListOf<Int>()
        val releasedKeys = mutableListOf<Int>()

        init {
            setLogicalSize(w, h)
        }

        override fun paint(g: Graphics) {}

        override fun keyPressed(keyCode: Int) {
            pressedKeys.add(keyCode)
        }

        override fun keyReleased(keyCode: Int) {
            releasedKeys.add(keyCode)
        }
    }

    @Test
    fun portrait75PercentViewportsNeverSquishOrClip() {
        // Common portrait phone resolutions and their ~75% game viewport container sizes
        val viewportSizes = listOf(
            1080 to 1440, // 1080x1920 @ 75%
            1080 to 1800, // 1080x2400 @ 75%
            720 to 1200,  // 720x1600 @ 75%
            1440 to 2340  // 1440x3120 @ 75%
        )
        for ((w, h) in viewportSizes) {
            val vp = ViewportScaler.computeViewport(w, h)
            assertTrue("Scale must be positive for ${w}x$h", vp.scale > 0f)
            assertTrue("No left clip for ${w}x$h", vp.left >= -0.01f)
            assertTrue("No top clip for ${w}x$h", vp.top >= -0.01f)
            assertTrue("No right clip for ${w}x$h", vp.right <= w + 0.01f)
            assertTrue("No bottom clip for ${w}x$h", vp.bottom <= h + 0.01f)
            assertEquals(320, vp.logicalWidth)
            assertEquals(
                "Aspect ratio must match 320:logicalHeight for ${w}x$h",
                vp.logicalWidth.toFloat() / vp.logicalHeight.toFloat(),
                vp.width / vp.height,
                0.01f
            )
        }
    }

    @Test
    fun gameInputBridgeMapsTouchSoftkeysSwipeAndTap() {
        val logicalH = 533
        val canvas = RecordingCanvas(320, logicalH)
        val bridge = GameInputBridge(canvas)

        // Left softkey bar tap (bottom 12px bar: y = logicalH - 6)
        bridge.pointerPressed(40, logicalH - 6)
        bridge.pointerReleased(40, logicalH - 6)
        assertEquals(listOf(GameInputBridge.KEY_LSK), canvas.pressedKeys)
        assertEquals(listOf(GameInputBridge.KEY_LSK), canvas.releasedKeys)

        canvas.pressedKeys.clear()
        canvas.releasedKeys.clear()

        // Right softkey bar tap
        bridge.pointerPressed(280, logicalH - 6)
        bridge.pointerReleased(280, logicalH - 6)
        assertEquals(listOf(GameInputBridge.KEY_RSK), canvas.pressedKeys)
        assertEquals(listOf(GameInputBridge.KEY_RSK), canvas.releasedKeys)

        canvas.pressedKeys.clear()
        canvas.releasedKeys.clear()

        // Playfield tap -> KEY_FIRE
        bridge.pointerPressed(160, 200)
        bridge.pointerReleased(160, 200)
        assertEquals(listOf(GameInputBridge.KEY_FIRE), canvas.pressedKeys)
        assertEquals(listOf(GameInputBridge.KEY_FIRE), canvas.releasedKeys)

        canvas.pressedKeys.clear()
        canvas.releasedKeys.clear()

        // Playfield swipe right -> KEY_RIGHT
        bridge.pointerPressed(100, 200)
        bridge.pointerDragged(140, 202)
        bridge.pointerReleased(140, 202)
        assertEquals(listOf(GameInputBridge.KEY_RIGHT), canvas.pressedKeys)
        assertEquals(listOf(GameInputBridge.KEY_RIGHT), canvas.releasedKeys)
    }

    @Test
    fun hdAssetsAndMetadataPresentOnDisk() {
        val candidates = listOf(
            File("src/main/assets"),
            File("app/src/main/assets")
        )
        val assetsDir = candidates.firstOrNull { it.exists() && it.isDirectory }
        assertNotNull("Assets directory must exist", assetsDir)
        assetsDir!!

        val scaleFile = File(assetsDir, "asset_scale.txt")
        assertTrue("asset_scale.txt must exist", scaleFile.exists())
        assertEquals("4", scaleFile.readText().trim())

        val manifestFile = File(assetsDir, "asset_manifest.json")
        assertTrue("asset_manifest.json must exist", manifestFile.exists())

        val midiFiles = File(assetsDir, "s").listFiles { f -> f.extension == "mid" } ?: emptyArray()
        assertEquals("Expected 16 MIDI files", 16, midiFiles.size)

        val textFiles = File(assetsDir, "t").listFiles { f -> f.extension == "t" } ?: emptyArray()
        assertEquals("Expected 9 localization text tables", 9, textFiles.size)

        val requiredDats = listOf(
            "fishing_data.dat",
            "i/fish.dat",
            "i/item.dat",
            "i/aqua.dat",
            "i/play.dat"
        )
        for (rel in requiredDats) {
            val f = File(assetsDir, rel)
            assertTrue("Required data file missing: $rel", f.exists() && f.length() > 0)
        }
    }

    @Test
    fun coreDataTablesInstantiateCleanly() {
        val playerState = h()
        assertNotNull(playerState)
        assertNotNull("Lookup table e.a should be initialized", e.a)
    }
}
