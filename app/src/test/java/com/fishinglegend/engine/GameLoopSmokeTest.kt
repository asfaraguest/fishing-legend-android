package com.fishinglegend.engine

import android.graphics.Bitmap
import android.graphics.Canvas
import defpackage.FeFish
import defpackage.a
import defpackage.c
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import java.io.File
import com.fishinglegend.j2me.lcdui.Display
import com.fishinglegend.j2me.lcdui.Graphics

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class GameLoopSmokeTest {

    @Test
    fun portraitStartupAndGameLoopTransitionsWithoutCrash() {
        val context = RuntimeEnvironment.getApplication()
        J2meContext.init(context)

        val logicalW = 320
        val logicalH = 526 // 1080x1776 portrait game container

        val midlet = FeFish()
        midlet.startApp()
        val canvas = com.fishinglegend.j2me.lcdui.Display.getDisplay(midlet).current as c
        canvas.b()
        canvas.setLogicalSize(logicalW, logicalH)
        c.f33c = true

        val bmp = Bitmap.createBitmap(logicalW * 2, logicalH * 2, Bitmap.Config.ARGB_8888)
        val androidCanvas = Canvas(bmp)

        fun renderFrame(tag: String? = null) {
            androidCanvas.save()
            androidCanvas.scale(2f, 2f)
            val g = Graphics(androidCanvas, logicalW, logicalH)
            canvas.paint(g)
            androidCanvas.restore()
            if (tag != null) {
                val outDir = File("build/test-screenshots")
                outDir.mkdirs()
                File(outDir, "$tag.png").outputStream().use {
                    bmp.compress(Bitmap.CompressFormat.PNG, 100, it)
                }
            }
        }

        fun stepTicks(ticks: Int) {
            repeat(ticks) {
                if (c.f24b) {
                    a.f4a.a()
                }
                renderFrame()
            }
        }

        // 1. Initial splash
        renderFrame("01_splash_init")
        assertEquals(320, a.T)
        assertEquals(logicalH - 12, a.U)

        // 2. Advance through splash logos -> sound prompt
        repeat(4) {
            canvas.keyPressed(GameInputBridge.KEY_FIRE)
            stepTicks(2)
            canvas.keyReleased(GameInputBridge.KEY_FIRE)
        }
        renderFrame("02_sound_prompt")

        // 3. Confirm sound ON -> Title screen (ad == 1)
        canvas.keyPressed(GameInputBridge.KEY_LSK)
        stepTicks(5)
        canvas.keyReleased(GameInputBridge.KEY_LSK)
        renderFrame("03_title")
        assertTrue("Expected title screen (ad=1), got ad=${c.f21a.ad}", c.f21a.ad == 1)

        // 4. Press FIRE on title -> Main Menu (q == 4) -> Press FIRE on New Game
        canvas.keyPressed(GameInputBridge.KEY_FIRE)
        stepTicks(4)
        canvas.keyReleased(GameInputBridge.KEY_FIRE)
        renderFrame("04_main_menu")

        canvas.keyPressed(GameInputBridge.KEY_FIRE)
        stepTicks(20)
        canvas.keyReleased(GameInputBridge.KEY_FIRE)
        renderFrame("05_after_new_game")

        // 5. Skip prolog/cutscene if in ad == 2 -> Village (ad == 3)
        if (c.f21a.ad == 2) {
            canvas.keyPressed(GameInputBridge.KEY_LSK)
            stepTicks(25)
            canvas.keyReleased(GameInputBridge.KEY_LSK)
        }
        renderFrame("06_village")

        // 6. Open in-game menu (LSK) -> Dialog
        canvas.keyPressed(GameInputBridge.KEY_LSK)
        stepTicks(5)
        canvas.keyReleased(GameInputBridge.KEY_LSK)
        renderFrame("07_village_menu")

        // 7. Close menu (RSK)
        canvas.keyPressed(GameInputBridge.KEY_RSK)
        stepTicks(5)
        canvas.keyReleased(GameInputBridge.KEY_RSK)
        renderFrame("08_village_resumed")
    }
}
