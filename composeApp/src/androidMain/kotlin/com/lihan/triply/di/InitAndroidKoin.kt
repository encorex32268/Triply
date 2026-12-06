package com.lihan.triply.di

import android.content.Context
import org.koin.android.ext.koin.androidContext

fun initAndroidKoin(context: Context) {
    initKoin {
        androidContext(context)
    }
}
