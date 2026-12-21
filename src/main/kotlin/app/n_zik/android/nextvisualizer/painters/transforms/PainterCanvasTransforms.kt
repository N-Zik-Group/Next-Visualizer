package app.n_zik.android.nextvisualizer.painters.transforms

import android.graphics.Canvas

internal object PainterCanvasTransforms {
    fun rotateHelper(canvas: Canvas, rot: Float, xR: Float, yR: Float, d: () -> Unit) {
        canvas.save()
        canvas.rotate(rot, canvas.width * xR, canvas.height * yR)
        d()
        canvas.restore()
    }

    fun drawHelper(canvas: Canvas, side: String, xR: Float, yR: Float, d: () -> Unit) {
        canvas.save()
        when (side) {
            "a" -> {
                canvas.translate(canvas.width * xR, canvas.height * yR)
                d()
            }
            "b" -> {
                canvas.scale(1f, -1f, canvas.width / 2f, canvas.height / 2f)
                canvas.translate(canvas.width * xR, canvas.height * yR)
                d()
            }
            "ab" -> {
                canvas.translate(canvas.width * xR, canvas.height * yR)
                d()
                canvas.scale(1f, -1f)
                d()
            }
        }
        canvas.restore()
    }

    fun drawHelper(canvas: Canvas, side: String, xR: Float, yR: Float, d: () -> Unit, dab: () -> Unit) {
        canvas.save()
        when (side) {
            "a" -> {
                canvas.translate(canvas.width * xR, canvas.height * yR)
                d()
            }
            "b" -> {
                canvas.scale(1f, -1f, canvas.width / 2f, canvas.height / 2f)
                canvas.translate(canvas.width * xR, canvas.height * yR)
                d()
            }
            "ab" -> {
                canvas.translate(canvas.width * xR, canvas.height * yR)
                dab()
            }
        }
        canvas.restore()
    }

    fun drawHelper(
        canvas: Canvas, side: String, xR: Float, yR: Float, da: () -> Unit, db: () -> Unit, dab: () -> Unit
    ) {
        canvas.save()
        when (side) {
            "a" -> {
                canvas.translate(canvas.width * xR, canvas.height * yR)
                da()
            }
            "b" -> {
                canvas.translate(canvas.width * xR, canvas.height * yR)
                db()
            }
            "ab" -> {
                canvas.translate(canvas.width * xR, canvas.height * yR)
                dab()
            }
        }
        canvas.restore()
    }
}
