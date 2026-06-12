package com.devraul.moviecatalog.repository

import androidx.room.Database
import androidx.room.RoomDatabase
import com.devraul.moviecatalog.entity.MovieEntity

@Database(
    entities = [MovieEntity::class],
    version = 1
)
abstract class MovieDatabase : RoomDatabase() {

    abstract fun movieDAO(): MovieDAO
}