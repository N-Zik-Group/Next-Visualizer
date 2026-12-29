package app.n_zik.android.nextvisualizer.painters.fft

import kotlin.math.PI
import kotlin.math.min
import android.graphics.Canvas
import android.graphics.Path
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction
import app.n_zik.android.nextvisualizer.painters.Painter

/** Each circular painter owns its path. Only polygon edges sample the next band. */
internal class CircularBandPath(
    private val painter: Painter,
    private val sloped: Boolean,
    private val spectrum: () -> PolynomialSplineFunction,
) {
    private val path = Path()

    fun draw(canvas: Canvas, side: String, count: Int, radiusRatio: Float, gap: Float) {
        val radius = min(canvas.width, canvas.height) / 2f * radiusRatio
        val gapAngle = gap / radius
        val angle = 2 * PI.toFloat() / count - gapAngle
        painter.drawHelper(
            canvas, side, .5f, .5f,
            da = { drawBands(canvas, count, radius, gapAngle, angle, Side.OUTER) },
            db = { drawBands(canvas, count, radius, gapAngle, angle, Side.INNER) },
            dab = { drawBands(canvas, count, radius, gapAngle, angle, Side.BOTH) },
        )
        path.reset()
    }

    private fun drawBands(canvas: Canvas, count: Int, radius: Float, gapAngle: Float, angle: Float, side: Side) {
        for (index in 0 until count) {
            val first = spectrum().value(index.toDouble()).toFloat()
            val last = if (sloped) spectrum().value((index + 1).toDouble()).toFloat() else first
            val start = (angle + gapAngle) * index
            val end = angle * (index + 1) + gapAngle * index
            val start1 = painter.toCartesian(side.base(radius, first), start)
            val stop1 = painter.toCartesian(side.tip(radius, first), start)
            val start2 = painter.toCartesian(side.base(radius, last), end)
            val stop2 = painter.toCartesian(side.tip(radius, last), end)
            path.moveTo(start1[0], start1[1])
            path.lineTo(stop1[0], stop1[1])
            path.lineTo(stop2[0], stop2[1])
            path.lineTo(start2[0], start2[1])
            path.close()
        }
        canvas.drawPath(path, painter.paint)
    }

    private enum class Side {
        OUTER, INNER, BOTH;

        fun base(radius: Float, amplitude: Float) = if (this == BOTH) radius + amplitude else radius

        fun tip(radius: Float, amplitude: Float) = if (this == OUTER) radius + amplitude else radius - amplitude
    }
}
