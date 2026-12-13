package com.fishinglegend.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.SystemClock
import android.util.AttributeSet
import android.view.View

/**
 * Non-intercepting overlay over [com.fishinglegend.engine.GameSurfaceView] that renders
 * subtle aquatic ripple feedback when the player taps directly on the game canvas.
 */
class TouchOverlay @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private data class Ripple(
        val x: Float,
        val y: Float,
        val startTimeMs: Long
    )

    private val ripples = mutableListOf<Ripple>()
    private val density = resources.displayMetrics.density

    private val ringPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 2f * density
        color = Color.rgb(70, 255, 80) // #46FF50 game accent
    }

    private val innerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 1.25f * density
        color = Color.WHITE
    }

    fun showTap(localX: Float, localY: Float) {
        if (localX < 0f || localY < 0f || localX > width || localY > height) return
        ripples.add(Ripple(localX, localY, SystemClock.uptimeMillis()))
        if (ripples.size > 6) {
            ripples.removeAt(0)
        }
        postInvalidateOnAnimation()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (ripples.isEmpty()) return

        val now = SystemClock.uptimeMillis()
        val durationMs = 260f
        val maxRadius = 22f * density
        val minRadius = 5f * density

        val iter = ripples.iterator()
        while (iter.hasNext()) {
            val r = iter.next()
            val progress = (now - r.startTimeMs) / durationMs
            if (progress >= 1f) {
                iter.remove()
                continue
            }
            val eased = 1f - (1f - progress) * (1f - progress)
            val radius = minRadius + (maxRadius - minRadius) * eased
            val alpha = ((1f - progress) * 200f).toInt().coerceIn(0, 255)

            ringPaint.alpha = alpha
            innerPaint.alpha = (alpha * 0.8f).toInt()
            canvas.drawCircle(r.x, r.y, radius, ringPaint)
            canvas.drawCircle(r.x, r.y, radius * 0.55f, innerPaint)
        }

        if (ripples.isNotEmpty()) {
            postInvalidateOnAnimation()
        }
    }
}
