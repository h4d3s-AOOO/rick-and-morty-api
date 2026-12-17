package org.mathieu.cleanrmapi.device

import android.content.Context

class VibrationManager(private val context: Context) {
    fun vibrateOnClick() = context.vibrate(50)
}
