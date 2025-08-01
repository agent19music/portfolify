package com.portfolio.dashboard.ui.screens.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.portfolio.dashboard.data.models.AnalyticsData
import com.portfolio.dashboard.data.repository.MockDataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AnalyticsUiState {
    object Loading : AnalyticsUiState()
    data class Success(val data: AnalyticsData) : AnalyticsUiState()
    data class Error(val message: String) : AnalyticsUiState()
}

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val repository: MockDataRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<AnalyticsUiState>(AnalyticsUiState.Loading)
    val uiState: StateFlow<AnalyticsUiState> = _uiState.asStateFlow()
    
    fun loadAnalyticsData() {
        viewModelScope.launch {
            _uiState.value = AnalyticsUiState.Loading
            
            repository.getAnalyticsData()
                .catch { exception ->
                    _uiState.value = AnalyticsUiState.Error(
                        exception.message ?: "Unknown error occurred"
                    )
                }
                .collect { data ->
                    _uiState.value = AnalyticsUiState.Success(data)
                }
        }
    }
}

