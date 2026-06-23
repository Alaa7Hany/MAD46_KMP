package com.example.kmptest.presentation.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.kmptest.presentation.contract.ArticleIntent
import com.example.kmptest.presentation.viewmodel.ArticlesViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ArticlesScreen(){
    val viewModel: ArticlesViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (state.isLoading){
            LoadingIndicator(color = Color.Magenta)
        }
        else if (state.error != null){
            Text(state.error ?: "HHHHMMMMMMMMM")
        }
        else LazyColumn {
            items(state.articles) { article ->
                ArticleCard(
                    article,
                    onClick = {
                        if (!article.isFavorite)
                            viewModel.handleIntent(ArticleIntent.AddToFav(article))
                        else viewModel.handleIntent(ArticleIntent.RemoveFromFav(article))
                  },
                )
            }
        }
    }
}