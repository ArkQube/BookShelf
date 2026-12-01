package com.example.bookshelf.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoutes {
    @Serializable
    data object Catalog : NavRoutes()

    @Serializable
    data object AddBook : NavRoutes()

    @Serializable
    data class BookDetail(val bookId: Int) : NavRoutes()
}
