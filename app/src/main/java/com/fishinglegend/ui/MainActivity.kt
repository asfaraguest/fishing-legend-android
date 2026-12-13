package com.fishinglegend.ui

import android.graphics.Color
import android.graphics.Rect
import android.os.Bundle
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.fishinglegend.R
import com.fishinglegend.engine.GameInputBridge
import com.fishinglegend.engine.GameSurfaceView

class MainActivity : AppCompatActivity() {

    private lateinit var rootContainer: View
    private lateinit var gameViewportContainer: FrameLayout
    private lateinit var gameSurfaceView: GameSurfaceView
    private lateinit var touchOverlay: TouchOverlay
    private lateinit var virtualPadView: VirtualPadView

    private val tempRect = Rect()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_main)

        rootContainer = findViewById(R.id.root_container)
        gameViewportContainer = findViewById(R.id.game_viewport_container)
        gameSurfaceView = findViewById(R.id.game_surface_view)
        touchOverlay = findViewById(R.id.touch_overlay)
        virtualPadView = findViewById(R.id.virtual_pad_view)

        setupEdgeToEdgeInsets()

        gameSurfaceView.setViewportBackgroundColor(Color.rgb(16, 32, 99)) // #102063
        virtualPadView.inputBridge = gameSurfaceView.inputBridge

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                gameSurfaceView.inputBridge.keyPressed(GameInputBridge.KEY_RSK)
                gameSurfaceView.inputBridge.keyReleased(GameInputBridge.KEY_RSK)
            }
        })
    }

    private fun setupEdgeToEdgeInsets() {
        WindowInsetsControllerCompat(window, rootContainer).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        ViewCompat.setOnApplyWindowInsetsListener(rootContainer) { view, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        if (ev.actionMasked == MotionEvent.ACTION_DOWN) {
            gameViewportContainer.getGlobalVisibleRect(tempRect)
            val rx = ev.rawX.toInt()
            val ry = ev.rawY.toInt()
            if (tempRect.contains(rx, ry)) {
                val loc = IntArray(2)
                touchOverlay.getLocationOnScreen(loc)
                touchOverlay.showTap(ev.rawX - loc[0], ev.rawY - loc[1])
            }
        }
        return super.dispatchTouchEvent(ev)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        val mapped = mapHardwareKey(keyCode)
        if (mapped != 0) {
            if ((event?.repeatCount ?: 0) > 0) {
                gameSurfaceView.inputBridge.keyRepeated(mapped)
            } else {
                gameSurfaceView.inputBridge.keyPressed(mapped)
            }
            return true
        }
        return super.onKeyDown(keyCode, event)
    }

    override fun onKeyUp(keyCode: Int, event: KeyEvent?): Boolean {
        val mapped = mapHardwareKey(keyCode)
        if (mapped != 0) {
            gameSurfaceView.inputBridge.keyReleased(mapped)
            return true
        }
        return super.onKeyUp(keyCode, event)
    }

    private fun mapHardwareKey(keyCode: Int): Int = when (keyCode) {
        KeyEvent.KEYCODE_DPAD_UP -> GameInputBridge.KEY_UP
        KeyEvent.KEYCODE_DPAD_DOWN -> GameInputBridge.KEY_DOWN
        KeyEvent.KEYCODE_DPAD_LEFT -> GameInputBridge.KEY_LEFT
        KeyEvent.KEYCODE_DPAD_RIGHT -> GameInputBridge.KEY_RIGHT
        KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> GameInputBridge.KEY_FIRE
        KeyEvent.KEYCODE_MENU -> GameInputBridge.KEY_LSK
        KeyEvent.KEYCODE_STAR -> GameInputBridge.KEY_STAR
        KeyEvent.KEYCODE_POUND -> GameInputBridge.KEY_POUND
        else -> 0
    }

    override fun onResume() {
        super.onResume()
        gameSurfaceView.onResume()
    }

    override fun onPause() {
        gameSurfaceView.onPause()
        super.onPause()
    }

    override fun onDestroy() {
        gameSurfaceView.onDestroy()
        super.onDestroy()
    }
}
