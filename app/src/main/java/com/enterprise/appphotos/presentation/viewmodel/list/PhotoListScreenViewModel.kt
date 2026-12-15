package com.enterprise.appphotos.presentation.viewmodel.list

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel
import com.enterprise.appphotos.data.repository.FileRepository
import com.enterprise.appphotos.data.repository.PhotoRepository
import com.enterprise.appphotos.data.utils.file.ImageFileUtil
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class PhotoListScreenViewModel @Inject constructor(private val photoRepository: PhotoRepository,
                                                    private val fileRepository: FileRepository)
    : ViewModel(){


    var mutableStateAllAppPhotoItems= MutableStateFlow(arrayListOf< AppPhotoItem>())


    fun getAllAppPhotoItems() {

        viewModelScope.launch(Dispatchers.IO) {

            val listOfAppBooks = photoRepository.getAllAppPhotoItems()

            mutableStateAllAppPhotoItems.update { currentValue -> listOfAppBooks as ArrayList }

        }

    }

    fun getFavoritePhotoLabel(id: Int): FavoritePhotoLabel? {
        return photoRepository.getFavoritePhotoLabel(id)
    }

    suspend fun loadBitmapFromFile(path: String): Bitmap? {

        return fileRepository.loadBitmapFromFile(path = path)

    }

}