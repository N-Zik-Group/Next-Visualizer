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

class FftCBar(
    val colorPaint: Int = Color.WHITE,
    override var paint: Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = colorPaint
        style = Paint.Style.FILL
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
    var gapX: Float = 4f,
    var ampR: Float = 1f
) : Painter() {

    private val path = Path()
    private val frame = FftFrame(this, circular = true)
    lateinit var psf: PolynomialSplineFunction

    override fun calc(helper: VisualizerHelper) {
        frame.calculate(
            helper, startHz, endHz, num, interpolator, mirror, power, ampR,
        )?.let { psf = it }
    }

    override fun draw(canvas: Canvas, helper: VisualizerHelper) {
        if (frame.skipFrame) return

        val shortest = min(canvas.width, canvas.height)
        val gapTheta = gapX / (shortest / 2f * radiusR)
        val angle = 2 * PI.toFloat() / num - gapTheta

        drawHelper(canvas, side, .5f, .5f, {
            for (i in 0 until num) {
                val start1 =
                    toCartesian(shortest / 2f * radiusR, (angle + gapTheta) * i)
                val stop1 = toCartesian(
                    shortest / 2f * radiusR + psf.value(i.toDouble()).toFloat(), (angle + gapTheta) * i
                )
                val start2 =
                    toCartesian(shortest / 2f * radiusR, angle * (i + 1) + gapTheta * i)
                val stop2 = toCartesian(
                    shortest / 2f * radiusR + psf.value(i.toDouble()).toFloat(), angle * (i + 1) + gapTheta * i
                )
                path.moveTo(start1[0], start1[1])
                path.lineTo(stop1[0], stop1[1])
                path.lineTo(stop2[0], stop2[1])
                path.lineTo(start2[0], start2[1])
                path.close()
            }
            canvas.drawPath(path, paint)
        }, {
            for (i in 0 until num) {
                val start1 =
                    toCartesian(shortest / 2f * radiusR, (angle + gapTheta) * i)
                val stop1 = toCartesian(
                    shortest / 2f * radiusR - psf.value(i.toDouble()).toFloat(), (angle + gapTheta) * i
                )
                val start2 =
                    toCartesian(shortest / 2f * radiusR, angle * (i + 1) + gapTheta * i)
                val stop2 = toCartesian(
                    shortest / 2f * radiusR - psf.value(i.toDouble()).toFloat(), angle * (i + 1) + gapTheta * i
                )
                path.moveTo(start1[0], start1[1])
                path.lineTo(stop1[0], stop1[1])
                path.lineTo(stop2[0], stop2[1])
                path.lineTo(start2[0], start2[1])
                path.close()
            }
            canvas.drawPath(path, paint)
        }, {
            for (i in 0 until num) {
                val start1 =
                    toCartesian(
                        shortest / 2f * radiusR + psf.value(i.toDouble()).toFloat(), (angle + gapTheta) * i
                    )
                val stop1 = toCartesian(
                    shortest / 2f * radiusR - psf.value(i.toDouble()).toFloat(), (angle + gapTheta) * i
                )
                val start2 =
                    toCartesian(
                        shortest / 2f * radiusR + psf.value(i.toDouble()).toFloat(), angle * (i + 1) + gapTheta * i
                    )
                val stop2 = toCartesian(
                    shortest / 2f * radiusR - psf.value(i.toDouble()).toFloat(), angle * (i + 1) + gapTheta * i
                )
                path.moveTo(start1[0], start1[1])
                path.lineTo(stop1[0], stop1[1])
                path.lineTo(stop2[0], stop2[1])
                path.lineTo(start2[0], start2[1])
                path.close()
            }
            canvas.drawPath(path, paint)
        })
        path.reset()
    }
}
