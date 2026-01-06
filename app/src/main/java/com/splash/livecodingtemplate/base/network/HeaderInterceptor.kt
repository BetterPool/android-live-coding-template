package com.splash.livecodingtemplate.base.network

import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

private const val ACCEPT_CHARSET_HEADER = "Accept-Charset"
private const val CONTENT_TYPE_HEADER = "Content-Type"
private const val USER_AGENT = "User-Agent"

@Singleton
class HeaderInterceptor @Inject constructor() : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response = chain.proceed(buildNewRequest(chain))

    private fun buildNewRequest(chain: Interceptor.Chain): Request = runBlocking {
        val originalRequest = chain.request()

        originalRequest
            .newBuilder()
            .apply {
                addHeader(ACCEPT_CHARSET_HEADER, "utf-8")
                addHeader(CONTENT_TYPE_HEADER, "application/json")
                addHeader(USER_AGENT, "Android")
            }
            .build()
    }
}
