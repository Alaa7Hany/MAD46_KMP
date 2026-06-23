package com.example.kmptest.data.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.example.kmptest.data.models.LocalArticle

@Database(entities = [LocalArticle::class], version = 1)
abstract class ArticlesDatabase : RoomDatabase() {
    abstract fun getArticleDao(): ArticleDao
}

expect fun getDatabaseBuilder(): ArticlesDatabase
