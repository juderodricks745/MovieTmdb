package com.davidbronn.movietmdb.data.mapper

import com.davidbronn.movietmdb.data.model.DetailsResponse
import com.davidbronn.movietmdb.domain.model.DetailsModel
import com.davidbronn.movietmdb.domain.mapper.Mapper
import javax.inject.Inject

class MovieDetailMapper @Inject constructor() : Mapper<DetailsResponse, DetailsModel> {

    override fun map(t: DetailsResponse): DetailsModel {
        return DetailsModel(
            t.title,
            t.tagline,
            t.overview,
            t.backdropPath,
            if (t.runtime > 0) "${t.runtime} mins" else "",
            t.releaseDate,
            t.genres.map { it.name }.joinToString(", "),
            t.tagline.isNotBlank()
        )
    }
}