package com.example.teller.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("teller-window-scan", "engine ready=$ok ($message)") }
    }
}
