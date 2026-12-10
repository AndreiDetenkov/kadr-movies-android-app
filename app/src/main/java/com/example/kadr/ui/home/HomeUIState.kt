package com.example.kadr.ui.home

import com.example.kadr.data.remote.MovieDto

sealed interface HomeUIState {
    data object Loading : HomeUIState
    data class Success(val movies: List<MovieDto>) : HomeUIState
    data class Error(val message: String) : HomeUIState
}