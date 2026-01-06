package com.splash.livecodingtemplate.data.repository

import com.splash.livecodingtemplate.data.model.DataDTO
import com.splash.livecodingtemplate.data.model.PropDTO
import retrofit2.Response

interface PropRepository {
    suspend fun listProps(): Response<DataDTO<List<PropDTO>>>
}
