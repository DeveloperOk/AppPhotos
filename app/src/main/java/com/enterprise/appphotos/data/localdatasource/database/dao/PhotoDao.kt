package com.enterprise.appphotos.data.localdatasource.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.enterprise.appphotos.data.localdatasource.database.entity.AppPhotoItem


@Dao
interface PhotoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun addAppPhotoItem(appPhotoItem: AppPhotoItem)

    @Query("SELECT * FROM photo_table ORDER BY id ASC" )
    fun getAllAppPhotoItems(): List<AppPhotoItem>

    @Query("SELECT * FROM photo_table WHERE id =:id" )
    fun getAppPhotoItem(id: Int): AppPhotoItem?

}