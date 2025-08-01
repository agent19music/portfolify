package com.portfolio.dashboard.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsData(
    val newMessagesEnabled: Boolean = true,
    val weeklyReportsEnabled: Boolean = true,
    val selectedTheme: ThemeOption = ThemeOption.SYSTEM
)

sealed class SettingsUiState {
    object Loading : SettingsUiState()
    data class Success(val settings: SettingsData) : SettingsUiState()
    data class Error(val message: String) : SettingsUiState()
}

@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {
    
    private val _uiState = MutableStateFlow<SettingsUiState>(SettingsUiState.Loading)
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()
    
    private var currentSettings = SettingsData()
    
    fun loadSettings() {
        viewModelScope.launch {
            try {
                // In a real app, this would load from DataStore or SharedPreferences
                _uiState.value = SettingsUiState.Success(currentSettings)
            } catch (e: Exception) {
                _uiState.value = SettingsUiState.Error(
                    e.message ?: "Failed to load settings"
                )
            }
        }
    }
    
    fun updateNewMessagesEnabled(enabled: Boolean) {
        viewModelScope.launch {
            currentSettings = currentSettings.copy(newMessagesEnabled = enabled)
            _uiState.value = SettingsUiState.Success(currentSettings)
            // In a real app, save to DataStore
        }
    }
    
    fun updateWeeklyReportsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            currentSettings = currentSettings.copy(weeklyReportsEnabled = enabled)
            _uiState.value = SettingsUiState.Success(currentSettings)
            // In a real app, save to DataStore
        }
    }
    
    fun updateTheme(theme: ThemeOption) {
        viewModelScope.launch {
            currentSettings = currentSettings.copy(selectedTheme = theme)
            _uiState.value = SettingsUiState.Success(currentSettings)
            // In a real app, save to DataStore and apply theme
        }
    }
    
    fun clearCache() {
        viewModelScope.launch {
            // In a real app, clear cached data
            // Show success message
        }
    }
    
    fun exportData() {
        viewModelScope.launch {
            // In a real app, export user data
            // Show file picker or share intent
        }
    }
    
    fun sendFeedback() {
        // In a real app, open email client or feedback form
    }
    
    fun openPrivacyPolicy() {
        // In a real app, open privacy policy URL
    }
    
    fun openTermsOfService() {
        // In a real app, open terms of service URL
    }
}

