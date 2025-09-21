package com.sunnyweather.android

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context

class SunnyWeatherApplication : Application()  {

//    提供一种全局获取Context 的方式
    companion object {
        @SuppressLint("StaticFieldLeak")
        lateinit var context: Context
        const val TOKEN = "vud3UFFGoP4qDMOL"  //彩云天气token
}
    override fun onCreate() {
        super.onCreate()
        context = applicationContext
    }

}