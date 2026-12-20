package com.davidbronn.movietmdb.domain

interface Constants {

    object Urls {
        const val POSTER_200 = "https://image.tmdb.org/t/p/w200"
        const val POSTER_500 = "https://image.tmdb.org/t/p/w500"

        fun buildImageUrl(baseUrl: String, path: String?): String? {
            if (path.isNullOrBlank()) return null
            val normalizedPath = if (path.startsWith("/")) path else "/$path"
            return baseUrl + normalizedPath
        }
    }
}