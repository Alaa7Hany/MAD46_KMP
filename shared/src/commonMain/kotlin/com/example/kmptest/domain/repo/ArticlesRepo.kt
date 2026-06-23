package com.example.kmptest.domain.repo

import com.example.kmptest.domain.models.Article
import kotlinx.coroutines.flow.Flow

interface ArticlesRepo {
    fun getArticles(): Flow<List<Article>>
    suspend fun addToFav(article: Article)
    suspend fun removeFromFav(article: Article)
    fun getFavorites(): Flow<List<Article>>
}