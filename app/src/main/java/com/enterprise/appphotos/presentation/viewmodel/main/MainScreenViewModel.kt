package com.enterprise.appphotos.presentation.viewmodel.main

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel
import com.enterprise.appphotos.data.remotedatasource.retrofit.exception.NoInternetConnectionException
import com.enterprise.appphotos.data.repository.FileRepository
import com.enterprise.appphotos.data.repository.PhotoRepository
import com.enterprise.appphotos.domain.model.AppPhoto
import com.enterprise.appphotos.presentation.constant.ImageConstants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject


@HiltViewModel
class MainScreenViewModel @Inject constructor(private val photoRepository: PhotoRepository,
                                                private val fileRepository: FileRepository)
    : ViewModel() {

    val startIndexOfPhotos = 0
    val limitOfPhotos = 15

    private val TAG = "MainViewModel"
    private val onFailureText = "onFailure: "

    var mainScreenShowProgressIndicator = MutableStateFlow(false)
    var mainScreenProgressBarFactor = MutableStateFlow<Float>(0.0f)
    var mainScreenProgressBarPercent = MutableStateFlow<Int>(0)

    var isMainScreenButtonsEnabled = MutableStateFlow(true)

    val isNoInternetConnectionDialogVisible = MutableStateFlow(false)

    fun getPhotos(
        showToastWithMessageTextId: (Int) -> Unit,
        retrofitErrorMessageId: Int,
        mainScreenNoPhotosMessageId: Int,
        mainActivityPhotosDownloadedMessageId: Int
    ) {

        viewModelScope.launch(Dispatchers.Main) {

            mainScreenProgressBarFactor.update{ currentValue -> 0.0f }
            mainScreenProgressBarPercent.update{ currentValue -> 0 }
            isMainScreenButtonsEnabled.update{ currentValue -> false }
            mainScreenShowProgressIndicator.update{ currentValue ->true }

            viewModelScope.launch(Dispatchers.IO) {

                try {

                    val photosDataResponse = photoRepository.getPhotos(start = startIndexOfPhotos, limit = limitOfPhotos)

                    if (photosDataResponse.isSuccessful) {

                        val appPhotos = photosDataResponse.body()

                        addPhotosToDatabase(appPhotos,  showToastWithMessageTextId, mainScreenNoPhotosMessageId, mainActivityPhotosDownloadedMessageId)

                    } else {

                        val failureMessageToLog = "Response Error!"
                        handleError(failureMessageToLog,false, showToastWithMessageTextId, retrofitErrorMessageId)

                    }

                } catch (exception: Exception) {

                    val failureMessageToLog = exception.message.toString()

                    if (exception is NoInternetConnectionException) {
                        handleError(failureMessageToLog,  true, showToastWithMessageTextId, retrofitErrorMessageId)
                    } else {
                        handleError(failureMessageToLog,  false, showToastWithMessageTextId, retrofitErrorMessageId)
                    }

                }

            }
        }
    }

    private fun handleError(
        failureMessageToLog: String,
        showNoInternetConnectionPopup: Boolean,
        showToastWithMessageTextId: (Int) -> Unit,
        retrofitErrorMessageId: Int,
    ) {

        Log.d(TAG, onFailureText + failureMessageToLog)

        viewModelScope.launch(Dispatchers.Main) {

            if(!showNoInternetConnectionPopup){
                showToastWithMessageTextId(retrofitErrorMessageId)
            }

            mainScreenShowProgressIndicator.update{ currentValue -> false }
            isMainScreenButtonsEnabled.update{ currentValue ->  true }
            isNoInternetConnectionDialogVisible.update{ currentValue -> showNoInternetConnectionPopup }


        }

    }

    private fun addPhotosToDatabase(
        appPhotos: List<AppPhoto>?,
        showToastWithMessageTextId: (Int) -> Unit,
        mainScreenNoPhotosMessageId: Int,
        mainActivityPhotosDownloadedMessageId: Int
    ) {
        if (appPhotos.isNullOrEmpty()) {

            handleEndOfProcess(mainScreenNoPhotosMessageId,  showToastWithMessageTextId)

        } else {

            val mutex = Mutex()

            val sizeOfbooks = appPhotos.size
            var index = 0

            viewModelScope.launch(Dispatchers.IO) {
                for (appPhoto in appPhotos) {

                    val appPhotoItem = AppPhotoItem()

                    appPhotoItem.id = appPhoto.id

                    appPhotoItem.albumId = appPhoto.albumId
                    appPhotoItem.title = appPhoto.title
                    appPhotoItem.url = appPhoto.url
                    appPhotoItem.thumbnailUrl = appPhoto.thumbnailUrl


                        val imageBitmap: Bitmap? = fileRepository.getBitmapFromUrl(url = appPhoto.url)

                        imageBitmap?.let{ nonNullImageBitmap ->

                            val imageFileName = ImageConstants.imageFileNamePrefix + appPhoto.id + ImageConstants.imageFileExtension

                            val imageFile = fileRepository.saveBitmapToInternalFolder(
                                bitmap = nonNullImageBitmap,
                                folderName = ImageConstants.folderNameOfImages,
                                fileName = imageFileName)

                            appPhotoItem.imageLocalPath = imageFile.absolutePath

                            photoRepository.addAppPhotoItem(appPhotoItem = appPhotoItem)

                        }

                        mutex.withLock {
                            index++
                            viewModelScope.launch(Dispatchers.Main) {
                                Log.d(
                                    TAG,
                                    "Factor: " + mainScreenProgressBarFactor.value.toString()
                                )
                                mainScreenProgressBarFactor.update{ currentValue ->
                                    index.toFloat() / sizeOfbooks.toFloat() }
                                mainScreenProgressBarPercent.update{ currentValue ->
                                    (mainScreenProgressBarFactor.value * 100).toInt() }

                            }

                            if (index == sizeOfbooks) {

                                handleEndOfProcess(
                                    mainActivityPhotosDownloadedMessageId,
                                    showToastWithMessageTextId
                                )

                            }

                        }

                }
            }


        }
    }

    private fun handleEndOfProcess(
        messageTextId: Int,
        showToastWithMessageTextId: (Int) -> Unit
    ) {
        viewModelScope.launch(Dispatchers.Main) {

            mainScreenProgressBarFactor.update{ currentValue -> 1.0f }
            mainScreenProgressBarPercent.update{ currentValue -> 100 }

            showToastWithMessageTextId(messageTextId)

            mainScreenShowProgressIndicator.update{ currentValue -> false }
            isMainScreenButtonsEnabled.update{ currentValue -> true }

        }
    }


}