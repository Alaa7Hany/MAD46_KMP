package com.example.kmptest.presentation.view

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.kmptest.domain.models.Article

@Composable
fun ArticleCard(
    article: Article,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.padding(8.dp)
            .border(1.dp, Color.Gray)
            .clickable { onClick() }
    ) {
        Column {
            AsyncImage(
                model = article.imageURL,
                contentDescription = article.title
            )
            Text(article.title, fontSize = 20.sp)
            Text(article.description, fontSize = 14.sp)
        }
    }
}