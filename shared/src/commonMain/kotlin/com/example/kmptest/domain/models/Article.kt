package com.example.kmptest.domain.models

data class Article(
    val title: String,
    val description: String,
    val imageURL: String,
    val date: String,
    val isFavorite: Boolean = false
)