package com.example.kmptest.presentation.contract

import com.example.kmptest.domain.models.Article

sealed class ArticleIntent {
    object GetAllArticles : ArticleIntent()
    data class AddToFav(val article: Article) : ArticleIntent()
    data class RemoveFromFav(val article: Article) : ArticleIntent()
}