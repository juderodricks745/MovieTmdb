package com.davidbronn.movietmdb.ui.movies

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.davidbronn.movietmdb.R
import com.davidbronn.movietmdb.domain.Constants
import com.davidbronn.movietmdb.domain.model.ItemModel
import com.davidbronn.movietmdb.ui.theme.neobrutalistShadow
import kotlinx.coroutines.flow.flowOf

@Composable
fun MovieListScreen(
    viewModel: MoviesViewModel = hiltViewModel(),
    onMovieClick: (ItemModel) -> Unit = {}
) {
    val movies = viewModel.moviesFlow.collectAsLazyPagingItems()

    MovieListContent(
        movies = movies,
        onMovieClick = onMovieClick
    )
}

@Composable
fun MovieListContent(
    movies: LazyPagingItems<ItemModel>,
    onMovieClick: (ItemModel) -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .semantics { testTag = "movieListScreen" }
    ) {
        MovieGrid(
            movies = movies,
            onMovieClick = onMovieClick,
            modifier = Modifier.fillMaxSize()
        )
        MovieListLoadState(
            movies = movies,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MovieListContentPreview() {
    val movies = flowOf(
        PagingData.from(
            listOf(
                ItemModel(id = 1, title = "Movie 1", posterPath = ""),
                ItemModel(id = 2, title = "Movie 2", posterPath = "")
            )
        )
    ).collectAsLazyPagingItems()

    MovieListContent(
        movies = movies,
        onMovieClick = {}
    )
}

@Composable
fun MovieGrid(
    movies: LazyPagingItems<ItemModel>,
    onMovieClick: (ItemModel) -> Unit,
    modifier: Modifier = Modifier
) {
    val onRetry = remember(movies) { movies::retry }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.semantics { testTag = "movieGrid" },
        contentPadding = PaddingValues(5.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        items(
            count = movies.itemCount,
            key = { index ->
                val movie = movies[index]
                if (movie != null) "${movie.id}_$index" else "placeholder_$index"
            }
        ) { index ->
            movies[index]?.let { movie ->
                MovieItem(
                    movie = movie,
                    onClick = onMovieClick
                )
            }
        }

        if (movies.loadState.append is LoadState.Loading) {
            item {
                LoadingItem()
            }
        }

        val appendError = movies.loadState.append as? LoadState.Error
        if (appendError != null) {
            item {
                ErrorItem(
                    message = appendError.error.localizedMessage,
                    onRetryClick = onRetry
                )
            }
        }
    }
}

@Composable
fun MovieItem(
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
            .clickable { onClick(movie) }
            .semantics { testTag = "movieItem_${movie.id}" },
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box {
            MoviePoster(
                posterPath = movie.posterPath,
                contentDescription = movie.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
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

@Composable
private fun MoviePoster(
    posterPath: String,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    val imageUrl = remember(posterPath) {
        Constants.Urls.buildImageUrl(Constants.Urls.POSTER_200, posterPath)
    }

    AsyncImage(
        model = imageUrl,
        contentDescription = contentDescription,
        placeholder = painterResource(id = R.drawable.img_movie_placeholder),
        error = painterResource(id = R.drawable.img_movie_placeholder),
        contentScale = ContentScale.Crop,
        modifier = modifier.clip(RoundedCornerShape(4.dp)),
    )
}

@Composable
private fun MovieListLoadState(
    movies: LazyPagingItems<ItemModel>,
    modifier: Modifier = Modifier
) {
    val onRetry = remember(movies) { movies::retry }

    when (val refreshState = movies.loadState.refresh) {
        is LoadState.Loading -> {
            CircularProgressIndicator(
                modifier = modifier.size(30.dp)
            )
        }
        is LoadState.Error -> {
            ErrorItem(
                message = refreshState.error.localizedMessage,
                onRetryClick = onRetry,
                modifier = modifier.padding(horizontal = 16.dp)
            )
        }
        else -> Unit
    }
}

@Composable
fun LoadingItem() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .semantics { testTag = "loadingItem" },
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(modifier = Modifier.size(30.dp))
    }
}

@Composable
fun ErrorItem(
    message: String?,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = message.orEmpty(),
            color = MaterialTheme.colorScheme.error,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(5.dp))
        Button(
            onClick = onRetryClick,
            shape = RoundedCornerShape(4.dp),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text(text = stringResource(id = R.string.retry))
        }
    }
}
