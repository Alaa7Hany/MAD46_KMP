package com.example.kmptest.data.mappers

import com.example.kmptest.data.models.ArticleDTO
import com.example.kmptest.domain.models.Article

fun ArticleDTO.toDomain(): Article {
    return Article(
        title = this.name ?: "",
        description = this.desc ?: "",
        imageURL = this.imgUrl ?: "",
        date = this.date ?: ""
    )
}

fun List<ArticleDTO>.toDomain(): List<Article>{
    return this.map { it.toDomain() }
}