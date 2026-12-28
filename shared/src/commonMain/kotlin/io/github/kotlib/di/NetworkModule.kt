package io.github.kotlib.di

import io.github.kotlib.core.network.initialization
import io.ktor.client.HttpClient
import org.koin.dsl.module

val networkModule = module {
    single<HttpClient> {
        initialization()
    }
}
