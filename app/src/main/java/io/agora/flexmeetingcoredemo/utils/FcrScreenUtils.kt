package io.agora.flexmeetingcoredemo.utils

import android.content.Context
import android.graphics.Point
import android.os.Build
import android.view.WindowManager

/**
 * author : chenxiaobin@agora.io
 * date : 2025/8/8
 * description :
 */
object FcrScreenUtils {

    /**
     * 屏幕真实尺寸
     * @return Point
     */
    fun getScreenSize(context: Context): Point {
        val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val screenSize = Point()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            // 使用getRealSize获取物理分辨率，支持API 17及以上
            windowManager.getDefaultDisplay().getRealSize(screenSize)
        } else {
            // 旧版本使用getSize，可能不包含系统装饰
            windowManager.getDefaultDisplay().getSize(screenSize)
        }
        return screenSize
    }
}