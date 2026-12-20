package com.davidbronn.movietmdb.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DetailsResponse(

    @SerialName("title")
    val title: String = "",

    @SerialName("backdrop_path")
    val backdropPath: String = "",

    @SerialName("genres")
    val genres: List<GenresItem> = emptyList(),

    @SerialName("id")
    val id: Int = -1,

    @SerialName("overview")
    val overview: String = "",

    @SerialName("runtime")
    val runtime: Int = 0,

    @SerialName("release_date")
    val releaseDate: String = "",

    @SerialName("tagline")
    val tagline: String = "",
)

@Serializable
data class GenresItem(

    @SerialName("name")
    val name: String = ""
)