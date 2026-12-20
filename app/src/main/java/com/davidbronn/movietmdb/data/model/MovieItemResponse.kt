package com.davidbronn.movietmdb.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieItemResponse(

    @SerialName("page")
    val page: Int = 0,

    @SerialName("total_pages")
    val totalPages: Int = 0,

    @SerialName("results")
    val results: List<ResultsItemResponse> = emptyList(),

    @SerialName("total_results")
    val totalResults: Int = 0
)

@Serializable
data class ResultsItemResponse(

    @SerialName("title")
    val title: String = "",

    @SerialName("poster_path")
    val posterPath: String? = null,

    @SerialName("id")
    val id: Int = -1,
)