package com.example.kmptest.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kmptest.domain.models.Article
import com.example.kmptest.domain.usecase.AddToFavUseCase
import com.example.kmptest.domain.usecase.GetAllArticlesUseCase
import com.example.kmptest.domain.usecase.GetFavoritesUseCase
import com.example.kmptest.domain.usecase.RemoveFromFavUseCase
import com.example.kmptest.presentation.contract.ArticleIntent
import com.example.kmptest.presentation.contract.ArticlesUIState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn

class ArticlesViewModel(
    private val getAllArticlesUseCase: GetAllArticlesUseCase,
    private val addToFavUseCase: AddToFavUseCase,
    private val removeFromFavUseCase: RemoveFromFavUseCase,
    private val getFavoritesUseCase: GetFavoritesUseCase
): ViewModel() {
    private val _state = MutableStateFlow(ArticlesUIState())
    val state = _state.asStateFlow()

    init {
        loadArticles()
    }

    fun handleIntent(intent: ArticleIntent){
        when(intent){
            is ArticleIntent.GetAllArticles -> loadArticles()
            is ArticleIntent.AddToFav -> addToFav(intent.article)
            is ArticleIntent.RemoveFromFav -> removeFromFav(intent.article)
        }
    }

    fun loadArticles(){
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            getAllArticlesUseCase()
            .catch { error ->
                _state.update { it.copy(isLoading = false, error = error.message) }
            }
            .collect { articles ->
                _state.update { it.copy(articles = articles, isLoading = false) }
            }
        }
    }

    fun addToFav(article: Article){
        viewModelScope.launch {
            addToFavUseCase(article)
        }
    }

    fun removeFromFav(article: Article){
        viewModelScope.launch {
            removeFromFavUseCase(article)
        }
    }
}