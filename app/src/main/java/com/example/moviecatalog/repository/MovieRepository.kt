package com.devraul.moviecatalog.repository

import android.content.Context
import androidx.room.Room
import com.devraul.moviecatalog.entity.MovieEntity

class MovieRepository private constructor(
    context: Context
) {

    private val database = Room.databaseBuilder(
        context,
        MovieDatabase::class.java,
        "movie_database"
    )
        .allowMainThreadQueries()
        .build()

    private val dao = database.movieDAO()

    fun loadInitialData() {

        if (dao.getAll().isEmpty()) {

            dao.insert(
                MovieEntity(
                    title = "Interestelar",
                    genre = "Ficção Científica",
                    year = 2014,
                    description = "Exploradores viajam através de um buraco de minhoca para salvar a humanidade."
                )
            )

            dao.insert(
                MovieEntity(
                    title = "Avatar",
                    genre = "Ficção Científica",
                    year = 2009,
                    description = "Um ex-fuzileiro é enviado ao planeta Pandora."
                )
            )
        }
    }

    fun getAllMovies() = dao.getAll()

    fun getMovieById(id: Int) =
        dao.getMovieById(id)

    fun insert(movie: MovieEntity) =
        dao.insert(movie)

    fun update(movie: MovieEntity) =
        dao.update(movie)

    fun delete(movie: MovieEntity) =
        dao.delete(movie)

    companion object {

        private var repository: MovieRepository? = null

        fun getInstance(context: Context): MovieRepository {

            if (repository == null) {
                repository = MovieRepository(context)
            }

            return repository!!
        }
    }
}