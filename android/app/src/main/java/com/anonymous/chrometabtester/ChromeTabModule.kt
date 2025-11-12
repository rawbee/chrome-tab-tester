package com.anonymous.chrometabtester

import android.content.Intent
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod

class ChromeTabModule(private val reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {

    override fun getName(): String {
        return "ChromeTabModule"
    }

    @ReactMethod
    fun openScreen() {
        val activity = reactContext.currentActivity
        if (activity != null) {
            val intent = Intent(activity, ChromeTabActivity::class.java)
            activity.startActivity(intent)
        }
    }
}
