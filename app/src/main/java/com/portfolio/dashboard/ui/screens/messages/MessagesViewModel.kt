package com.portfolio.dashboard.ui.screens.messages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.portfolio.dashboard.data.models.Message
import com.portfolio.dashboard.data.repository.MockDataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class MessagesUiState {
    object Loading : MessagesUiState()
    data class Success(val messages: List<Message>) : MessagesUiState()
    data class Error(val message: String) : MessagesUiState()
}

@HiltViewModel
class MessagesViewModel @Inject constructor(
    private val repository: MockDataRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<MessagesUiState>(MessagesUiState.Loading)
    val uiState: StateFlow<MessagesUiState> = _uiState.asStateFlow()
    
    fun loadMessages() {
        viewModelScope.launch {
            _uiState.value = MessagesUiState.Loading
            
            repository.getMessages()
                .catch { exception ->
                    _uiState.value = MessagesUiState.Error(
                        exception.message ?: "Unknown error occurred"
                    )
                }
                .collect { messages ->
                    _uiState.value = MessagesUiState.Success(messages)
                }
        }
    }
    
    fun markAsRead(messageId: String) {
        viewModelScope.launch {
            try {
                repository.markMessageAsRead(messageId)
                // In a real app, this would update the local state or reload messages
                loadMessages()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    fun archiveMessage(messageId: String) {
        viewModelScope.launch {
            try {
                repository.archiveMessage(messageId)
                // In a real app, this would update the local state or reload messages
                loadMessages()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}

