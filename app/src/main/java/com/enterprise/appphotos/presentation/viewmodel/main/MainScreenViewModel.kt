package com.enterprise.appphotos.presentation.viewmodel.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enterprise.appphotos.data.repository.PhotoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainScreenViewModel @Inject constructor(private val photoRepository: PhotoRepository)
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