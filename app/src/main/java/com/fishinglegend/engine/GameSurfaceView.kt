package com.fishinglegend.engine

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.SurfaceHolder
import android.view.SurfaceView
import defpackage.FeFish
import javax.microedition.lcdui.Canvas as J2meCanvas
import javax.microedition.lcdui.Display
import javax.microedition.lcdui.Graphics

/**
 * Native Android SurfaceView hosting the ported J2ME Fishing Legend game.
 * Preserves the 320x240 logical aspect ratio without squishing or clipping.
 */
class GameSurfaceView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : SurfaceView(context, attrs, defStyleAttr), SurfaceHolder.Callback, J2meCanvas.RenderHost {

    private val surfaceLock = Any()
    private var surfaceReady = false
    private var viewportBackgroundColor: Int = Color.rgb(16, 32, 99)

    private var midlet: FeFish? = null
    private var j2meCanvas: J2meCanvas? = null

    lateinit var inputBridge: GameInputBridge
        private set

    @Volatile
    private var currentViewport: ViewportRect = ViewportRect(0f, 0f, 0f, 0f, 0f)

    init {
        J2meContext.init(context)
        holder.addCallback(this)
        isFocusable = true
        isFocusableInTouchMode = true
        initGame()
    }

    private fun initGame() {
        val gameMidlet = FeFish()
        midlet = gameMidlet
        gameMidlet.startApp()
        val canvas = Display.getDisplay(gameMidlet).current
            ?: throw IllegalStateException("FeFish did not set a current Canvas")
        j2meCanvas = canvas
        canvas.setRenderHost(this)
        inputBridge = GameInputBridge(canvas)
    }

    fun setViewportBackgroundColor(color: Int) {
        viewportBackgroundColor = color
    }

    fun onResume() {
        j2meCanvas?.showNotify()
    }

    fun onPause() {
        j2meCanvas?.hideNotify()
    }

    fun onDestroy() {
        midlet?.destroyApp(true)
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        synchronized(surfaceLock) {
            surfaceReady = true
            currentViewport = ViewportScaler.computeViewport(width, height)
        }
        j2meCanvas?.repaint()
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
        synchronized(surfaceLock) {
            currentViewport = ViewportScaler.computeViewport(width, height)
        }
        j2meCanvas?.repaint()
    }

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        synchronized(surfaceLock) {
            surfaceReady = false
        }
    }

    override fun onCanvasRepaint(canvas: J2meCanvas) {
        synchronized(surfaceLock) {
            if (!surfaceReady) return
            val vp = currentViewport
            if (vp.scale <= 0f) return

            val androidCanvas = try {
                holder.lockCanvas()
            } catch (_: Exception) {
                null
            } ?: return

            try {
                androidCanvas.drawColor(viewportBackgroundColor)
                val saveCount = androidCanvas.save()
                androidCanvas.translate(vp.left, vp.top)
                androidCanvas.scale(vp.scale, vp.scale)
                androidCanvas.clipRect(
                    0f,
                    0f,
                    ViewportScaler.LOGICAL_WIDTH.toFloat(),
                    ViewportScaler.LOGICAL_HEIGHT.toFloat()
                )
                val g = Graphics(
                    androidCanvas,
                    ViewportScaler.LOGICAL_WIDTH,
                    ViewportScaler.LOGICAL_HEIGHT
                )
                canvas.paint(g)
                androidCanvas.restoreToCount(saveCount)
            } finally {
                try {
                    holder.unlockCanvasAndPost(androidCanvas)
                } catch (_: Exception) {
                }
            }
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        val vp = currentViewport
        val pt = ViewportScaler.screenToLogical(event.x, event.y, vp)
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                if (pt != null) {
                    inputBridge.pointerPressed(pt.x, pt.y)
                }
                return true
            }
            MotionEvent.ACTION_MOVE -> {
                if (pt != null) {
                    inputBridge.pointerDragged(pt.x, pt.y)
                }
                return true
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                val lx = pt?.x ?: 0
                val ly = pt?.y ?: 0
                inputBridge.pointerReleased(lx, ly)
                return true
            }
        }
        return super.onTouchEvent(event)
    }
}
