package app.n_zik.android.nextvisualizer.painters.fft

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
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

    private val frame = FftFrame(this, circular = true)
    lateinit var psf: PolynomialSplineFunction
    private val bands = CircularBandPath(this, sloped = false) { psf }

    override fun calc(helper: VisualizerHelper) {
        frame.calculate(
            helper, startHz, endHz, num, interpolator, mirror, power, ampR,
        )?.let { psf = it }
    }

    override fun draw(canvas: Canvas, helper: VisualizerHelper) {
        if (frame.skipFrame) return

        bands.draw(canvas, side, num, radiusR, gapX)
    }
}
