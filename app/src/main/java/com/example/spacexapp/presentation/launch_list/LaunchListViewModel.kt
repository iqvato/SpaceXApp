package com.example.spacexapp.presentation.launch_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spacexapp.data.Result
import com.example.spacexapp.data.local.LaunchEntity
import com.example.spacexapp.data.repository.LaunchRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LaunchListUiState(
    val isLoading: Boolean = false,
    val launches: List<LaunchEntity> = emptyList(),
    val error: String? = null
)

class LaunchListViewModel(
    private val repository: LaunchRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(LaunchListUiState(isLoading = true))
    val uiState: StateFlow<LaunchListUiState> = _uiState.asStateFlow()

    init {
        loadLaunches()
    }

    fun loadLaunches() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            repository.getLaunches().collect { result ->
                when (result) {
                    is Result.Success -> _uiState.value = _uiState.value.copy(isLoading = false, launches = result.data, error = null)
                    is Result.Error -> _uiState.value = _uiState.value.copy(isLoading = false, error = result.message)
                }
            }
        }
    }
}