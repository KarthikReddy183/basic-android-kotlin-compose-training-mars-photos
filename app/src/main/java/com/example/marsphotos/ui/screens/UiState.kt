package com.example.marsphotos.ui.screens

import com.example.marsphotos.network.MarsPhoto

sealed interface UiState {
    data class Success(val photos: List<MarsPhoto>): UiState
    object Loading: UiState
    object Error: UiState
}