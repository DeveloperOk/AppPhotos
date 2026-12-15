package com.enterprise.appphotos.data.repository

import com.enterprise.appphotos.data.remotedatasource.retrofit.interfaces.TypicodeApi
import com.enterprise.appphotos.domain.model.AppPhoto
import retrofit2.Response
import javax.inject.Inject


class PhotoRepository @Inject constructor(private val remoteDataSourceTypicodeApi: TypicodeApi) {

    suspend fun getPhotos(start: Int, limit: Int): Response<List<AppPhoto>>{

        return remoteDataSourceTypicodeApi.getPhotos(start = start, limit = limit)

    }

}