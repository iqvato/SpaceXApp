package com.example.spacexapp.presentation.launch_detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spacexapp.data.Result
import com.example.spacexapp.data.local.LaunchEntity
import com.example.spacexapp.data.repository.LaunchRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LaunchDetailUiState(
    val isLoading: Boolean = false,
    val launch: LaunchEntity? = null,
    val error: String? = null
)

class LaunchDetailViewModel(
    private val repository: LaunchRepository,
    private val launchId: String
) : ViewModel() {
    private val _uiState = MutableStateFlow(LaunchDetailUiState(isLoading = true))
    val uiState: StateFlow<LaunchDetailUiState> = _uiState.asStateFlow()

    init {
        loadLaunch()
    }

    fun loadLaunch() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            repository.getLaunchById(launchId).collect { result ->
                when (result) {
                    is Result.Success -> _uiState.value = _uiState.value.copy(isLoading = false, launch = result.data)
                    is Result.Error -> _uiState.value = _uiState.value.copy(isLoading = false, error = result.message)
                }
            }
        }
    }
}