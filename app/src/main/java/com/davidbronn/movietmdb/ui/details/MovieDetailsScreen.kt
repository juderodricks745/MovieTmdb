package com.davidbronn.movietmdb.ui.details

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.davidbronn.movietmdb.R
import com.davidbronn.movietmdb.domain.model.CastItemModel
import com.davidbronn.movietmdb.domain.model.DetailsModel
import com.davidbronn.movietmdb.domain.Constants
import com.davidbronn.movietmdb.ui.theme.neobrutalistShadow
import coil.compose.AsyncImage

@Composable
fun MovieDetailsScreen(
    onCastClick: (CastItemModel) -> Unit = {}
) {
    val viewModel: DetailsViewModel = hiltViewModel()

    // LaunchedEffect(Unit) re-fires when the composable re-enters after process death,
    // causing a redundant network fetch. This is intentional: the app has no local cache,
    // so re-fetching is the only way to restore state. SavedStateHandle re-delivers
    // movieID correctly, so the right data is always loaded.
    LaunchedEffect(Unit) {
        viewModel.processIntent(DetailsIntent.LoadMovieDetails)
    }

    val state by viewModel.state.collectAsStateWithLifecycle()

    MovieDetailsContent(
        state = state,
        onCastClick = onCastClick
    )
}

@Composable
fun MovieDetailsContent(
    state: DetailsUiState,
    onCastClick: (CastItemModel) -> Unit
) {
    val onCastItemClick = remember(onCastClick) { { item: CastItemModel ->
        if (!item.isMovie) onCastClick(item)
    }}
    val noOpItemClick: (CastItemModel) -> Unit = remember { {} }

    when (state) {
        is DetailsUiState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(modifier = Modifier.size(30.dp))
            }
        }
        is DetailsUiState.Error -> {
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
        is DetailsUiState.Success -> {
            val details = state.detail
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .verticalScroll(rememberScrollState())
            ) {
                MovieBackdrop(
                    backdropPath = details.backDropPath,
                    contentDescription = details.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                )

                if (details.showTagline) {
                    Text(
                        text = details.tagLine,
                        modifier = Modifier.padding(start = 10.dp, end = 10.dp, top = 25.dp),
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                details.runtime.takeIf { it.isNotBlank() }?.let { runtime ->
                    DetailText(text = runtime)
                }

                details.genres.takeIf { it.isNotBlank() }?.let { genres ->
                    DetailText(text = genres, maxLines = 1)
                }

                details.overview.takeIf { it.isNotBlank() }?.let { overview ->
                    SectionCard(title = stringResource(id = R.string.lbl_synopsis)) {
                        Text(
                            text = overview,
                            modifier = Modifier.padding(10.dp),
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 14.sp,
                            lineHeight = 18.sp
                        )
                    }
                }

                if (state.casts.isNotEmpty()) {
                    CastSection(
                        title = stringResource(id = R.string.cast),
                        items = state.casts,
                        onItemClick = onCastItemClick
                    )
                }

                if (state.similarMovies.isNotEmpty()) {
                    CastSection(
                        title = stringResource(id = R.string.similar_movies),
                        items = state.similarMovies,
                        onItemClick = noOpItemClick
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailText(
    text: String,
    maxLines: Int = Int.MAX_VALUE
) {
    Text(
        text = text,
        modifier = Modifier.padding(start = 10.dp, top = 5.dp),
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 14.sp,
        maxLines = maxLines,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
private fun SectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .neobrutalistShadow(
                shadowColor = MaterialTheme.colorScheme.outline,
                offsetX = 3.dp,
                offsetY = 3.dp
            ),
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column {
            Text(
                text = title,
                modifier = Modifier.padding(start = 5.dp, top = 10.dp),
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            content()
        }
    }
}

@Composable
private fun CastSection(
    title: String,
    items: List<CastItemModel>,
    onItemClick: (CastItemModel) -> Unit
) {
    SectionCard(title = title) {
        LazyRow(
            contentPadding = PaddingValues(5.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(items.size) { index ->
                CastItem(
                    item = items[index],
                    onClick = onItemClick
                )
            }
        }
    }
}

@Composable
private fun CastItem(
    item: CastItemModel,
    onClick: (CastItemModel) -> Unit
) {
    Card(
        modifier = Modifier
            .width(120.dp)
            .height(160.dp)
            .neobrutalistShadow(
                shadowColor = MaterialTheme.colorScheme.outline,
                offsetX = 3.dp,
                offsetY = 3.dp
            )
            .clickable { onClick(item) },
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box {
            MovieImage(
                imagePath = item.url,
                contentDescription = item.title,
                imageWidth = ImageWidth.Poster,
                modifier = Modifier.fillMaxSize()
            )
            if (item.isMovie.not()) {
                Text(
                    text = item.title,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .background(Color.Black.copy(alpha = 0.6f))
                        .padding(vertical = 3.dp),
                    color = Color.White,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun MovieBackdrop(
    backdropPath: String,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    MovieImage(
        imagePath = backdropPath,
        contentDescription = contentDescription,
        imageWidth = ImageWidth.Backdrop,
        modifier = modifier
    )
}

@Composable
private fun MovieImage(
    imagePath: String,
    contentDescription: String,
    imageWidth: ImageWidth,
    modifier: Modifier = Modifier
) {
    val imageUrl = remember(imagePath, imageWidth) {
        Constants.Urls.buildImageUrl(imageWidth.baseUrl, imagePath)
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

private enum class ImageWidth(val baseUrl: String) {
    Poster(Constants.Urls.POSTER_200),
    Backdrop(Constants.Urls.POSTER_500)
}

@Preview(showBackground = true)
@Composable
private fun MovieDetailsContentPreview() {
    MovieDetailsContent(
        state = DetailsUiState.Success(
            detail = DetailsModel(
                title = "Movie Title",
                tagLine = "An amazing movie tag line",
                overview = "This is a sample movie overview text that describes the plot.",
                runtime = "120 min",
                genres = "Action / Sci-Fi",
                showTagline = true
            ),
            casts = emptyList(),
            similarMovies = emptyList()
        ),
        onCastClick = {}
    )
}
