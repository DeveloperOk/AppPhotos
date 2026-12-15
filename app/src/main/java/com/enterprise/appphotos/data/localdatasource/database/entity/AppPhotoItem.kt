package com.enterprise.appphotos.data.localdatasource.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "photo_table")
data class AppPhotoItem (

    @PrimaryKey
    var id: Int = 0,

    var albumId: Int = 0,
    var title: String = "",
    var url: String = "",
    var thumbnailUrl: String = "",

    var imageLocalPath     : String?             = null

)