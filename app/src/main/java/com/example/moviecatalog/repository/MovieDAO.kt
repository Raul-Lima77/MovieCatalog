package com.devraul.moviecatalog.repository

import androidx.room.*
import com.devraul.moviecatalog.entity.MovieEntity

@Dao
interface MovieDAO {

    @Query("SELECT * FROM movies")
    fun getAll(): List<MovieEntity>

    @Query("SELECT * FROM movies WHERE id = :id")
    fun getMovieById(id: Int): MovieEntity?

    @Insert
    fun insert(movie: MovieEntity)

    @Update
    fun update(movie: MovieEntity)

    @Delete
    fun delete(movie: MovieEntity)
}