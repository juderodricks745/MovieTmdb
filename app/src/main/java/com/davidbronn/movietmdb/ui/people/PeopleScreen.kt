package com.davidbronn.movietmdb.ui.people

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.davidbronn.movietmdb.R
import com.davidbronn.movietmdb.domain.model.PersonModel
import com.davidbronn.movietmdb.domain.Constants
import com.davidbronn.movietmdb.ui.theme.neobrutalistShadow
import coil.compose.AsyncImage

@Composable
fun PeopleScreen(
    peopleUrl: String
) {
    val viewModel: PeopleViewModel = hiltViewModel()
    LaunchedEffect(Unit) {
        viewModel.processIntent(PeopleIntent.LoadPerson)
    }

    val state by viewModel.state.collectAsStateWithLifecycle()

    PeopleContent(
        peopleUrl = peopleUrl,
        state = state
    )
}

@Composable
fun PeopleContent(
    peopleUrl: String,
    state: PeopleUiState
) {
    when (state) {
        is PeopleUiState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(modifier = Modifier.size(30.dp))
            }
        }
        is PeopleUiState.Error -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
        is PeopleUiState.Success -> {
            val person = state.person
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    modifier = Modifier
                        .padding(top = 20.dp)
                        .size(200.dp)
                        .neobrutalistShadow(
                            shadowColor = MaterialTheme.colorScheme.outline,
                            offsetX = 3.dp,
                            offsetY = 3.dp
                        ),
                    shape = CircleShape,
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    PersonProfileImage(
                        peopleUrl = peopleUrl,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    PersonInfoText(text = person.birthDay, topPadding = 15)
                    PersonInfoText(text = person.placeOfBirth)
                    PersonInfoText(text = person.deathDay)
                    PersonInfoText(text = person.alsoKnownAs)

                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = stringResource(id = R.string.biography),
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = person.biography,
                        modifier = Modifier.padding(top = 5.dp),
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 14.sp,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun PersonInfoText(
    text: String,
    topPadding: Int = 0
) {
    if (text.isBlank()) return

    Text(
        text = text,
        modifier = Modifier.padding(top = topPadding.dp),
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 14.sp
    )
}

@Composable
private fun PersonProfileImage(
    peopleUrl: String,
    modifier: Modifier = Modifier
) {
    val imageUrl = remember(peopleUrl) {
        Constants.Urls.buildImageUrl(Constants.Urls.POSTER_200, peopleUrl)
    }

    AsyncImage(
        model = imageUrl,
        contentDescription = null,
        placeholder = painterResource(id = R.drawable.img_movie_placeholder),
        error = painterResource(id = R.drawable.img_movie_placeholder),
        contentScale = ContentScale.Crop,
        modifier = modifier.clip(CircleShape),
    )
}

@Preview(showBackground = true)
@Composable
private fun PeopleContentPreview() {
    PeopleContent(
        peopleUrl = "",
        state = PeopleUiState.Success(
            person = PersonModel(
                birthDay = "1970-01-01",
                placeOfBirth = "Los Angeles, California, USA",
                biography = "This is a sample biography of the person."
            )
        )
    )
}
