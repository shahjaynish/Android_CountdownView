package com.ext.countdownview

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.os.CountDownTimer
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import kotlin.math.min

class CountdownView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : AppCompatTextView(context, attrs, defStyleAttr) {

    /* ---------------- TIME ---------------- */

    private var totalMillis = 0L
    private var remainingMillis = 0L
    private var isRunning = false
    private var showHours = false

    private var timer: CountDownTimer? = null

    private var showCircle = true


    /* ---------------- CALLBACKS ---------------- */

    var onFinishListener: (() -> Unit)? = null
    var textFormatter: ((Long) -> String)? = null

    /* ---------------- CIRCLE ---------------- */

    private val circlePaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var strokeWidth = 12f

    init {
        initAttrs(attrs)
        setupPaints()
    }

    private fun initAttrs(attrs: AttributeSet?) {
        val ta = context.obtainStyledAttributes(attrs, R.styleable.CountdownView)

        val durationSec = ta.getInt(R.styleable.CountdownView_cv_duration, 0)
        totalMillis = durationSec * 1000L
        remainingMillis = totalMillis

        showHours = ta.getBoolean(R.styleable.CountdownView_cv_showHours, false)

        circlePaint.color = ta.getColor(
            R.styleable.CountdownView_cv_circleColor,
            0x33000000
        )

        progressPaint.color = ta.getColor(
            R.styleable.CountdownView_cv_progressColor,
            currentTextColor
        )

        strokeWidth = ta.getDimension(
            R.styleable.CountdownView_cv_strokeWidth,
            12f
        )

        showCircle = ta.getBoolean(
            R.styleable.CountdownView_cv_showCircle,
            true
        )


        setTextColor(
            ta.getColor(R.styleable.CountdownView_cv_textColor, currentTextColor)
        )

        setTextSize(
            pxToSp(
                ta.getDimension(
                    R.styleable.CountdownView_cv_textSize,
                    textSize
                )
            )
        )

        val autoStart = ta.getBoolean(R.styleable.CountdownView_cv_autoStart, false)
        ta.recycle()

        if (autoStart && totalMillis > 0) start()
        updateText()
    }

    private fun setupPaints() {
        circlePaint.style = Paint.Style.STROKE
        progressPaint.style = Paint.Style.STROKE

        circlePaint.strokeWidth = strokeWidth
        progressPaint.strokeWidth = strokeWidth
    }

    /* ---------------- CONTROL ---------------- */

    fun start() {
        if (isRunning || totalMillis <= 0) return

        isRunning = true
        timer = object : CountDownTimer(remainingMillis, 1000) {
            override fun onTick(millis: Long) {
                remainingMillis = millis
                updateText()
                invalidate()
            }

            override fun onFinish() {
                remainingMillis = 0
                updateText()
                invalidate()
                isRunning = false
                onFinishListener?.invoke()
            }
        }.start()
    }

    fun pause() {
        if (!isRunning) return
        timer?.cancel()
        isRunning = false
    }

    fun resume() {
        if (isRunning || remainingMillis <= 0) return
        start()
    }

    fun reset() {
        pause()
        remainingMillis = totalMillis
        updateText()
        invalidate()
    }

    /* ---------------- DRAW ---------------- */

    override fun onDraw(canvas: Canvas) {

        if (showCircle) {
            val radius = (min(width, height) / 2f) - strokeWidth
            val cx = width / 2f
            val cy = height / 2f

            // Background circle
            canvas.drawCircle(cx, cy, radius, circlePaint)

            // Progress arc
            val sweepAngle =
                if (totalMillis == 0L) 0f
                else (remainingMillis / totalMillis.toFloat()) * 360f

            canvas.drawArc(
                cx - radius,
                cy - radius,
                cx + radius,
                cy + radius,
                -90f,
                sweepAngle,
                false,
                progressPaint
            )
        }

        super.onDraw(canvas)
    }


    /* ---------------- TEXT ---------------- */

    private fun updateText() {
        text = textFormatter?.invoke(remainingMillis)
            ?: formatTime(remainingMillis)
    }

    private fun formatTime(millis: Long): String {
        val totalSeconds = millis / 1000
        val seconds = totalSeconds % 60
        val minutes = (totalSeconds / 60) % 60
        val hours = totalSeconds / 3600

        return if (showHours)
            String.format("%02d:%02d:%02d", hours, minutes, seconds)
        else
            String.format("%02d:%02d", minutes, seconds)
    }

    private fun pxToSp(px: Float): Float {
        return px / resources.displayMetrics.scaledDensity
    }
}
