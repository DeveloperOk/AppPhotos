package com.enterprise.appphotos.presentation.viewmodel.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel
import com.enterprise.appphotos.data.repository.FileRepository
import com.enterprise.appphotos.data.repository.PhotoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainScreenViewModel @Inject constructor(private val photoRepository: PhotoRepository,
                                                private val fileRepository: FileRepository)
    : ViewModel() {

    val startIndexOfPhotos = 0
    val limitOfPhotos = 15

    val isNoInternetConnectionDialogVisible = MutableStateFlow(false)



    fun getPhotos() {

        viewModelScope.launch(Dispatchers.IO) {

            try {

                val photosDataResponse = photoRepository.getPhotos(
                    start = startIndexOfPhotos,
                    limit = limitOfPhotos
                )

                if (photosDataResponse.isSuccessful) {


                    val appPhotos = photosDataResponse.body()

                    if (appPhotos != null) {
                        for(appPhoto in appPhotos){

                            val bitmap = fileRepository.getBitmapFromUrl(appPhoto.url)

                            val imageFile = bitmap?.let {
                                fileRepository.saveBitmapToInternalFolder(it, "images", "image_"+appPhoto.id+".png")
                            }

                            val appPhotoItem = AppPhotoItem(id = appPhoto.id,
                                albumId = appPhoto.albumId, title = appPhoto.title,
                                url = appPhoto.url, thumbnailUrl = appPhoto.thumbnailUrl,
                                imageLocalPath = imageFile?.absolutePath
                                )


                            photoRepository.addAppPhotoItem(appPhotoItem = appPhotoItem)

                            val favoritePhotoLabel = FavoritePhotoLabel(id = appPhoto.id, favorite = true )

                            photoRepository.addFavoritePhotoLabel(favoritePhotoLabel = favoritePhotoLabel)



                        }
                    }

                    Log.d(
                        "TAG-MainScreenViewModel",
                        "Number of Photos: " + appPhotos?.size
                    )

                } else {

                    Log.d("TAG-MainScreenViewModel", "Error!")

                }

            } catch (exception: Exception) {

                Log.d("TAG-MainScreenViewModel",  exception.message.toString())

            }


        }
    }

}