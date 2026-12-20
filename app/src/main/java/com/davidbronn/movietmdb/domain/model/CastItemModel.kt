package com.davidbronn.movietmdb.domain.model

data class CastItemModel(
    val url: String = "",
    val title: String = "",
    val movieId: String = "",
    val isMovie: Boolean = false,
)