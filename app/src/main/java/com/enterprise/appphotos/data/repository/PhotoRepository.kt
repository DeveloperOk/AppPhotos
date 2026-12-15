package com.enterprise.appphotos.data.repository

import com.enterprise.appphotos.data.localdatasource.database.PhotoDatabase
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel
import com.enterprise.appphotos.data.remotedatasource.retrofit.interfaces.TypicodeApi
import com.enterprise.appphotos.domain.model.AppPhoto
import retrofit2.Response
import javax.inject.Inject


class PhotoRepository @Inject constructor(private val remoteDataSourceTypicodeApi: TypicodeApi,
                                          private val localDataSourcePhotoDatabase: PhotoDatabase) {

    suspend fun getPhotos(start: Int, limit: Int): Response<List<AppPhoto>>{

        return remoteDataSourceTypicodeApi.getPhotos(start = start, limit = limit)

    }


    fun addAppPhotoItem(appPhotoItem: AppPhotoItem) {
        localDataSourcePhotoDatabase.getPhotoDao().addAppPhotoItem(appPhotoItem)
    }

    fun insertFavoritePhotoLabel(favoritePhotoLabel: FavoritePhotoLabel) {
        localDataSourcePhotoDatabase.getFavoritePhotoLabelDao().insertFavoritePhotoLabel(favoritePhotoLabel)
    }

    fun getAllAppPhotoItems(): List<AppPhotoItem> {
        return localDataSourcePhotoDatabase.getPhotoDao().getAllAppPhotoItems()
    }

    fun getFavoritePhotoLabel(id: Int): FavoritePhotoLabel? {
        return localDataSourcePhotoDatabase.getFavoritePhotoLabelDao()
            .getFavoritePhotoLabel(id)
    }

    fun addFavoritePhotoLabel(favoritePhotoLabel: FavoritePhotoLabel){

        localDataSourcePhotoDatabase.getFavoritePhotoLabelDao().addFavoritePhotoLabel(favoritePhotoLabel)

    }

    fun deleteFavoritePhotoLabel(favoritePhotoLabel: FavoritePhotoLabel) {

        localDataSourcePhotoDatabase.getFavoritePhotoLabelDao().deleteFavoritePhotoLabel(favoritePhotoLabel)

    }

    fun getAppPhotoItem(id: Int): AppPhotoItem? {

        return localDataSourcePhotoDatabase.getPhotoDao().getAppPhotoItem(id = id)

    }

}