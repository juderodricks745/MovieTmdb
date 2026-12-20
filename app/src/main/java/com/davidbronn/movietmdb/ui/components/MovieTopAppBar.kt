package com.davidbronn.movietmdb.ui.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.davidbronn.movietmdb.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieTopAppBar(
    title: String,
    canNavigateBack: Boolean,
    onNavigateUp: () -> Unit,
    onLanguageClick: () -> Unit,
    onThemeClick: () -> Unit,
    onSearchClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onNavigateUp) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_back_padded),
                        contentDescription = null
                    )
                }
            }
        },
        actions = {
            if (onSearchClick != null) {
                IconButton(onClick = onSearchClick) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_search),
                        contentDescription = stringResource(id = R.string.lbl_search_movies)
                    )
                }
            }
            IconButton(onClick = onLanguageClick) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_language),
                    contentDescription = stringResource(id = R.string.lbl_language)
                )
            }
            IconButton(onClick = onThemeClick) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_day_night),
                    contentDescription = stringResource(id = R.string.lbl_theme)
                )
            }
        }
    )
}
