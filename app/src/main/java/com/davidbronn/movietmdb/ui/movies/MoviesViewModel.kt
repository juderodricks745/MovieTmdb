package com.davidbronn.movietmdb.ui.movies

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.davidbronn.movietmdb.domain.model.ItemModel
import com.davidbronn.movietmdb.domain.repository.MoviesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class MoviesViewModel @Inject constructor(
    repo: MoviesRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    // initialKey restores the approximate page after process death.
    // PagingSource.getRefreshKey picks the nearest page from the anchor,
    // so the list re-opens close to where the user was rather than at page 1.
    // The onPageLoaded callback saves each loaded page to SavedStateHandle so
    // the approximate scroll position survives process kill.
    val moviesFlow: Flow<PagingData<ItemModel>> =
        repo.fetchMovies(
            initialKey = savedStateHandle[KEY_PAGE],
            onPageLoaded = { page -> savedStateHandle[KEY_PAGE] = page }
        ).cachedIn(viewModelScope)

    companion object {
        const val KEY_PAGE = "movies_initial_page"
    }
}