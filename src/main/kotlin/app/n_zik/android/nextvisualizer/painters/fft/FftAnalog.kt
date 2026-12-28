package app.n_zik.android.nextvisualizer.painters.fft

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction

import app.n_zik.android.nextvisualizer.audio.VisualizerHelper
import app.n_zik.android.nextvisualizer.painters.Painter

class FftAnalog(
    override var paint: Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        style = Paint.Style.STROKE
        strokeWidth = 2f
    },
    var startHz: Int = 0,
    var endHz: Int = 2000,
    var num: Int = 128,
    var interpolator: String = "li",
    var mirror: Boolean = false,
    var power: Boolean = false,
    var ampR: Float = 1f
) : Painter() {

    private val frame = FftFrame(this, circular = false)
    private val path = Path()
    lateinit var psf: PolynomialSplineFunction

    override fun calc(helper: VisualizerHelper) {
        frame.calculate(
            helper, startHz, endHz, num, interpolator, mirror, power, ampR,
        )?.let { psf = it }
    }

    override fun draw(canvas: Canvas, helper: VisualizerHelper) {
        if (frame.skipFrame) return

        val width = canvas.width.toFloat()
        val gapWidth = width / num

        drawHelper(canvas, "a", 0f, .5f) {
            for (i in 0 until num) {
                if (i % 2 == 0)
                    if (i == 0)
                        path.moveTo(gapWidth * i, -psf.value(i.toDouble()).toFloat())
                    else
                        path.lineTo(gapWidth * i, -psf.value(i.toDouble()).toFloat())
                else
                    path.lineTo(gapWidth * i, psf.value(i.toDouble()).toFloat())
            }
            canvas.drawPath(path, paint)
        }
        path.reset()
    }
}
