package com.github.aakumykov.lib_b

import android.util.Log

class LibB {
    fun work(){
        Log.d(TAG, "v0.0.2")
    }
    companion object {
        val TAG: String = LibB::class.java.simpleName
    }
}