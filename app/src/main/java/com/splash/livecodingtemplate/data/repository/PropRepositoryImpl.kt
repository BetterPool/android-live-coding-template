package com.splash.livecodingtemplate.data.repository

import com.splash.livecodingtemplate.data.api.PropApi
import com.splash.livecodingtemplate.data.model.DataDTO
import com.splash.livecodingtemplate.data.model.PropDTO
import com.splash.livecodingtemplate.data.repository.PropRepository
import retrofit2.Response
import javax.inject.Inject

class PropRepositoryImpl @Inject constructor(
    private val propApi: PropApi,
) : PropRepository {

    override suspend fun listProps(): Response<DataDTO<List<PropDTO>>> = propApi.listProps()
}
