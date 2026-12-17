package org.mathieu.cleanrmapi.device

import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator


/**
 * This makes the device vibrate. It is used as a haptic feedback when the user taps an element.
 * @param durationMs Length of the vibration in milliseconds
 * @see VibrationManager
 */
fun Context.vibrate(durationMs: Long) =
    getSystemService(Vibrator::class.java)
        .vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))