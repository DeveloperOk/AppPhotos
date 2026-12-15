package com.enterprise.appphotos.data.repository

import android.content.Context
import android.graphics.Bitmap
import com.enterprise.appphotos.data.utils.file.ImageFileUtil
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject



class FileRepository @Inject constructor(@ApplicationContext private val context: Context) {


    suspend fun loadBitmapFromFile(path: String): Bitmap? {

        return ImageFileUtil.loadBitmapFromFile(path = path)

    }


    suspend fun saveBitmapToInternalFolder(
        bitmap: Bitmap,
        folderName: String,
        fileName: String
    ): File {

        return ImageFileUtil.saveBitmapToInternalFolder(context =  context.applicationContext,
            bitmap = bitmap, folderName = folderName, fileName = fileName)

    }


    suspend fun getBitmapFromUrl( url: String): Bitmap? {

        return ImageFileUtil.getBitmapFromUrl(context = context.applicationContext, url = url)

    }


}