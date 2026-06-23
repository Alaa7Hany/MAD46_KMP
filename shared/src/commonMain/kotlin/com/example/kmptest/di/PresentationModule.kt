package com.example.kmptest.di

import com.example.kmptest.presentation.viewmodel.ArticlesViewModel
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModelOf

val presentationModule = module {
    viewModelOf(::ArticlesViewModel)
}