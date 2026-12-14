package com.example.sacco.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("savings-member-check", "engine ready=$ok ($message)") }
    }
}
