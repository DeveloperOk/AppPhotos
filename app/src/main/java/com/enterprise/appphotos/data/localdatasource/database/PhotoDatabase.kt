package com.enterprise.appphotos.data.localdatasource.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.enterprise.appphotos.data.localdatasource.database.dao.FavoritePhotoLabelDao
import com.enterprise.appphotos.data.localdatasource.database.dao.PhotoDao
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel


@Database(entities = [AppPhotoItem::class, FavoritePhotoLabel::class], version = 1, exportSchema = false)
abstract class PhotoDatabase: RoomDatabase() {

    abstract fun getPhotoDao(): PhotoDao
    abstract fun getFavoritePhotoLabelDao(): FavoritePhotoLabelDao

    companion object {

        private val databaseName = "photo_database"

        @Volatile
        private var INSTANCE: PhotoDatabase? = null

        fun getDatabase(context: Context): PhotoDatabase{
            val tempInstance = INSTANCE

            if(tempInstance != null){
                return tempInstance
            }

            synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PhotoDatabase::class.java,
                    databaseName)
                    .build()

                INSTANCE = instance

                return instance
            }

        }

    }


}