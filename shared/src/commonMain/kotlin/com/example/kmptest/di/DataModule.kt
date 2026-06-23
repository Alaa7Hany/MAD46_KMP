package com.example.kmptest.di

import com.example.kmptest.data.database.ArticleDao
import com.example.kmptest.data.database.ArticlesDatabase
import com.example.kmptest.data.database.getDatabaseBuilder
import com.example.kmptest.data.network.NetworkService
import com.example.kmptest.data.network.NetworkServiceImpl
import com.example.kmptest.data.repo.ArticlesRepoImpl
import com.example.kmptest.domain.repo.ArticlesRepo
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType.Application.Json
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val dataModules = module {
    single {
        HttpClient{
            install(ContentNegotiation){
                json(
                    json = Json{
                        ignoreUnknownKeys = true
                    }
                )
            }

            install(Logging) {
                level = LogLevel.ALL
            }
        }
    }

    single<NetworkService> {
        NetworkServiceImpl(get())
    }

    single<ArticlesRepo> {
        ArticlesRepoImpl(get(), get())
    }

    single<ArticlesDatabase> {
        getDatabaseBuilder()
    }

    single<ArticleDao> {
        get<ArticlesDatabase>().getArticleDao()
    }
}