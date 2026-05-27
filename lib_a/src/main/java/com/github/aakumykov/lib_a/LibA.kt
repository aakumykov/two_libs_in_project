package com.github.aakumykov.lib_a

import android.util.Log

class LibA {
    fun work() {
        Log.d(TAG, "v0.0.2")
    }
    companion object {
        val TAG: String = LibA::class.java.simpleName
    }
}