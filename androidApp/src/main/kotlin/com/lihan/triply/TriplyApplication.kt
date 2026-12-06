package com.lihan.triply

import android.app.Application
import com.lihan.triply.di.initAndroidKoin

class TriplyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initAndroidKoin(this)
    }
}
