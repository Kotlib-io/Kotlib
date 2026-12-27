package io.github.kotlib.di

import io.github.kotlib.data.api.CatalogApi
import io.github.kotlib.data.api.LibraryApi
import io.github.kotlib.data.api.ManifestApi
import org.koin.dsl.module

val appModule = module {
    single { CatalogApi(get()) }
    single { LibraryApi(get()) }
    single { ManifestApi(get()) }
}
