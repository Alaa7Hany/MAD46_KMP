package com.example.kmptest.presentation.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.kmptest.domain.models.Article
import kmptest.shared.generated.resources.Res
import kmptest.shared.generated.resources.placeholder
import org.jetbrains.compose.resources.painterResource

@Composable
fun ArticleCard(
    article: Article,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier.padding(8.dp)
            .clickable { onClick() },
        border = BorderStroke(1.dp, Color.Gray),
        shape = RoundedCornerShape(8.dp)
    ) {

        Box {
            Column(
                modifier = Modifier.padding(8.dp)
            ) {
                AsyncImage(
                    modifier = Modifier
                        .height(200.dp)
                        .border(
                            width = 1.dp,
                            color = Color.Gray,
                            shape = RoundedCornerShape(8.dp),
                        )
                        .clip(RoundedCornerShape(8.dp)),
                    model = article.imageURL,
                    contentDescription = article.title,
                    placeholder = painterResource(Res.drawable.placeholder),
                    error = painterResource(Res.drawable.placeholder),
                    clipToBounds = true,
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(article.title, fontSize = 20.sp, color = Color.Black, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(6.dp))
                Text(article.description, fontSize = 14.sp, color = Color.Gray)
            }

            IconButton(
                modifier = Modifier.align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(30.dp),
                onClick = {}
            ){
                Icon(
                    imageVector = if (article.isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Add to favorites",
                    tint = Color.Magenta,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
}