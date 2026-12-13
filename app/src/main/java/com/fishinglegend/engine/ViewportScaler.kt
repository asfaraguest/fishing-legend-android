package com.fishinglegend.engine

import kotlin.math.min
import kotlin.math.roundToInt

data class ViewportRect(
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float,
    val scale: Float,
    val logicalWidth: Int = ViewportScaler.LOGICAL_WIDTH,
    val logicalHeight: Int = ViewportScaler.DEFAULT_PORTRAIT_HEIGHT
) {
    val width: Float get() = right - left
    val height: Float get() = bottom - top
}

data class LogicalPoint(val x: Int, val y: Int)

/**
 * Portrait-first aspect-ratio-preserving scaler with fixed 320px logical width
 * and dynamic logical height H (320 x H) matching the host viewport.
 * Never squishes or clips the playfield.
 */
object ViewportScaler {
    const val LOGICAL_WIDTH = 320
    const val DEFAULT_PORTRAIT_HEIGHT = 480
    const val MIN_PORTRAIT_HEIGHT = 240
    const val MAX_PORTRAIT_HEIGHT = 600

    fun computeLogicalHeight(viewWidth: Int, viewHeight: Int): Int {
        if (viewWidth <= 0 || viewHeight <= 0) {
            return DEFAULT_PORTRAIT_HEIGHT
        }
        if (viewWidth >= viewHeight) {
            return MIN_PORTRAIT_HEIGHT
        }
        val h = (LOGICAL_WIDTH.toFloat() * viewHeight.toFloat() / viewWidth.toFloat()).roundToInt()
        return h.coerceIn(MIN_PORTRAIT_HEIGHT, MAX_PORTRAIT_HEIGHT)
    }

    fun computeViewport(viewWidth: Int, viewHeight: Int): ViewportRect {
        if (viewWidth <= 0 || viewHeight <= 0) {
            return ViewportRect(0f, 0f, 0f, 0f, 0f)
        }
        val logicalH = computeLogicalHeight(viewWidth, viewHeight)
        val scale = min(
            viewWidth.toFloat() / LOGICAL_WIDTH.toFloat(),
            viewHeight.toFloat() / logicalH.toFloat()
        )
        val scaledW = LOGICAL_WIDTH * scale
        val scaledH = logicalH * scale
        val left = (viewWidth - scaledW) * 0.5f
        val top = (viewHeight - scaledH) * 0.5f
        return ViewportRect(
            left = left,
            top = top,
            right = left + scaledW,
            bottom = top + scaledH,
            scale = scale,
            logicalWidth = LOGICAL_WIDTH,
            logicalHeight = logicalH
        )
    }

    fun screenToLogical(viewX: Float, viewY: Float, viewport: ViewportRect): LogicalPoint? {
        if (viewport.scale <= 0f) return null
        val lx = ((viewX - viewport.left) / viewport.scale).toInt()
        val ly = ((viewY - viewport.top) / viewport.scale).toInt()
        if (lx < 0 || lx >= viewport.logicalWidth || ly < 0 || ly >= viewport.logicalHeight) {
            return null
        }
        return LogicalPoint(lx, ly)
    }
}
