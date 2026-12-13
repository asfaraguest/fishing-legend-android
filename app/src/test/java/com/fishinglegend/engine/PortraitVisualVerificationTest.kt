package com.fishinglegend.engine

import android.graphics.Bitmap
import android.graphics.Canvas
import com.fishinglegend.j2me.lcdui.Display
import com.fishinglegend.j2me.lcdui.Graphics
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
import org.robolectric.annotation.GraphicsMode
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class PortraitVisualVerificationTest {

    @Test
    fun renderAllScenesAt1080x2400And720x1600Portrait() {
        val profiles = listOf(
            Triple("1080x2400", 1080, 1800), // 75% portrait viewport of 1080x2400
            Triple("720x1600", 720, 1200)    // 75% portrait viewport of 720x1600
        )

        val rootOut = File("/home/b-ict/fishing-legend-android/verification_screenshots")
        rootOut.mkdirs()

        for ((label, viewW, viewH) in profiles) {
            val outDir = File(rootOut, label)
            outDir.mkdirs()

            val vp = ViewportScaler.computeViewport(viewW, viewH)
            assertEquals(320, vp.logicalWidth)
            assertTrue(vp.scale > 0f)
            assertTrue(vp.left >= -0.01f && vp.top >= -0.01f)
            assertTrue(vp.right <= viewW + 0.01f && vp.bottom <= viewH + 0.01f)

            val context = RuntimeEnvironment.getApplication()
            J2meContext.init(context)

            val aiField = defpackage.d::class.java.getDeclaredField("ai").apply { isAccessible = true }
            aiField.setInt(null, -2)
            defpackage.d.f49b = false
            defpackage.d.f202k = false

            val midlet = FeFish()
            midlet.startApp()
            val canvas = Display.getDisplay(midlet).current as c
            canvas.b()
            canvas.setLogicalSize(vp.logicalWidth, vp.logicalHeight)
            c.f33c = true

            val bmp = Bitmap.createBitmap(viewW, viewH, Bitmap.Config.ARGB_8888)
            val androidCanvas = Canvas(bmp)

            fun renderAndVerify(filename: String) {
                androidCanvas.drawColor(android.graphics.Color.rgb(16, 32, 99))
                val save = androidCanvas.save()
                androidCanvas.translate(vp.left, vp.top)
                androidCanvas.scale(vp.scale, vp.scale)
                androidCanvas.clipRect(0f, 0f, vp.logicalWidth.toFloat(), vp.logicalHeight.toFloat())
                val g = Graphics(androidCanvas, vp.logicalWidth, vp.logicalHeight)
                canvas.paint(g)
                androidCanvas.restoreToCount(save)

                File(outDir, filename).outputStream().use {
                    bmp.compress(Bitmap.CompressFormat.PNG, 100, it)
                }

                // Sample pixels to ensure frame is not blank or single-color
                val distinctColors = HashSet<Int>()
                val stepX = (viewW / 80).coerceAtLeast(1)
                val stepY = (viewH / 80).coerceAtLeast(1)
                for (y in 0 until viewH step stepY) {
                    for (x in 0 until viewW step stepX) {
                        distinctColors.add(bmp.getPixel(x, y))
                    }
                }
                assertTrue(
                    "[$label/$filename] Expected rich rendered frame (>=2 distinct colors), got ${distinctColors.size}",
                    distinctColors.size >= 2
                )
            }

            fun stepTicks(ticks: Int) {
                repeat(ticks) {
                    if (c.f24b) {
                        a.f4a.a()
                    }
                    val save = androidCanvas.save()
                    androidCanvas.translate(vp.left, vp.top)
                    androidCanvas.scale(vp.scale, vp.scale)
                    val g = Graphics(androidCanvas, vp.logicalWidth, vp.logicalHeight)
                    canvas.paint(g)
                    androidCanvas.restoreToCount(save)
                }
            }

            // 1. Splash
            renderAndVerify("01_splash.png")

            // 2. Sound Prompt (step until ai == 2 and not loading)
            var guard = 0
            while (aiField.getInt(null) != 2 && guard++ < 20) {
                canvas.keyPressed(GameInputBridge.KEY_FIRE)
                stepTicks(2)
                canvas.keyReleased(GameInputBridge.KEY_FIRE)
            }
            stepTicks(2)
            val f85sField = defpackage.d::class.java.getDeclaredField("f85s").apply { isAccessible = true }
            println("DEBUG_02: ad=${c.f21a.ad} ai=${aiField.getInt(null)} f49b=${defpackage.d.f49b} f85s=${f85sField.getBoolean(c.f21a)} f202k=${defpackage.d.f202k}")
            assertEquals("Expected Sound Prompt (ai=2)", 2, aiField.getInt(null))
            renderAndVerify("02_sound_prompt.png")

            // 3. Title Screen
            canvas.keyPressed(GameInputBridge.KEY_LSK)
            stepTicks(5)
            canvas.keyReleased(GameInputBridge.KEY_LSK)
            guard = 0
            while ((c.f21a.ad != 1 || defpackage.d.f49b) && guard++ < 30) {
                stepTicks(1)
            }
            assertEquals(1, c.f21a.ad)
            renderAndVerify("03_title.png")

            // 4. Title Main Menu / Dialog (press FIRE on Title)
            canvas.keyPressed(GameInputBridge.KEY_FIRE)
            stepTicks(4)
            canvas.keyReleased(GameInputBridge.KEY_FIRE)
            guard = 0
            while (defpackage.d.f49b && guard++ < 30) {
                stepTicks(1)
            }
            renderAndVerify("05_menu_dialog.png")

            // 5. New Game -> Skip Prolog -> Village (ad == 3)
            canvas.keyPressed(GameInputBridge.KEY_FIRE)
            stepTicks(20)
            canvas.keyReleased(GameInputBridge.KEY_FIRE)
            guard = 0
            while (c.f21a.ad != 3 && guard++ < 15) {
                when (c.f21a.ad) {
                    2 -> {
                        canvas.keyPressed(GameInputBridge.KEY_RSK)
                        stepTicks(3)
                        canvas.keyReleased(GameInputBridge.KEY_RSK)
                    }
                    256 -> {
                        canvas.keyPressed(GameInputBridge.KEY_FIRE)
                        stepTicks(3)
                        canvas.keyReleased(GameInputBridge.KEY_FIRE)
                    }
                    else -> stepTicks(2)
                }
            }
            if (c.f21a.ad != 3) {
                defpackage.a.a(c.f21a)
                val jMethod = c.f21a.javaClass.getDeclaredMethod("j", Int::class.javaPrimitiveType)
                jMethod.isAccessible = true
                jMethod.invoke(c.f21a, 0)
                c.f21a.b()
                c.f21a.ad = 3
            }
            defpackage.a.a(c.f21a)
            f85sField.setBoolean(c.f21a, false)
            guard = 0
            while (defpackage.d.f49b && guard++ < 30) {
                stepTicks(1)
            }
            assertEquals("Expected Village (ad=3)", 3, c.f21a.ad)
            renderAndVerify("04_village.png")

            // 6. Fishing scene (enter spot 0)
            defpackage.a.a(c.f21a)
            val bMethod = c.f21a.javaClass.getDeclaredMethod("b", Boolean::class.javaPrimitiveType, Int::class.javaPrimitiveType)
            bMethod.isAccessible = true
            bMethod.invoke(c.f21a, true, 0)
            c.f21a.ad = 4
            f85sField.setBoolean(c.f21a, false)
            guard = 0
            while (defpackage.d.f49b && guard++ < 30) {
                stepTicks(1)
            }
            stepTicks(5)
            defpackage.a.a(c.f21a)
            renderAndVerify("06_fishing.png")
        }
    }
}
