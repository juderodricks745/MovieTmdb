package com.davidbronn.movietmdb.ui.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.davidbronn.movietmdb.ui.details.MovieDetailsScreen
import com.davidbronn.movietmdb.ui.movies.MovieListScreen
import com.davidbronn.movietmdb.ui.people.PeopleScreen
import com.davidbronn.movietmdb.ui.search.SearchScreen

@Composable
fun MovieNavGraph(
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = MovieRoutes.MOVIE_LIST,
        modifier = Modifier.padding(paddingValues),
        enterTransition = { slideInHorizontally(initialOffsetX = { it }) + fadeIn() },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -it }) + fadeOut() },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -it }) + fadeIn() },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) + fadeOut() }
    ) {
        composable(route = MovieRoutes.MOVIE_LIST) {
            MovieListScreen(
                onMovieClick = { movie ->
                    navController.navigate(route = MovieRoutes.movieDetails(movieId = movie.id, movie.title))
                }
            )
        }
        composable(route = MovieRoutes.SEARCH) {
            SearchScreen(
                onMovieClick = { movie ->
                    navController.navigate(
                        route = MovieRoutes.movieDetails(movieId = movie.id, movie.title)
                    )
                }
            )
        }
        composable(
            route = MovieRoutes.MOVIE_DETAILS_ROUTE,
            arguments = listOf(
                navArgument(name = MovieRoutes.MOVIE_ID_ARG) {
                    type = NavType.IntType
                },
                navArgument(name = MovieRoutes.MOVIE_TITLE_ARG) {
                    type = NavType.StringType
                }
            )
        ) {
            MovieDetailsScreen(
                onCastClick = { person ->
                    navController.navigate(
                        route = MovieRoutes.people(
                            peopleId = person.movieId.toInt(),
                            name = person.title,
                            url = person.url
                        )
                    )
                }
            )
        }
        composable(
            route = MovieRoutes.PEOPLE_ROUTE,
            arguments = listOf(
                navArgument(name = MovieRoutes.PEOPLE_ID_ARG) {
                    type = NavType.IntType
                },
                navArgument(name = MovieRoutes.PEOPLE_NAME_ARG) {
                    type = NavType.StringType
                },
                navArgument(name = MovieRoutes.PEOPLE_URL_ARG) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            PeopleScreen(
                peopleUrl = backStackEntry.arguments
                    ?.getString(MovieRoutes.PEOPLE_URL_ARG)
                    .orEmpty()
            )
        }
    }
}
