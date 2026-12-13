package com.fishinglegend.engine

import com.fishinglegend.j2me.lcdui.Canvas
import kotlin.math.abs

/**
 * Input bridge between Android UI (Virtual Pad + direct canvas touch) and the J2ME Canvas.
 */
class GameInputBridge(private val canvas: Canvas) {

    companion object {
        const val KEY_UP = -1
        const val KEY_DOWN = -2
        const val KEY_LEFT = -3
        const val KEY_RIGHT = -4
        const val KEY_FIRE = -5
        const val KEY_LSK = -6
        const val KEY_RSK = -7
        const val KEY_STAR = 117
        const val KEY_POUND = 106

        private const val SOFTKEY_BAR_HEIGHT = 12
        private const val DRAG_THRESHOLD_PX = 14
    }

    private var activePointerKey: Int = 0
    private var downX: Int = 0
    private var downY: Int = 0
    private var didDrag: Boolean = false
    private var dragDirectionKey: Int = 0

    fun keyPressed(keyCode: Int) {
        canvas.keyPressed(keyCode)
    }

    fun keyReleased(keyCode: Int) {
        canvas.keyReleased(keyCode)
    }

    fun keyRepeated(keyCode: Int) {
        canvas.keyPressed(keyCode)
    }

    fun pointerPressed(logicalX: Int, logicalY: Int) {
        downX = logicalX
        downY = logicalY
        didDrag = false
        dragDirectionKey = 0
        activePointerKey = 0

        val h = canvas.getHeight()
        if (logicalY >= h - SOFTKEY_BAR_HEIGHT) {
            activePointerKey = when {
                logicalX < 107 -> KEY_LSK
                logicalX >= 214 -> KEY_RSK
                else -> KEY_FIRE
            }
            canvas.keyPressed(activePointerKey)
        } else if (logicalX < 64 && logicalY >= h - 40) {
            activePointerKey = KEY_STAR
            canvas.keyPressed(activePointerKey)
        }
    }

    fun pointerDragged(logicalX: Int, logicalY: Int) {
        if (activePointerKey != 0) return
        val dx = logicalX - downX
        val dy = logicalY - downY
        if (abs(dx) < DRAG_THRESHOLD_PX && abs(dy) < DRAG_THRESHOLD_PX) {
            return
        }
        didDrag = true
        val newDir = if (abs(dx) > abs(dy)) {
            if (dx > 0) KEY_RIGHT else KEY_LEFT
        } else {
            if (dy > 0) KEY_DOWN else KEY_UP
        }
        if (newDir != dragDirectionKey) {
            if (dragDirectionKey != 0) {
                canvas.keyReleased(dragDirectionKey)
            }
            dragDirectionKey = newDir
            canvas.keyPressed(newDir)
        }
    }

    fun pointerReleased(logicalX: Int, logicalY: Int) {
        if (activePointerKey != 0) {
            canvas.keyReleased(activePointerKey)
            activePointerKey = 0
            return
        }
        if (didDrag) {
            if (dragDirectionKey != 0) {
                canvas.keyReleased(dragDirectionKey)
                dragDirectionKey = 0
            }
            didDrag = false
            return
        }
        // Direct tap on playfield acts as Fire/OK
        canvas.keyPressed(KEY_FIRE)
        canvas.keyReleased(KEY_FIRE)
    }
}
