package com.enterprise.appphotos.data.remotedatasource.retrofit.interfaces

import com.enterprise.appphotos.domain.model.AppPhoto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface TypicodeApi {

    @GET("photos")
    suspend fun getPhotos(
        @Query("_start") start: Int,
        @Query("_limit") limit: Int
    ): Response<List<AppPhoto>>

}

