package com.example.kmptest.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "articles")
data class LocalArticle(
    @PrimaryKey
    val title: String,
    val description: String,
    val date: String,
    val imageURL: String
)
