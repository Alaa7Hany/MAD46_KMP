package com.example.kmptest.presentation.view

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import coil3.compose.AsyncImage
import com.example.kmptest.domain.models.Article

@Composable
fun ArticleCard(article: Article) {
    Card {
        Column {
            AsyncImage(
                model = article.imageURL,
                contentDescription = article.title
            )
            Text(article.title)
            Text(article.description)
        }
    }
}