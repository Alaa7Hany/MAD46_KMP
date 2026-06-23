package com.example.kmptest.domain.usecase

import com.example.kmptest.domain.models.Article
import com.example.kmptest.domain.repo.ArticlesRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn

class GetAllArticlesUseCase(private val articlesRepo: ArticlesRepo) {
    operator fun invoke(): Flow<List<Article>> = combine(
        articlesRepo.getArticles(),
        articlesRepo.getFavorites()
    ){ articles, favorites ->
        val favSet = favorites.map { it.title }.toSet()
        articles.map { article ->
            article.copy(isFavorite = favSet.contains(article.title))
        }
    }.flowOn(Dispatchers.Default)
}

class AddToFavUseCase(private val articlesRepo: ArticlesRepo) {
    suspend operator fun invoke(article: Article) = articlesRepo.addToFav(article)
}

class RemoveFromFavUseCase(private val articlesRepo: ArticlesRepo) {
    suspend operator fun invoke(article: Article) = articlesRepo.removeFromFav(article)
}

class GetFavoritesUseCase(private val articlesRepo: ArticlesRepo) {
    operator fun invoke() = articlesRepo.getFavorites()
}