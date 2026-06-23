package com.example.kmptest.data.network

import com.example.kmptest.data.models.ArticleDTO
import com.example.kmptest.data.models.ArticlesResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter


interface NetworkService {
    suspend fun fetchArticles(): List<ArticleDTO>
}

class NetworkServiceImpl(private val client: HttpClient): NetworkService {
    private companion object{
        const val BASE_URL = "https://newsapi.org/v2"
        const val COUNTRY = "us"
        const val CATEGORY = "business"
        const val API_KEY = "86e3ef7d102044b99ed021e109eb5388"
        const val ENDPOINT = "$BASE_URL/top-headlines?"
    }

    override suspend fun fetchArticles(): List<ArticleDTO>{
        val result = client.get(ENDPOINT) {
            parameter("country", COUNTRY)
            parameter("category", CATEGORY)
            parameter("apiKey", API_KEY)
        }
        when(result.status.value){
            in 200..299 -> {
                val response = result.body<ArticlesResponse>()
                return response.articles
            }
            else -> return emptyList()
        }
    }
}