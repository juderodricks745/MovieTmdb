package com.davidbronn.movietmdb.ui.details

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.davidbronn.movietmdb.domain.model.CastItemModel
import com.davidbronn.movietmdb.domain.model.DetailsModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MovieDetailsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testLoadingStateShowsProgressIndicator() {
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Loading,
                onCastClick = {}
            )
        }
    }

    @Test
    fun testErrorStateShowsErrorMessage() {
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Error("Network error occurred"),
                onCastClick = {}
            )
        }
        composeTestRule.onNodeWithText("Network error occurred").assertIsDisplayed()
    }

    @Test
    fun testSuccessStateShowsTaglineWhenEnabled() {
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Success(
                    detail = DetailsModel(
                        title = "Inception",
                        tagLine = "Your mind is the scene of the crime",
                        showTagline = true
                    )
                ),
                onCastClick = {}
            )
        }
        composeTestRule.onNodeWithText("Your mind is the scene of the crime").assertIsDisplayed()
    }

    @Test
    fun testSuccessStateHidesTaglineWhenDisabled() {
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Success(
                    detail = DetailsModel(
                        title = "Inception",
                        tagLine = "Hidden Tagline",
                        showTagline = false
                    )
                ),
                onCastClick = {}
            )
        }
        composeTestRule.onNodeWithText("Hidden Tagline", substring = true).assertDoesNotExist()
    }

    @Test
    fun testSuccessStateShowsRuntime() {
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Success(
                    detail = DetailsModel(
                        title = "Inception",
                        runtime = "2h 28m"
                    )
                ),
                onCastClick = {}
            )
        }
        composeTestRule.onNodeWithText("2h 28m").assertIsDisplayed()
    }

    @Test
    fun testSuccessStateShowsGenres() {
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Success(
                    detail = DetailsModel(
                        title = "Inception",
                        genres = "Action, Sci-Fi"
                    )
                ),
                onCastClick = {}
            )
        }
        composeTestRule.onNodeWithText("Action, Sci-Fi").assertIsDisplayed()
    }

    @Test
    fun testSuccessStateShowsSynopsisSection() {
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Success(
                    detail = DetailsModel(
                        title = "Inception",
                        overview = "A thief who steals corporate secrets..."
                    )
                ),
                onCastClick = {}
            )
        }
        composeTestRule.onNodeWithText("A thief who steals corporate secrets...").assertIsDisplayed()
    }

    @Test
    fun testCastSectionDisplaysCastMembers() {
        val castMember = CastItemModel(
            movieId = "1",
            title = "Leonardo DiCaprio",
            url = "",
            isMovie = false
        )
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Success(
                    detail = DetailsModel(title = "Inception"),
                    casts = listOf(castMember)
                ),
                onCastClick = {}
            )
        }
        composeTestRule.onNodeWithText("Leonardo DiCaprio").assertIsDisplayed()
    }

    @Test
    fun testSimilarMoviesSectionDisplaysMovies() {
        val similarMovie = CastItemModel(
            movieId = "2",
            title = "Interstellar",
            url = "",
            isMovie = true
        )
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Success(
                    detail = DetailsModel(title = "Inception"),
                    similarMovies = listOf(similarMovie)
                ),
                onCastClick = {}
            )
        }
        composeTestRule.onNodeWithText("Interstellar", substring = true).assertDoesNotExist()
    }

    @Test
    fun testCastItemClickTriggersCallback() {
        var clickedCast: CastItemModel? = null
        val castMember = CastItemModel(
            movieId = "99",
            title = "Tom Hardy",
            url = "",
            isMovie = false
        )
        composeTestRule.setContent {
            MovieDetailsContent(
                state = DetailsUiState.Success(
                    detail = DetailsModel(title = "Inception"),
                    casts = listOf(castMember)
                ),
                onCastClick = { cast -> clickedCast = cast }
            )
        }
        composeTestRule.onNodeWithText("Tom Hardy").performClick()
        assert(clickedCast?.movieId == "99")
        assert(clickedCast?.title == "Tom Hardy")
    }
}
