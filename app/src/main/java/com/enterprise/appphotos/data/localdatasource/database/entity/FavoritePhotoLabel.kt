package com.enterprise.appphotos.data.localdatasource.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName = "favorite_photo_label_table")
data class FavoritePhotoLabel (

    @PrimaryKey
    var id      : Int             = 0,

    var favorite        : Boolean           = false

)