package app.n_zik.android.nextvisualizer.painters.fft

import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction

import app.n_zik.android.nextvisualizer.audio.VisualizerHelper
import app.n_zik.android.nextvisualizer.painters.Painter

/** Each painter retains its own gravity history and spectrum buffer between frames. */
internal class FftFrame(private val painter: Painter, private val circular: Boolean) {
    private val bins = DoubleArray(if (circular) 260 else 256)
    private var points = emptyArray<Painter.GravityModel>()
    var skipFrame = false
        private set

    fun calculate(
        helper: VisualizerHelper,
        startHz: Int,
        endHz: Int,
        num: Int,
        interpolator: String,
        mirror: Boolean,
        power: Boolean,
        amplitude: Float,
        skipQuiet: Boolean = true,
    ): PolynomialSplineFunction? {
        val filled = helper.fillFftMagnitudeRange(startHz, endHz, bins)
        skipFrame = skipQuiet && (0 until filled).none { bins[it] > 5f }
        if (skipFrame) return null

        if (power) painter.applyPowerFft(bins, filled)
        val samples = if (mirror) painter.getMirrorFft(bins.copyOfRange(0, filled)) else bins
        val size = when {
            mirror -> samples.size
            circular -> painter.fillCircleFft(bins, filled, bins)
            else -> filled
        }
        if (points.size != size) points = Array(size) { Painter.GravityModel() }
        points.forEachIndexed { index, bar -> bar.update(samples[index].toFloat() * amplitude) }

        return if (circular) painter.interpolateFftCircle(points, num, interpolator)
        else painter.interpolateFft(points, num, interpolator)
    }
}
