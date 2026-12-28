package app.n_zik.android.nextvisualizer.painters.fft

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction

import app.n_zik.android.nextvisualizer.audio.VisualizerHelper
import app.n_zik.android.nextvisualizer.painters.Painter

class FftWave(
    val colorPaint: Int = Color.WHITE,
    override var paint: Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = colorPaint
    },
    var startHz: Int = 0,
    var endHz: Int = 2000,
    var num: Int = 128,
    var interpolator: String = "sp",
    var side: String = "a",
    var mirror: Boolean = false,
    var power: Boolean = false,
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

        val sliceWidth = width / num
        if (paint.style == Paint.Style.STROKE) {
            path.moveTo(0f, -psf.value(0.0).toFloat())
            for (i in 1..num) {
                path.lineTo(sliceWidth * i, -psf.value(i.toDouble()).toFloat())
            }
        } else {
            path.moveTo(0f, 1f)
            for (i in 0..num) {
                path.lineTo(sliceWidth * i, -psf.value(i.toDouble()).toFloat())
            }
            path.lineTo(width, 1f)
            path.close()
        }
        drawHelper(canvas, side, 0f, .5f) { canvas.drawPath(path, paint) }
        path.reset()
    }
}
