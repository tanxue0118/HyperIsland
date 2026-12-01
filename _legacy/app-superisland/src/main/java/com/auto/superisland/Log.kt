package com.auto.superisland

import android.content.Context
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 日志：logcat + 落盘（UI 的日志页要读这个文件）。
 *
 * 落盘路径：`/data/data/com.auto.superisland/files/superisland.log`
 * 行格式：`MM-dd HH:mm:ss.SSS L 内容` —— 日志页按固定列宽解析，改动前先看 LogScreen。
 *
 * 连续重复的相同日志会被折叠成一条「上条相同日志重复 N 次」，避免死循环刷爆文件。
 */
object Log {

    /** logcat tag，与 module.prop 里的模块标识一致，方便 `adb logcat -s SuperIsland`。 */
    const val TAG = "SuperIsland"

    private const val MAX_BYTES = 512L * 1024

    private val FMT = SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US)

    private var sFile: File? = null
    private var sLastLevel: String? = null
    private var sLastMessage: String? = null
    private var sRepeatCount = 0

    fun init(c: Context) {
        sFile = File(c.filesDir, "superisland.log")
    }

    /** 开机清空，让一次开机的记录成为独立排查起点。 */
    @Synchronized
    fun resetForBoot() {
        sLastLevel = null
        sLastMessage = null
        sRepeatCount = 0
        runCatching { sFile?.takeIf { it.exists() }?.delete() }
    }

    fun i(msg: String) {
        android.util.Log.i(TAG, msg)
        write("I", msg)
    }

    fun w(msg: String) {
        android.util.Log.w(TAG, msg)
        write("W", msg)
    }

    fun e(msg: String) {
        android.util.Log.e(TAG, msg)
        write("E", msg)
    }

    fun e(msg: String, t: Throwable) {
        android.util.Log.e(TAG, msg, t)
        write("E", "$msg: $t")
    }

    /** 日志文件句柄；未 init 时为 null。 */
    fun file(): File? = sFile

    @Synchronized
    private fun write(level: String, msg: String) {
        if (level == sLastLevel && msg == sLastMessage) {
            sRepeatCount++
            return
        }
        flushRepeated()
        sLastLevel = level
        sLastMessage = msg

        val f = sFile ?: return
        try {
            if (f.length() > MAX_BYTES) {
                val old = File(f.parentFile, "superisland.log.old")
                runCatching { old.delete() }
                runCatching { f.renameTo(old) }
            }
            val line = FMT.format(Date()) + " " + level + " " + msg + "\n"
            FileOutputStream(f, true).use { it.write(line.toByteArray(Charsets.UTF_8)) }
        } catch (t: Throwable) {
            android.util.Log.e(TAG, "log write failed", t)
        }
    }

    @Synchronized
    private fun flushRepeated() {
        if (sRepeatCount == 0) return
        // 先把次数拷出来再清零，否则打印出来永远是「重复 0 次」
        val count = sRepeatCount
        sRepeatCount = 0
        val f = sFile ?: return
        try {
            val line = FMT.format(Date()) + " I 上条相同日志重复 $count 次\n"
            FileOutputStream(f, true).use { it.write(line.toByteArray(Charsets.UTF_8)) }
        } catch (t: Throwable) {
            android.util.Log.e(TAG, "log write failed", t)
        }
    }
}
