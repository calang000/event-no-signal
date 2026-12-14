package com.example.event.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("event-no-signal", "engine ready=$ok ($message)") }
    }
}
