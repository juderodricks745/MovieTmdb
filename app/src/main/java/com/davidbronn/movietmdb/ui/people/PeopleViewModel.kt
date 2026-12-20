package com.davidbronn.movietmdb.ui.people

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davidbronn.movietmdb.domain.model.PersonModel
import com.davidbronn.movietmdb.domain.repository.PersonRepository
import com.davidbronn.movietmdb.domain.model.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class PeopleIntent {
    data object LoadPerson : PeopleIntent()
}

sealed interface PeopleUiState {
    data object Loading : PeopleUiState
    data class Error(val message: String) : PeopleUiState
    data class Success(val person: PersonModel) : PeopleUiState
}

@HiltViewModel
class PeopleViewModel @Inject constructor(
    private val repository: PersonRepository,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val peopleID: Int? = savedStateHandle["peopleID"]

    private val _state = MutableStateFlow<PeopleUiState>(PeopleUiState.Loading)
    val state: StateFlow<PeopleUiState> = _state.asStateFlow()

    fun processIntent(intent: PeopleIntent) {
        when (intent) {
            PeopleIntent.LoadPerson -> loadPerson()
        }
    }

    private fun loadPerson() {
        if (peopleID == null) {
            _state.value = PeopleUiState.Error("Person not found")
            return
        }
        viewModelScope.launch {
            _state.value = PeopleUiState.Loading
            when (val resource = repository.fetchPersonDetails(personId = peopleID)) {
                is Resource.Error -> _state.value = PeopleUiState.Error(resource.message)
                is Resource.Success -> _state.value = PeopleUiState.Success(resource.data)
            }
        }
    }
}
