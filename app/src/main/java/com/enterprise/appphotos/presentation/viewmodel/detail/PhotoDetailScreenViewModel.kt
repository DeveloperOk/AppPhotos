package com.enterprise.appphotos.presentation.viewmodel.detail

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel
import com.enterprise.appphotos.data.repository.FileRepository
import com.enterprise.appphotos.data.repository.PhotoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject



@HiltViewModel
class PhotoDetailScreenViewModel @Inject constructor(private val photoRepository: PhotoRepository,
    private val fileRepository: FileRepository)
    : ViewModel(){

    val appPhotoItem = MutableStateFlow<AppPhotoItem?>(null)

    init {
        println("PhotoDetailScreenViewModel initialized")
    }

    override fun onCleared() {
        super.onCleared()
        println("PhotoDetailScreenViewModel cleared")
    }

    fun getFavoritePhotoLabel(id: Int): FavoritePhotoLabel? {
        return photoRepository.getFavoritePhotoLabel(id)
    }

    fun addFavoritePhotoLabel(favoritePhotoLabel: FavoritePhotoLabel){

        photoRepository.addFavoritePhotoLabel(favoritePhotoLabel)

    }

    fun deleteFavoritePhotoLabel(favoritePhotoLabel: FavoritePhotoLabel) {

        photoRepository.deleteFavoritePhotoLabel(favoritePhotoLabel)

    }

    fun getAppPhotoItem(id: Int){

        viewModelScope.launch(Dispatchers.IO){

            val tempAppPhotoItem = photoRepository.getAppPhotoItem(id)

            appPhotoItem.update { currentAppPhotoItem -> tempAppPhotoItem }

        }


    }

    suspend fun loadBitmapFromFile(path: String): Bitmap? {

        return fileRepository.loadBitmapFromFile(path = path)

    }



}