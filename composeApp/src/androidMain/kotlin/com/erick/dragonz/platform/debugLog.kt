package com.erick.dragonz.platform

import android.util.Log

actual fun debugLog(message: String) {
    Log.d("MyLogs", message)
}
