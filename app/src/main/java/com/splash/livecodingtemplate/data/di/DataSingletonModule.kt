package com.splash.livecodingtemplate.data.di

import com.splash.livecodingtemplate.data.api.PropApi
import com.splash.livecodingtemplate.data.repository.PropRepository
import com.splash.livecodingtemplate.data.repository.PropRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.create

@Module
@InstallIn(SingletonComponent::class)
object DataSingletonModule {

    @Provides
    fun providePropApi(retrofit: Retrofit): PropApi = retrofit.create()
}

@Module
@InstallIn(SingletonComponent::class)
interface DataBindSingletonModule {

    @Binds
    fun bindPropRepository(repository: PropRepositoryImpl): PropRepository
}
