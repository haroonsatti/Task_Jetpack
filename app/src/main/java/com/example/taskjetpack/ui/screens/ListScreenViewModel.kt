package com.example.taskjetpack.ui.screens

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskjetpack.util.UiState
import com.example.taskjetpack.util.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ListScreenViewModel(
    private val repository: Repository = Repository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState



    fun fetchPosts( context: Context) {
        viewModelScope.launch {


            val hasInternet = isInternetAvailable(context)

            if (!hasInternet) {
                    _uiState.value = UiState.Error("No Internet connection")
                return@launch
            }

            try {
                val result = repository.fetchPosts()
                result.fold(
                    onSuccess = { users ->
                        _uiState.value = UiState.Success(users)

                    },
                    onFailure = { error ->
                            _uiState.value = UiState.Error(error.message ?: "Unknown Error")

                    }
                )
            } catch (e: Exception) {
                    _uiState.value = UiState.Error(e.message ?: "Error")

            }
        }
    }



    fun refresh(context: Context ) {
        fetchPosts( context = context)
    }

    fun isInternetAvailable(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}
