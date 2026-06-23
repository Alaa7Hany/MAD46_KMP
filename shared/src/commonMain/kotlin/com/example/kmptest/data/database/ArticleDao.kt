package com.example.kmptest.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.kmptest.data.models.LocalArticle
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    @Query("SELECT * FROM articles")
    fun getFavoriteArticles(): Flow<List<LocalArticle>>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticle(article: LocalArticle)
    @Query("DELETE FROM articles WHERE title = :title")
    suspend fun deleteArticle(title: String)
}