package com.example.kadr.ui.home

import com.example.kadr.data.remote.MovieDto
import java.util.Locale

private const val POSTER_BASE = "https://image.tmdb.org/t/p/w342"

data class MovieUi(
    val id: Int,
    val title: String,
    val rating: String?,
    val year: String?,
    val posterUrl: String?
)

fun MovieDto.toUi(): MovieUi = MovieUi(
    id = id,
    title = title,
    rating = if (voteCount > 0) "%.1f".format(Locale.US, voteAverage) else null,
    year = releaseDate?.take(4)?.ifEmpty { null },
    posterUrl = posterPath?.let { POSTER_BASE + it }
)