package com.davidbronn.movietmdb.ui.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davidbronn.movietmdb.domain.model.CastItemModel
import com.davidbronn.movietmdb.domain.model.DetailsModel
import com.davidbronn.movietmdb.domain.repository.DetailsRepository
import com.davidbronn.movietmdb.domain.model.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class DetailsIntent {
    data object LoadMovieDetails : DetailsIntent()
}

sealed interface DetailsUiState {
    data object Loading : DetailsUiState
    data class Error(val message: String) : DetailsUiState
    data class Success(
        val detail: DetailsModel,
        val casts: List<CastItemModel> = emptyList(),
        val similarMovies: List<CastItemModel> = emptyList(),
    ) : DetailsUiState
}

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: DetailsRepository,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val movieID: Int? = savedStateHandle["movieID"]

    private val _state = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val state: StateFlow<DetailsUiState> = _state.asStateFlow()

    fun processIntent(intent: DetailsIntent) {
        when (intent) {
            DetailsIntent.LoadMovieDetails -> loadMovieDetails()
        }
    }

    private fun loadMovieDetails() {
        if (movieID == null) {
            _state.value = DetailsUiState.Error("Movie not found")
            return
        }
        viewModelScope.launch {
            _state.value = DetailsUiState.Loading

            // supervisorScope ensures that if one async block fails, siblings still complete.
            // Without it, an uncaught exception in any child would cancel all siblings,
            // leaving the UI in a loading state with no error message.
            supervisorScope {
                val movieDetailDeferred = async { repository.fetchMovieDetails(movieID) }
                val similarMoviesDeferred = async { repository.fetchSimilarMovies(movieID) }
                val movieCastsDeferred = async { repository.fetchMoviesCast(movieID) }

                val movieDetail = movieDetailDeferred.await()
                val similarMovies = similarMoviesDeferred.await()
                val movieCasts = movieCastsDeferred.await()

                when (movieDetail) {
                    is Resource.Error -> {
                        _state.value = DetailsUiState.Error(movieDetail.message)
                    }
                    is Resource.Success -> {
                        val detail = movieDetail.data
                        val casts = (movieCasts as? Resource.Success)?.data.orEmpty()
                        val similar = (similarMovies as? Resource.Success)?.data.orEmpty()
                        _state.value = DetailsUiState.Success(
                            detail = detail,
                            casts = casts,
                            similarMovies = similar,
                        )
                    }
                }
            }
        }
    }
}
