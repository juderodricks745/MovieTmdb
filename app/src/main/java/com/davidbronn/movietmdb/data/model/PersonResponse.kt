package com.davidbronn.movietmdb.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PersonResponse(

    @SerialName("birthday")
    val birthday: String? = null,

    @SerialName("also_known_as")
    val alsoKnownAs: List<String> = emptyList(),

    @SerialName("biography")
    val biography: String = "",

    @SerialName("deathday")
    val deathday: String? = null,

    @SerialName("place_of_birth")
    val placeOfBirth: String = "",

    @SerialName("id")
    val id: Int = -1,
)