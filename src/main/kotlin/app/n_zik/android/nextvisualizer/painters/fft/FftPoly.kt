package app.n_zik.android.nextvisualizer.painters.fft

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction

import app.n_zik.android.nextvisualizer.audio.VisualizerHelper
import app.n_zik.android.nextvisualizer.painters.Painter

class FftPoly(
    override var paint: Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        style = Paint.Style.STROKE
        strokeWidth = 2f
    },
    var startHz: Int = 0,
    var endHz: Int = 2000,
    var num: Int = 128,
    var interpolator: String = "li",
    var side: String = "a",
    var mirror: Boolean = false,
    var power: Boolean = false,
    var gapX: Float = 0f,
    var ampR: Float = 1f
) : Painter() {

    private val path = Path()
    private val frame = FftFrame(this, circular = false)
    lateinit var psf: PolynomialSplineFunction

    override fun calc(helper: VisualizerHelper) {
        frame.calculate(
            helper, startHz, endHz, num, interpolator, mirror, power, ampR,
        )?.let { psf = it }
    }

    override fun draw(canvas: Canvas, helper: VisualizerHelper) {
        if (frame.skipFrame) return

        val width = canvas.width.toFloat()
        val barWidth = (width - (num + 1) * gapX) / num

        drawHelper(canvas, side, 0f, .5f, {
            for (i in 0 until num) {
                path.moveTo(barWidth * i + gapX * (i + 1), -psf.value(i.toDouble()).toFloat())
                path.lineTo(barWidth * (i + 1) + gapX * (i + 1), -psf.value((i + 1).toDouble()).toFloat())
                path.lineTo(barWidth * (i + 1) + gapX * (i + 1), 0f)
                path.lineTo(barWidth * i + gapX * (i + 1), 0f)
                path.close()
            }
            canvas.drawPath(path, paint)
        }, {
            for (i in 0 until num) {
                path.moveTo(barWidth * i + gapX * (i + 1), -psf.value(i.toDouble()).toFloat())
                path.lineTo(barWidth * (i + 1) + gapX * (i + 1), -psf.value((i + 1).toDouble()).toFloat())
                path.lineTo(barWidth * (i + 1) + gapX * (i + 1), psf.value((i + 1).toDouble()).toFloat())
                path.lineTo(barWidth * i + gapX * (i + 1), psf.value(i.toDouble()).toFloat())
                path.close()
            }
            canvas.drawPath(path, paint)
        })
        path.reset()
    }
}
