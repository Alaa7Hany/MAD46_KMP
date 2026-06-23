package com.example.kmptest.presentation.contract

import com.example.kmptest.domain.models.Article

data class ArticlesUIState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
