package com.auto.superisland

import android.app.Application

/**
 * Application 入口。只做两件事：铺日志落盘目录、记一条启动日志。
 *
 * 真正的业务全在 SystemUI 进程里跑（见 xposed/SuperIslandModule），
 * App 本体只是个「配置 + 状态显示」的壳。
 */
class App : Application() {

    override fun onCreate() {
        super.onCreate()
        sCtx = this
        Log.init(this)
        Log.i("APP onCreate pkg=$packageName")
    }

    companion object {
        private var sCtx: Application? = null

        fun get(): Application = sCtx ?: error("App not created yet")
    }
}
