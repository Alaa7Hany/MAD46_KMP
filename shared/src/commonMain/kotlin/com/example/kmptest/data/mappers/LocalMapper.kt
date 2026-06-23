package com.example.kmptest.data.mappers

import com.example.kmptest.data.models.LocalArticle
import com.example.kmptest.domain.models.Article

fun Article.toLocal(): LocalArticle{
    return LocalArticle(
        title = this.title,
        description = this.description,
        imageURL = this.imageURL,
        date = this.date
    )
}

fun LocalArticle.toDomain(): Article{
    return Article(
        title = this.title,
        description = this.description,
        imageURL = this.imageURL,
        date = this.date,
        isFavorite = true
    )
}

fun List<LocalArticle>.toDomain(): List<Article>{
    return this.map { it.toDomain() }
}