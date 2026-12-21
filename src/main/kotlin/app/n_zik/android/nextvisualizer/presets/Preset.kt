package app.n_zik.android.nextvisualizer.presets

import android.graphics.*
import app.n_zik.android.nextvisualizer.painters.Painter
import app.n_zik.android.nextvisualizer.painters.fft.FftBar
import app.n_zik.android.nextvisualizer.painters.fft.FftCLine
import app.n_zik.android.nextvisualizer.painters.fft.FftCWaveRgb
import app.n_zik.android.nextvisualizer.painters.layers.Background
import app.n_zik.android.nextvisualizer.painters.layers.Icon
import app.n_zik.android.nextvisualizer.painters.modifier.Compose
import app.n_zik.android.nextvisualizer.painters.modifier.Rotate
import app.n_zik.android.nextvisualizer.painters.modifier.Scale
import app.n_zik.android.nextvisualizer.painters.modifier.Shake

class Preset {
    companion object {

        /**
         * Feel free to add your awesome preset here ;)
         * Hint: You can use `Compose` painter to group multiple painters together as a single painter
         */
        fun getPreset(name: String): Painter {
            return when (name) {
                "debug" -> FftBar()
                else -> FftBar()
            }
        }

        fun getPresetWithBitmap(name: String, bitmap: Bitmap): Painter {
            return when (name) {
                "cIcon" -> Compose(Rotate(FftCLine()), Icon(Icon.getCircledBitmap(bitmap)))
                "cWaveRgbIcon" -> Compose(
                    Rotate(FftCWaveRgb()),
                    Icon(Icon.getCircledBitmap(bitmap))
                )
                "liveBg" -> Scale(Shake(Background(bitmap)), scaleX = 1.02f, scaleY = 1.02f)
                "debug" -> Icon(bitmap)
                else -> Icon(bitmap)
            }
        }
    }
}


