package com.splash.livecodingtemplate.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class DataDTO<out T : Any>(
    val data: T,
)
