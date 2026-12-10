package com.example.kadr.ui.home

import com.example.kadr.data.remote.MovieDto

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val movies: List<MovieDto>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}