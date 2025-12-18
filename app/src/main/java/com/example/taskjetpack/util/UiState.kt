package com.example.taskjetpack.util

import com.example.taskjetpack.util.model.User

sealed class UiState {
    object Loading : UiState()
    data class Success(
        val users: List<User>
    ) : UiState()
    data class Error(val message: String) : UiState()
}