package org.mathieu.cleanrmapi.device

import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator

fun Context.vibrate(durationMs: Long) =
    getSystemService(Vibrator::class.java)
        .vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))