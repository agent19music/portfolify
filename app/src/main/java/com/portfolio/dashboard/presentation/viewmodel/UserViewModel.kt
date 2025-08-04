package com.portfolio.dashboard.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.portfolio.dashboard.data.models.User
import com.portfolio.dashboard.data.models.UserInsert
import com.portfolio.dashboard.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserUiState())
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val users = userRepository.getAllUsers()

            _uiState.value = _uiState.value.copy(
                users = users,
                isLoading = false,
                error = null
            )
        }
    }

    fun loadUserById(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val user = userRepository.getUserById(id)

            _uiState.value = _uiState.value.copy(
                selectedUser = user,
                isLoading = false,
                error = if (user == null) "User not found" else null
            )
        }
    }

    fun createUser(name: String, email: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val userInsert = UserInsert(name = name, email = email)
            val newUser = userRepository.insertUser(userInsert)

            if (newUser != null) {
                // Refresh the users list
                loadUsers()
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to create user"
                )
            }
        }
    }

    fun updateUser(id: Int, name: String?, email: String?) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val updates = mutableMapOf<String, Any>()
            name?.let { updates["name"] = it }
            email?.let { updates["email"] = it }

            val updatedUser = userRepository.updateUser(id, updates)

            if (updatedUser != null) {
                loadUsers()
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to update user"
                )
            }
        }
    }

    fun deleteUser(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val success = userRepository.deleteUser(id)

            if (success) {
                loadUsers()
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to delete user"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class UserUiState(
    val users: List<User> = emptyList(),
    val selectedUser: User? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)