package com.example.kmptest.data.repo

import com.example.kmptest.data.mappers.toDomain
import com.example.kmptest.data.network.NetworkService
import com.example.kmptest.domain.models.Article
import com.example.kmptest.domain.repo.ArticlesRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ArticlesRepoImpl(
    private val networkService: NetworkService
): ArticlesRepo {
    override fun getArticles(): Flow<List<Article>> = flow {
        val articles = networkService.fetchArticles()
        emit(articles.toDomain())
    }

    override suspend fun addToFav(article: Article) {
    }

    override suspend fun removeFromFav(article: Article) {
    }
}