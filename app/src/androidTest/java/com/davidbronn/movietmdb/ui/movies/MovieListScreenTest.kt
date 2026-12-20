package com.davidbronn.movietmdb.ui.movies

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.davidbronn.movietmdb.domain.model.ItemModel
import kotlinx.coroutines.flow.flowOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MovieListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testMovieListScreenContainerExists() {
        composeTestRule.setContent {
            val pagingItems = flowOf(PagingData.empty<ItemModel>()).collectAsLazyPagingItems()
            MovieListContent(
                movies = pagingItems,
                onMovieClick = {}
            )
        }

        composeTestRule.onNodeWithTag("movieListScreen").assertIsDisplayed()
    }

    @Test
    fun testMovieGridRendersItems() {
        composeTestRule.setContent {
            val movies = listOf(
                ItemModel(id = 1, title = "The Matrix", posterPath = ""),
                ItemModel(id = 2, title = "Inception", posterPath = "")
            )
            val pagingItems = flowOf(PagingData.from(movies)).collectAsLazyPagingItems()
            MovieListContent(
                movies = pagingItems,
                onMovieClick = {}
            )
        }

        composeTestRule.onNodeWithTag("movieItem_1").assertIsDisplayed()
        composeTestRule.onNodeWithTag("movieItem_2").assertIsDisplayed()
        composeTestRule.onNodeWithText("The Matrix").assertIsDisplayed()
        composeTestRule.onNodeWithText("Inception").assertIsDisplayed()
    }

    @Test
    fun testMovieItemClickCallback() {
        var clickedMovie: ItemModel? = null
        composeTestRule.setContent {
            val movies = listOf(
                ItemModel(id = 42, title = "Interstellar", posterPath = "")
            )
            val pagingItems = flowOf(PagingData.from(movies)).collectAsLazyPagingItems()
            MovieListContent(
                movies = pagingItems,
                onMovieClick = { movie -> clickedMovie = movie }
            )
        }

        composeTestRule.onNodeWithTag("movieItem_42").performClick()
        assert(clickedMovie?.id == 42)
        assert(clickedMovie?.title == "Interstellar")
    }

    @Test
    fun testLoadingItemRendersIndicator() {
        composeTestRule.setContent {
            LoadingItem()
        }

        composeTestRule.onNodeWithTag("loadingItem").assertIsDisplayed()
    }

    @Test
    fun testErrorItemRendersMessageAndRetry() {
        var retryClicked = false
        composeTestRule.setContent {
            ErrorItem(
                message = "Network Error",
                onRetryClick = { retryClicked = true }
            )
        }

        composeTestRule.onNodeWithText("Network Error").assertIsDisplayed()
        composeTestRule.onNodeWithText("Retry").performClick()
        assert(retryClicked)
    }

    @Test
    fun testMovieGridSemanticTagPresent() {
        composeTestRule.setContent {
            val movies = listOf(
                ItemModel(id = 100, title = "Avatar", posterPath = "")
            )
            val pagingItems = flowOf(PagingData.from(movies)).collectAsLazyPagingItems()
            MovieListContent(
                movies = pagingItems,
                onMovieClick = {}
            )
        }

        composeTestRule.onNodeWithTag("movieGrid").assertIsDisplayed()
    }

    @Test
    fun testMovieItemDisplaysTitle() {
        composeTestRule.setContent {
            val movie = ItemModel(id = 77, title = "Gladiator", posterPath = "")
            MovieItem(
                movie = movie,
                onClick = {}
            )
        }

        composeTestRule.onNodeWithTag("movieItem_77").assertIsDisplayed()
        composeTestRule.onNodeWithText("Gladiator").assertIsDisplayed()
    }
}
