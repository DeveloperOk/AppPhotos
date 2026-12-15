package com.enterprise.appphotos.data.localdatasource.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.enterprise.appphotos.data.localdatasource.database.entity.FavoritePhotoLabel


@Dao
interface FavoritePhotoLabelDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun addFavoritePhotoLabel(favoritePhotoLabel: FavoritePhotoLabel)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertFavoritePhotoLabel(favoritePhotoLabel: FavoritePhotoLabel)

    @Query("SELECT * FROM favorite_photo_label_table WHERE id =:id" )
    fun getFavoritePhotoLabel(id: Int): FavoritePhotoLabel?

    @Delete
    fun deleteFavoritePhotoLabel(favoritePhotoLabel: FavoritePhotoLabel)

}