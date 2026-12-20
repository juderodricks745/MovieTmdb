package com.davidbronn.movietmdb.ui.navigation

import android.net.Uri

object MovieRoutes {
    const val MOVIE_LIST = "movie_list"
    const val MOVIE_DETAILS = "movie_details"
    const val PEOPLE = "people"
    const val SEARCH = "search"
    const val MOVIE_ID_ARG = "movieID"
    const val MOVIE_TITLE_ARG = "title"
    const val PEOPLE_ID_ARG = "peopleID"
    const val PEOPLE_NAME_ARG = "name"
    const val PEOPLE_URL_ARG = "peopleUrl"

    const val MOVIE_DETAILS_ROUTE = "$MOVIE_DETAILS/{$MOVIE_ID_ARG}/{$MOVIE_TITLE_ARG}"
    const val PEOPLE_ROUTE = "$PEOPLE/{$PEOPLE_ID_ARG}/{$PEOPLE_NAME_ARG}/{$PEOPLE_URL_ARG}"
    const val SEARCH_ROUTE = SEARCH

    fun movieDetails(movieId: Int, title: String): String {
        return "$MOVIE_DETAILS/$movieId/${Uri.encode(title)}"
    }

    fun people(peopleId: Int, name: String, url: String): String {
        return "$PEOPLE/$peopleId/${Uri.encode(name)}/${Uri.encode(url)}"
    }

    fun search(): String = SEARCH
}
