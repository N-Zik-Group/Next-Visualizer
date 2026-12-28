package app.n_zik.android.nextvisualizer.painters.fft

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import kotlin.math.PI
import kotlin.math.min
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction

import app.n_zik.android.nextvisualizer.audio.VisualizerHelper
import app.n_zik.android.nextvisualizer.painters.Painter

class FftCWave(
    var colorPaint: Int = Color.TRANSPARENT,
    override var paint: Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = colorPaint
    },
    var startHz: Int = 0,
    var endHz: Int = 2000,
    var num: Int = 128,
    var interpolator: String = "sp",
    var side: String = "a",
    var mirror: Boolean = false,
    var power: Boolean = true,
    var radiusR: Float = .4f,
    var ampR: Float = .6f
) : Painter() {

    private val path = Path()
    private val frame = FftFrame(this, circular = true)
    lateinit var psf: PolynomialSplineFunction

    override fun calc(helper: VisualizerHelper) {
        frame.calculate(
            helper, startHz, endHz, num, interpolator, mirror, power, ampR,
            skipQuiet = paint.style == Paint.Style.STROKE,
        )?.let { psf = it }
    }

    override fun draw(canvas: Canvas, helper: VisualizerHelper) {
        if (frame.skipFrame) return

        val angle = 2 * PI.toFloat() / num
        val radius = min(canvas.width, canvas.height) / 2f * radiusR
        drawHelper(canvas, side, .5f, .5f, {
            appendRing(radius, angle, 1)
            drawRings(canvas, cutout = false)
        }, {
            appendRing(radius, angle, 0)
            appendRing(radius, angle, -1)
            drawRings(canvas, cutout = true)
        }, {
            appendRing(radius, angle, 1)
            appendRing(radius, angle, -1)
            drawRings(canvas, cutout = true)
        })
    }

    private fun appendRing(radius: Float, angle: Float, direction: Int) {
        for (i in 0..num) {
            val distance = if (direction == 0) radius else radius + direction * psf.value(i.toDouble()).toFloat()
            val point = toCartesian(distance, angle * i)
            if (i == 0) path.moveTo(point[0], point[1]) else path.lineTo(point[0], point[1])
        }
        path.close()
    }

    private fun drawRings(canvas: Canvas, cutout: Boolean) {
        if (cutout) path.fillType = Path.FillType.EVEN_ODD
        canvas.drawPath(path, paint)
        path.reset()
    }
}
