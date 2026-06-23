package com.example.kmptest.di

import com.example.kmptest.domain.usecase.AddToFavUseCase
import com.example.kmptest.domain.usecase.GetAllArticlesUseCase
import com.example.kmptest.domain.usecase.GetFavoritesUseCase
import com.example.kmptest.domain.usecase.RemoveFromFavUseCase
import org.koin.dsl.module

val domainModule = module {
    factory<GetAllArticlesUseCase> { GetAllArticlesUseCase(get ()) }
    factory<AddToFavUseCase> { AddToFavUseCase(get()) }
    factory<RemoveFromFavUseCase> { RemoveFromFavUseCase(get()) }
    factory<GetFavoritesUseCase> { GetFavoritesUseCase(get()) }
}