package com.splash.livecodingtemplate.data.api

import com.splash.livecodingtemplate.data.model.DataDTO
import com.splash.livecodingtemplate.data.model.PropDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PropApi {

    @GET("props")
    suspend fun listProps(
        @Query("league") league: String? = "nfl",
    ): Response<DataDTO<List<PropDTO>>>
}
