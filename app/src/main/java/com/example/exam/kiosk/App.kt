package com.example.exam.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("exam-checkin-tablet", "engine ready=$ok ($message)") }
    }
}
