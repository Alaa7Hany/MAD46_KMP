package com.example.kmptest.domain.usecase

import com.example.kmptest.domain.models.Article
import com.example.kmptest.domain.repo.ArticlesRepo

class GetAllArticlesUseCase(private val articlesRepo: ArticlesRepo) {
    operator fun invoke() = articlesRepo.getArticles()
}

class AddToFavUseCase(private val articlesRepo: ArticlesRepo) {
    suspend operator fun invoke(article: Article) = articlesRepo.addToFav(article)
}

class RemoveFromFavUseCase(private val articlesRepo: ArticlesRepo) {
    suspend operator fun invoke(article: Article) = articlesRepo.removeFromFav(article)
}