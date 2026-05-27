package com.github.aakumykov.lib_a

import android.util.Log
import com.github.aakumykov.lib_b.LibB

class LibA {
    fun work() {
        Log.d(TAG, "v0.0.3")
        LibB().work()
    }
    companion object {
        val TAG: String = LibA::class.java.simpleName
    }
}