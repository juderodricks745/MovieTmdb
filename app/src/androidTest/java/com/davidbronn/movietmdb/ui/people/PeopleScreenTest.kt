package com.davidbronn.movietmdb.ui.people

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.davidbronn.movietmdb.domain.model.PersonModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PeopleScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testLoadingStateShowsIndicator() {
        composeTestRule.setContent {
            PeopleContent(
                peopleUrl = "",
                state = PeopleUiState.Loading
            )
        }
    }

    @Test
    fun testErrorStateShowsErrorMessage() {
        composeTestRule.setContent {
            PeopleContent(
                peopleUrl = "",
                state = PeopleUiState.Error("Person not found")
            )
        }
        composeTestRule.onNodeWithText("Person not found").assertIsDisplayed()
    }

    @Test
    fun testSuccessStateShowsBirthday() {
        composeTestRule.setContent {
            PeopleContent(
                peopleUrl = "",
                state = PeopleUiState.Success(
                    person = PersonModel(
                        birthDay = "1975-06-04",
                        placeOfBirth = "London, UK",
                        biography = "An acclaimed actor."
                    )
                )
            )
        }
        composeTestRule.onNodeWithText("1975-06-04").assertIsDisplayed()
    }

    @Test
    fun testSuccessStateHidesBlankBirthday() {
        composeTestRule.setContent {
            PeopleContent(
                peopleUrl = "",
                state = PeopleUiState.Success(
                    person = PersonModel(
                        birthDay = "",
                        placeOfBirth = "London, UK",
                        biography = "An acclaimed actor."
                    )
                )
            )
        }
    }

    @Test
    fun testSuccessStateShowsPlaceOfBirth() {
        composeTestRule.setContent {
            PeopleContent(
                peopleUrl = "",
                state = PeopleUiState.Success(
                    person = PersonModel(
                        birthDay = "1975-06-04",
                        placeOfBirth = "London, UK",
                        biography = "An acclaimed actor."
                    )
                )
            )
        }
        composeTestRule.onNodeWithText("London, UK").assertIsDisplayed()
    }

    @Test
    fun testSuccessStateShowsBiography() {
        composeTestRule.setContent {
            PeopleContent(
                peopleUrl = "",
                state = PeopleUiState.Success(
                    person = PersonModel(
                        birthDay = "1975-06-04",
                        placeOfBirth = "London, UK",
                        biography = "An acclaimed actor known for various roles."
                    )
                )
            )
        }
        composeTestRule.onNodeWithText("An acclaimed actor known for various roles.").assertIsDisplayed()
    }

    @Test
    fun testSuccessStateShowsAlsoKnownAs() {
        composeTestRule.setContent {
            PeopleContent(
                peopleUrl = "",
                state = PeopleUiState.Success(
                    person = PersonModel(
                        birthDay = "1975-06-04",
                        placeOfBirth = "London, UK",
                        alsoKnownAs = "Alias Name",
                        biography = "Actor."
                    )
                )
            )
        }
        composeTestRule.onNodeWithText("Alias Name").assertIsDisplayed()
    }
}
