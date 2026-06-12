package com.devraul.moviecatalog.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import com.devraul.moviecatalog.entity.MovieEntity
import com.devraul.moviecatalog.repository.MovieRepository

class MovieViewModel(
    context: Context
) : ViewModel() {

    private val repository =
        MovieRepository.getInstance(context)

    fun loadInitialData() {
        repository.loadInitialData()
    }

    fun getAllMovies(): List<MovieEntity> {
        return repository.getAllMovies()
    }

    fun getMovieById(id: Int): MovieEntity? {
        return repository.getMovieById(id)
    }

    fun insert(movie: MovieEntity) {
        repository.insert(movie)
    }

    fun update(movie: MovieEntity) {
        repository.update(movie)
    }

    fun delete(movie: MovieEntity) {
        repository.delete(movie)
    }
}