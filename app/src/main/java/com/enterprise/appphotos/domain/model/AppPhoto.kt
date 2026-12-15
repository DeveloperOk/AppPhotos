package com.enterprise.appphotos.domain.model

data class AppPhoto(
    val id: Int,
    val albumId: Int,
    val title: String,
    val url: String,
    val thumbnailUrl: String
)