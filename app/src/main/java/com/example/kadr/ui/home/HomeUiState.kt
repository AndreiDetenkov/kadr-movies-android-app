package com.example.kadr.ui.home

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val movies: List<MovieUi>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}