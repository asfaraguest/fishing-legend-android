package com.fishinglegend.ui

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.HapticFeedbackConstants
import android.view.MotionEvent
import android.view.View
import com.fishinglegend.engine.GameInputBridge
import kotlin.math.abs
import kotlin.math.hypot
import kotlin.math.min

/**
 * Responsive, multi-touch virtual game pad styled with Fishing Legend's
 * oceanic navy (#4859A6 / #242A65 / #102063), 1px bevels (#FFFFFF / #000000),
 * teal (#219E84), and brass/gold (#E6B84C) accents.
 */
class VirtualPadView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    enum class PadControl(val keyCode: Int) {
        UP(GameInputBridge.KEY_UP),
        DOWN(GameInputBridge.KEY_DOWN),
        LEFT(GameInputBridge.KEY_LEFT),
        RIGHT(GameInputBridge.KEY_RIGHT),
        FIRE(GameInputBridge.KEY_FIRE),
        LSK(GameInputBridge.KEY_LSK),
        RSK(GameInputBridge.KEY_RSK),
        STAR(GameInputBridge.KEY_STAR),
        POUND(GameInputBridge.KEY_POUND)
    }

    var inputBridge: GameInputBridge? = null

    private val density = resources.displayMetrics.density
    private val activePointers = mutableMapOf<Int, PadControl>()
    private val pointerStartWasDpad = mutableMapOf<Int, Boolean>()
    private val pressedCounts = mutableMapOf<PadControl, Int>()

    private val repeatHandler = Handler(Looper.getMainLooper())
    private var repeatingControl: PadControl? = null
    private val repeatRunnable = object : Runnable {
        override fun run() {
            val ctrl = repeatingControl ?: return
            if (isPressedControl(ctrl)) {
                inputBridge?.keyRepeated(ctrl.keyCode)
                repeatHandler.postDelayed(this, REPEAT_INTERVAL_MS)
            }
        }
    }

    // Geometry
    private var dpadCenterX = 0f
    private var dpadCenterY = 0f
    private var dpadRadius = 0f

    private var fireCenterX = 0f
    private var fireCenterY = 0f
    private var fireRadius = 0f

    private val lskRect = RectF()
    private val starRect = RectF()
    private val poundRect = RectF()
    private val rskRect = RectF()

    private val upRect = RectF()
    private val downRect = RectF()
    private val leftRect = RectF()
    private val rightRect = RectF()
    private val centerCapRect = RectF()

    // Paints
    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val goldLinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(230, 184, 76) // #E6B84C
        strokeWidth = 1.5f * density
    }
    private val bevelLightPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        style = Paint.Style.STROKE
        strokeWidth = 1.2f * density
    }
    private val bevelShadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        style = Paint.Style.STROKE
        strokeWidth = 1.2f * density
    }
    private val wellPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(8, 16, 56)
        style = Paint.Style.FILL
    }
    private val wellRimPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(33, 158, 132) // #219E84
        style = Paint.Style.STROKE
        strokeWidth = 1.5f * density
        alpha = 150
    }
    private val buttonFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }
    private val arrowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }
    private val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
    }
    private val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        color = Color.rgb(230, 184, 76)
        alpha = 135
        typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
    }
    private val arrowPath = Path()

    init {
        isClickable = true
        isFocusable = false
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        if (w <= 0 || h <= 0) return

        bgPaint.shader = LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            Color.rgb(16, 32, 99),  // #102063
            Color.rgb(11, 21, 66),  // #0B1542
            Shader.TileMode.CLAMP
        )

        val padH = h.toFloat()
        val padW = w.toFloat()
        val horizMargin = (12f * density).coerceAtMost(padW * 0.04f)
        val topMargin = 6f * density

        // Top softkey strip (~23% of pad height, clamped for ergonomics)
        val stripHeight = (padH * 0.22f).coerceIn(24f * density, 38f * density)
        val stripTop = topMargin
        val stripBottom = stripTop + stripHeight
        val gap = 8f * density
        val pillWidth = (padW - horizMargin * 2f - gap * 3f) / 4f

        lskRect.set(horizMargin, stripTop, horizMargin + pillWidth, stripBottom)
        starRect.set(lskRect.right + gap, stripTop, lskRect.right + gap + pillWidth, stripBottom)
        poundRect.set(starRect.right + gap, stripTop, starRect.right + gap + pillWidth, stripBottom)
        rskRect.set(poundRect.right + gap, stripTop, poundRect.right + gap + pillWidth, stripBottom)

        // Main control deck below strip
        val deckTop = stripBottom + 6f * density
        val deckBottom = padH - 6f * density
        val deckHeight = (deckBottom - deckTop).coerceAtLeast(48f * density)
        val deckCenterY = deckTop + deckHeight * 0.5f

        // D-Pad on left
        dpadCenterX = padW * 0.24f
        dpadCenterY = deckCenterY
        dpadRadius = min(deckHeight * 0.45f, padW * 0.19f)

        val armWidth = dpadRadius * 0.64f
        val halfArm = armWidth * 0.5f
        upRect.set(
            dpadCenterX - halfArm,
            dpadCenterY - dpadRadius,
            dpadCenterX + halfArm,
            dpadCenterY - halfArm * 0.65f
        )
        downRect.set(
            dpadCenterX - halfArm,
            dpadCenterY + halfArm * 0.65f,
            dpadCenterX + halfArm,
            dpadCenterY + dpadRadius
        )
        leftRect.set(
            dpadCenterX - dpadRadius,
            dpadCenterY - halfArm,
            dpadCenterX - halfArm * 0.65f,
            dpadCenterY + halfArm
        )
        rightRect.set(
            dpadCenterX + halfArm * 0.65f,
            dpadCenterY - halfArm,
            dpadCenterX + dpadRadius,
            dpadCenterY + halfArm
        )
        centerCapRect.set(
            dpadCenterX - halfArm * 0.65f,
            dpadCenterY - halfArm * 0.65f,
            dpadCenterX + halfArm * 0.65f,
            dpadCenterY + halfArm * 0.65f
        )

        // Fire / OK button on right
        fireCenterX = padW * 0.77f
        fireCenterY = deckCenterY
        fireRadius = min(deckHeight * 0.38f, padW * 0.15f)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w <= 0f || h <= 0f) return

        // Background + top gold/bevel divider
        canvas.drawRect(0f, 0f, w, h, bgPaint)
        canvas.drawLine(0f, 1f * density, w, 1f * density, goldLinePaint)

        // Top softkeys & special keys
        drawBevelPill(
            canvas, lskRect, "MENU",
            isPressedControl(PadControl.LSK),
            Color.rgb(72, 89, 166), Color.WHITE
        )
        drawBevelPill(
            canvas, starRect, "* INFO",
            isPressedControl(PadControl.STAR),
            Color.rgb(36, 42, 101), Color.rgb(33, 158, 132)
        )
        drawBevelPill(
            canvas, poundRect, "# ALT",
            isPressedControl(PadControl.POUND),
            Color.rgb(36, 42, 101), Color.rgb(206, 206, 206)
        )
        drawBevelPill(
            canvas, rskRect, "BACK",
            isPressedControl(PadControl.RSK),
            Color.rgb(72, 89, 166), Color.rgb(246, 214, 120)
        )

        // Center nautical emblem
        badgePaint.textSize = (9.5f * density).coerceAtMost(h * 0.065f)
        canvas.drawText("FISHING", w * 0.50f, dpadCenterY - 4f * density, badgePaint)
        canvas.drawText("LEGEND", w * 0.50f, dpadCenterY + 8f * density, badgePaint)

        // D-Pad recessed well
        canvas.drawCircle(dpadCenterX, dpadCenterY, dpadRadius * 1.12f, wellPaint)
        canvas.drawCircle(dpadCenterX, dpadCenterY, dpadRadius * 1.12f, wellRimPaint)

        // D-Pad arms
        drawDpadArm(canvas, upRect, PadControl.UP, 0f)
        drawDpadArm(canvas, rightRect, PadControl.RIGHT, 90f)
        drawDpadArm(canvas, downRect, PadControl.DOWN, 180f)
        drawDpadArm(canvas, leftRect, PadControl.LEFT, 270f)

        // D-Pad center cap
        buttonFillPaint.color = Color.rgb(36, 42, 101)
        canvas.drawRoundRect(centerCapRect, 3f * density, 3f * density, buttonFillPaint)

        // Action / OK button
        drawFireButton(canvas, isPressedControl(PadControl.FIRE))
    }

    private fun drawBevelPill(
        canvas: Canvas,
        rect: RectF,
        label: String,
        pressed: Boolean,
        baseColor: Int,
        textColor: Int
    ) {
        val offset = if (pressed) 1.5f * density else 0f
        val r = RectF(rect.left, rect.top + offset, rect.right, rect.bottom + offset)
        val radius = 5f * density

        buttonFillPaint.color = if (pressed) Color.rgb(33, 56, 140) else baseColor
        canvas.drawRoundRect(r, radius, radius, buttonFillPaint)

        // Top-left 1px highlight, bottom-right 1px shadow (inverted when pressed)
        bevelLightPaint.color = if (pressed) Color.BLACK else Color.WHITE
        bevelLightPaint.alpha = if (pressed) 180 else 210
        canvas.drawLine(r.left + radius, r.top, r.right - radius, r.top, bevelLightPaint)
        canvas.drawLine(r.left, r.top + radius, r.left, r.bottom - radius, bevelLightPaint)

        bevelShadowPaint.color = if (pressed) Color.rgb(70, 255, 80) else Color.BLACK
        bevelShadowPaint.alpha = 220
        canvas.drawLine(r.left + radius, r.bottom, r.right - radius, r.bottom, bevelShadowPaint)
        canvas.drawLine(r.right, r.top + radius, r.right, r.bottom - radius, bevelShadowPaint)

        labelPaint.color = if (pressed) Color.rgb(70, 255, 80) else textColor
        labelPaint.textSize = (r.height() * 0.42f).coerceIn(9f * density, 13f * density)
        val baseline = r.centerY() - (labelPaint.descent() + labelPaint.ascent()) * 0.5f
        canvas.drawText(label, r.centerX(), baseline, labelPaint)
    }

    private fun drawDpadArm(canvas: Canvas, rect: RectF, control: PadControl, angleDeg: Float) {
        val pressed = isPressedControl(control)
        val corner = 5f * density
        buttonFillPaint.color = if (pressed) Color.rgb(33, 56, 140) else Color.rgb(72, 89, 166)
        canvas.drawRoundRect(rect, corner, corner, buttonFillPaint)

        // Bevel outline
        bevelLightPaint.color = if (pressed) Color.rgb(70, 255, 80) else Color.WHITE
        bevelLightPaint.alpha = if (pressed) 230 else 190
        canvas.drawRoundRect(rect, corner, corner, bevelLightPaint)

        // Directional triangle
        val cx = rect.centerX()
        val cy = rect.centerY()
        val triSize = min(rect.width(), rect.height()) * 0.28f
        arrowPath.reset()
        arrowPath.moveTo(0f, -triSize)
        arrowPath.lineTo(triSize * 0.85f, triSize * 0.65f)
        arrowPath.lineTo(-triSize * 0.85f, triSize * 0.65f)
        arrowPath.close()

        arrowPaint.color = if (pressed) Color.rgb(70, 255, 80) else Color.WHITE
        canvas.save()
        canvas.translate(cx, cy)
        canvas.rotate(angleDeg)
        canvas.drawPath(arrowPath, arrowPaint)
        canvas.restore()
    }

    private fun drawFireButton(canvas: Canvas, pressed: Boolean) {
        val cy = fireCenterY + if (pressed) 1.5f * density else 0f

        // Recessed outer shadow well
        canvas.drawCircle(fireCenterX, fireCenterY, fireRadius * 1.13f, wellPaint)

        // Brass/Gold outer bezel ring
        buttonFillPaint.color = if (pressed) Color.rgb(184, 138, 40) else Color.rgb(230, 184, 76)
        canvas.drawCircle(fireCenterX, cy, fireRadius, buttonFillPaint)

        // Aquatic teal core
        buttonFillPaint.color = if (pressed) Color.rgb(8, 85, 66) else Color.rgb(33, 158, 132)
        canvas.drawCircle(fireCenterX, cy, fireRadius * 0.84f, buttonFillPaint)

        // Specular bevel ring
        bevelLightPaint.color = if (pressed) Color.rgb(70, 255, 80) else Color.WHITE
        bevelLightPaint.alpha = if (pressed) 240 else 185
        canvas.drawCircle(fireCenterX, cy, fireRadius * 0.84f, bevelLightPaint)

        labelPaint.color = if (pressed) Color.rgb(70, 255, 80) else Color.WHITE
        labelPaint.textSize = (fireRadius * 0.56f).coerceIn(12f * density, 18f * density)
        val baseline = cy - (labelPaint.descent() + labelPaint.ascent()) * 0.5f
        canvas.drawText("OK", fireCenterX, baseline, labelPaint)
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        val action = event.actionMasked
        val idx = event.actionIndex

        when (action) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_POINTER_DOWN -> {
                val pointerId = event.getPointerId(idx)
                val x = event.getX(idx)
                val y = event.getY(idx)
                val ctrl = hitTest(x, y, preferDpad = false)
                pointerStartWasDpad[pointerId] = isDpadControl(ctrl)
                if (ctrl != null) {
                    setPointerControl(pointerId, ctrl)
                }
                return true
            }

            MotionEvent.ACTION_MOVE -> {
                for (i in 0 until event.pointerCount) {
                    val pointerId = event.getPointerId(i)
                    val x = event.getX(i)
                    val y = event.getY(i)
                    val startedDpad = pointerStartWasDpad[pointerId] == true
                    val ctrl = if (startedDpad) {
                        hitTestDpad(x, y, maxRadiusScale = 1.45f)
                    } else {
                        hitTest(x, y, preferDpad = false)
                    }
                    setPointerControl(pointerId, ctrl)
                }
                return true
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP -> {
                val pointerId = event.getPointerId(idx)
                setPointerControl(pointerId, null)
                pointerStartWasDpad.remove(pointerId)
                return true
            }

            MotionEvent.ACTION_CANCEL -> {
                val allIds = activePointers.keys.toList()
                for (pointerId in allIds) {
                    setPointerControl(pointerId, null)
                }
                pointerStartWasDpad.clear()
                return true
            }
        }
        return super.onTouchEvent(event)
    }

    private fun hitTest(x: Float, y: Float, preferDpad: Boolean): PadControl? {
        if (!preferDpad) {
            val slop = 4f * density
            if (containsWithSlop(lskRect, x, y, slop)) return PadControl.LSK
            if (containsWithSlop(starRect, x, y, slop)) return PadControl.STAR
            if (containsWithSlop(poundRect, x, y, slop)) return PadControl.POUND
            if (containsWithSlop(rskRect, x, y, slop)) return PadControl.RSK

            if (hypot(x - fireCenterX, y - fireCenterY) <= fireRadius * 1.25f) {
                return PadControl.FIRE
            }
        }
        return hitTestDpad(x, y, maxRadiusScale = 1.25f)
    }

    private fun hitTestDpad(x: Float, y: Float, maxRadiusScale: Float): PadControl? {
        val dx = x - dpadCenterX
        val dy = y - dpadCenterY
        val dist = hypot(dx, dy)
        if (dist < dpadRadius * 0.14f || dist > dpadRadius * maxRadiusScale) {
            return null
        }
        return if (abs(dx) > abs(dy)) {
            if (dx > 0f) PadControl.RIGHT else PadControl.LEFT
        } else {
            if (dy > 0f) PadControl.DOWN else PadControl.UP
        }
    }

    private fun containsWithSlop(rect: RectF, x: Float, y: Float, slop: Float): Boolean {
        return x >= rect.left - slop && x <= rect.right + slop &&
            y >= rect.top - slop && y <= rect.bottom + slop
    }

    private fun setPointerControl(pointerId: Int, newControl: PadControl?) {
        val oldControl = activePointers[pointerId]
        if (oldControl == newControl) return

        if (oldControl != null) {
            activePointers.remove(pointerId)
            val count = (pressedCounts[oldControl] ?: 1) - 1
            if (count <= 0) {
                pressedCounts.remove(oldControl)
                inputBridge?.keyReleased(oldControl.keyCode)
                if (repeatingControl == oldControl) {
                    stopRepeat()
                }
            } else {
                pressedCounts[oldControl] = count
            }
        }

        if (newControl != null) {
            activePointers[pointerId] = newControl
            val prevCount = pressedCounts[newControl] ?: 0
            pressedCounts[newControl] = prevCount + 1
            if (prevCount == 0) {
                performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                inputBridge?.keyPressed(newControl.keyCode)
                if (isDpadControl(newControl)) {
                    startRepeat(newControl)
                }
            }
        }

        invalidate()
    }

    private fun isDpadControl(control: PadControl?): Boolean {
        return control == PadControl.UP ||
            control == PadControl.DOWN ||
            control == PadControl.LEFT ||
            control == PadControl.RIGHT
    }

    private fun isPressedControl(control: PadControl): Boolean {
        return (pressedCounts[control] ?: 0) > 0
    }

    private fun startRepeat(control: PadControl) {
        stopRepeat()
        repeatingControl = control
        repeatHandler.postDelayed(repeatRunnable, REPEAT_INITIAL_DELAY_MS)
    }

    private fun stopRepeat() {
        repeatingControl = null
        repeatHandler.removeCallbacks(repeatRunnable)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        stopRepeat()
        activePointers.clear()
        pointerStartWasDpad.clear()
        pressedCounts.clear()
    }

    companion object {
        private const val REPEAT_INITIAL_DELAY_MS = 280L
        private const val REPEAT_INTERVAL_MS = 120L
    }
}
