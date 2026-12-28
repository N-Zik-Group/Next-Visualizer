package app.n_zik.android.nextvisualizer.painters.fft

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import kotlin.math.PI
import kotlin.math.min
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction

import app.n_zik.android.nextvisualizer.audio.VisualizerHelper
import app.n_zik.android.nextvisualizer.painters.Painter

class FftCLine(
    val colorPaint: Int = Color.WHITE,
    override var paint: Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = colorPaint
        style = Paint.Style.STROKE
        strokeWidth = 2f
    },
    var startHz: Int = 0,
    var endHz: Int = 2000,
    var num: Int = 64,
    var interpolator: String = "li",
    var side: String = "a",
    var mirror: Boolean = false,
    var power: Boolean = true,
    var radiusR: Float = .4f,
    var ampR: Float = 1f
) : Painter() {

    private val frame = FftFrame(this, circular = true)
    lateinit var psf: PolynomialSplineFunction

    override fun calc(helper: VisualizerHelper) {
        frame.calculate(
            helper, startHz, endHz, num, interpolator, mirror, power, ampR,
        )?.let { psf = it }
    }

    override fun draw(canvas: Canvas, helper: VisualizerHelper) {
        if (frame.skipFrame) return

        val angle = 2 * PI.toFloat() / num
        val pts = FloatArray(4 * num)
        val shortest = min(canvas.width, canvas.height)

        drawHelper(canvas, side, .5f, .5f, {
            for (i in 0 until num) {
                val start =
                    toCartesian(shortest / 2f * radiusR, angle * i)
                val stop = toCartesian(
                    shortest / 2f * radiusR + psf.value(i.toDouble()).toFloat(), angle * i
                )
                pts[4 * i] = start[0];pts[4 * i + 1] = start[1]
                pts[4 * i + 2] = stop[0];pts[4 * i + 3] = stop[1]
            }
            canvas.drawLines(pts, paint)
        }, {
            for (i in 0 until num) {
                val start =
                    toCartesian(shortest / 2f * radiusR, angle * i)
                val stop = toCartesian(
                    shortest / 2f * radiusR - psf.value(i.toDouble()).toFloat(), angle * i
                )
                pts[4 * i] = start[0];pts[4 * i + 1] = start[1]
                pts[4 * i + 2] = stop[0];pts[4 * i + 3] = stop[1]
            }
            canvas.drawLines(pts, paint)
        }, {
            for (i in 0 until num) {
                val start =
                    toCartesian(
                        shortest / 2f * radiusR + psf.value(i.toDouble()).toFloat(), angle * i
                    )
                val stop = toCartesian(
                    shortest / 2f * radiusR - psf.value(i.toDouble()).toFloat(), angle * i
                )
                pts[4 * i] = start[0];pts[4 * i + 1] = start[1]
                pts[4 * i + 2] = stop[0];pts[4 * i + 3] = stop[1]
            }
            canvas.drawLines(pts, paint)
        })
    }
}
