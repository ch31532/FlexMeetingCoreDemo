package io.agora.flexmeetingcoredemo.http

import cn.shengwang.okhttp3.Interceptor
import cn.shengwang.okhttp3.OkHttpClient
import cn.shengwang.okhttp3.internal.platform.Platform
import cn.shengwang.retrofit2.Call
import io.agora.core.common.http.FcrRequestManager
import io.agora.core.common.http.app.HttpCallback
import io.agora.core.common.http.bean.HttpBaseRes
import io.agora.core.common.http.core.HttpIgnoreCer
import io.agora.core.common.http.interceptor.HttpLoggingInterceptor
import io.agora.core.common.http.interceptor.RetryInterceptor
import io.agora.core.common.log.LogX
import io.agora.core.common.utils.CommonConstants
import io.agora.flexmeetingcoredemo.utils.AppHostUtil
import java.util.concurrent.TimeUnit

object FcrAppRequestManager {
    private val headers: MutableMap<String, String> = HashMap()
    private val ok: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
//            .addInterceptor(FcrHeaderInterceptor())
            .addInterceptor(Interceptor { chain: Interceptor.Chain ->
                val request = chain.request()
                val requestBuilder = request.newBuilder()
                    .method(request.method, request.body)
                for ((key, value) in headers) {
                    requestBuilder.addHeader(key, value)
                }
                chain.proceed(requestBuilder.build())
            })
            .addInterceptor(HttpLoggingInterceptor(object : HttpLoggingInterceptor.Logger {
                override fun log(message: String) {
                    if (CommonConstants.isWriteHTTPToFile) {
                        LogX.i("HTTP", message)
                    } else {
                        Platform.get().log(message, Platform.INFO, null)
                    }
                }
            }).setLevel(HttpLoggingInterceptor.Level.BODY))
            .addInterceptor(RetryInterceptor(2))
            .sslSocketFactory(HttpIgnoreCer.createSslSocketFactory(), HttpIgnoreCer.createTrustManager())
            .hostnameVerifier { hostname, session -> true }
            .build()
    }

    fun addHeader(key: String, value: String) {
        headers[key] = value
    }

    @JvmStatic
    fun <T> getService(tClass: Class<T>): T {
        return getService(AppHostUtil.getAppHostUrl(), tClass)
    }

    @JvmStatic
    fun <T> getService(baseUrl: String, tClass: Class<T>): T {
        return FcrRequestManager.build(baseUrl, ok).create(tClass)
    }

    fun <T : HttpBaseRes<*>> exc(call: Call<T>, callback: HttpCallback<T>?) {
        FcrRequestManager.exc(call, callback)
    }
}