package com.davidbronn.movietmdb.ui.search

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.davidbronn.movietmdb.R
import com.davidbronn.movietmdb.domain.Constants
import com.davidbronn.movietmdb.domain.model.ItemModel
import com.davidbronn.movietmdb.ui.theme.neobrutalistShadow

@Composable
fun SearchScreen(
    viewModel: SearchViewModel = hiltViewModel(),
    onMovieClick: (ItemModel) -> Unit = {}
) {
    val query by viewModel.query.collectAsStateWithLifecycle()
    val state by viewModel.state.collectAsStateWithLifecycle()

    SearchScreenContent(
        query = query,
        state = state,
        onQueryChanged = viewModel::onQueryChanged,
        onRetry = viewModel::retry,
        onMovieClick = onMovieClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreenContent(
    query: String,
    state: SearchUiState,
    onQueryChanged: (String) -> Unit,
    onRetry: () -> Unit,
    onMovieClick: (ItemModel) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChanged,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .neobrutalistShadow(
                    shadowColor = MaterialTheme.colorScheme.outline,
                    offsetX = 3.dp,
                    offsetY = 3.dp
                ),
            shape = RoundedCornerShape(4.dp),
            placeholder = { Text(text = stringResource(id = R.string.lbl_search_movies)) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.outline,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline
            )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            when (val currentState = state) {
                is SearchUiState.Idle -> {
                    Text(
                        text = "Type a movie name to search",
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        textAlign = TextAlign.Center,
                        fontSize = 16.sp
                    )
                }
                is SearchUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(30.dp)
                            .align(Alignment.Center)
                    )
                }
                is SearchUiState.Error -> {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = currentState.message,
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Center,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = onRetry,
                            shape = RoundedCornerShape(4.dp),
                            border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text(text = stringResource(id = R.string.retry))
                        }
                    }
                }
                is SearchUiState.Success -> {
                    if (currentState.movies.isEmpty()) {
                        Text(
                            text = if (query.isNotBlank()) "No movies found for \"$query\"" else "No movies found",
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .padding(16.dp),
                            textAlign = TextAlign.Center,
                            fontSize = 16.sp
                        )
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(5.dp),
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            items(currentState.movies.size) { index ->
                                val movie = currentState.movies[index]
                                SearchMovieItem(movie = movie, onClick = onMovieClick)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchMovieItem(
    movie: ItemModel,
    onClick: (ItemModel) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .neobrutalistShadow(
                shadowColor = MaterialTheme.colorScheme.outline,
                offsetX = 3.dp,
                offsetY = 3.dp
            )
            .clickable { onClick(movie) },
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box {
            val imageUrl = remember(movie.posterPath) {
                Constants.Urls.buildImageUrl(Constants.Urls.POSTER_200, movie.posterPath)
            }
            AsyncImage(
                model = imageUrl,
                contentDescription = movie.title,
                placeholder = painterResource(id = R.drawable.img_movie_placeholder),
                error = painterResource(id = R.drawable.img_movie_placeholder),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(RoundedCornerShape(4.dp))
            )
            Text(
                text = movie.title,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.6f))
                    .padding(5.dp),
                color = Color.White,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchScreenContentPreview() {
    SearchScreenContent(
        query = "Inception",
        state = SearchUiState.Success(
            movies = listOf(
                ItemModel(id = 1, title = "Inception", posterPath = ""),
                ItemModel(id = 2, title = "Interstellar", posterPath = "")
            )
        ),
        onQueryChanged = {},
        onRetry = {},
        onMovieClick = {}
    )
}
