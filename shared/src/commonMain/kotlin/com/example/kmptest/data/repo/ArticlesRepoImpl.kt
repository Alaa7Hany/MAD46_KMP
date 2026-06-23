package com.example.kmptest.data.repo

import com.example.kmptest.data.database.ArticleDao
import com.example.kmptest.data.mappers.toDomain
import com.example.kmptest.data.mappers.toLocal
import com.example.kmptest.data.network.NetworkService
import com.example.kmptest.domain.models.Article
import com.example.kmptest.domain.repo.ArticlesRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ArticlesRepoImpl(
    private val networkService: NetworkService,
    private val articleDao: ArticleDao
): ArticlesRepo {
    override fun getArticles(): Flow<List<Article>> = flow {
        val articles = networkService.fetchArticles()
        emit(articles.toDomain())
    }

    override suspend fun addToFav(article: Article) {
        articleDao.insertArticle(article.toLocal())
    }

    override suspend fun removeFromFav(article: Article) {
        articleDao.deleteArticle(article.title)
    }

    override fun getFavorites(): Flow<List<Article>> = flow {
        articleDao.getFavoriteArticles().collect { localArticles ->
            emit(localArticles.toDomain())
        }
    }
}