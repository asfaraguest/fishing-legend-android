package com.fishinglegend.engine

import kotlin.math.min

data class ViewportRect(
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float,
    val scale: Float
) {
    val width: Float get() = right - left
    val height: Float get() = bottom - top
}

data class LogicalPoint(val x: Int, val y: Int)

/**
 * Pure aspect-ratio-preserving scaler for the 320x240 logical J2ME display.
 * Guarantees the game is never squished or clipped across any portrait or landscape resolution.
 */
object ViewportScaler {
    const val LOGICAL_WIDTH = 320
    const val LOGICAL_HEIGHT = 240

    fun computeViewport(viewWidth: Int, viewHeight: Int): ViewportRect {
        if (viewWidth <= 0 || viewHeight <= 0) {
            return ViewportRect(0f, 0f, 0f, 0f, 0f)
        }
        val scale = min(
            viewWidth.toFloat() / LOGICAL_WIDTH.toFloat(),
            viewHeight.toFloat() / LOGICAL_HEIGHT.toFloat()
        )
        val scaledW = LOGICAL_WIDTH * scale
        val scaledH = LOGICAL_HEIGHT * scale
        val left = (viewWidth - scaledW) * 0.5f
        val top = (viewHeight - scaledH) * 0.5f
        return ViewportRect(
            left = left,
            top = top,
            right = left + scaledW,
            bottom = top + scaledH,
            scale = scale
        )
    }

    fun screenToLogical(viewX: Float, viewY: Float, viewport: ViewportRect): LogicalPoint? {
        if (viewport.scale <= 0f) return null
        val lx = ((viewX - viewport.left) / viewport.scale).toInt()
        val ly = ((viewY - viewport.top) / viewport.scale).toInt()
        if (lx < 0 || lx >= LOGICAL_WIDTH || ly < 0 || ly >= LOGICAL_HEIGHT) {
            return null
        }
        return LogicalPoint(lx, ly)
    }
}
