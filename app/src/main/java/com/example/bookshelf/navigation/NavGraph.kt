package com.example.bookshelf.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.bookshelf.screens.AddBookScreen
import com.example.bookshelf.screens.BookDetailScreen
import com.example.bookshelf.screens.CatalogScreen
import com.example.bookshelf.viewmodel.BookViewModel

@Composable
fun NavGraph(viewModel: BookViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDest = backStackEntry?.destination
    val isDetail = currentDest?.hasRoute<NavRoutes.BookDetail>() == true

    Scaffold(
        bottomBar = {
            if (!isDetail) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDest?.hasRoute<NavRoutes.Catalog>() == true,
                        onClick = {
                            navController.navigate(NavRoutes.Catalog) {
                                popUpTo(NavRoutes.Catalog) { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Catalog") },
                        label = { Text("Catalog") }
                    )
                    NavigationBarItem(
                        selected = currentDest?.hasRoute<NavRoutes.AddBook>() == true,
                        onClick = {
                            navController.navigate(NavRoutes.AddBook) {
                                popUpTo(NavRoutes.Catalog) { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(Icons.Default.Add, contentDescription = "Add Book") },
                        label = { Text("Add Book") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Catalog,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<NavRoutes.Catalog> {
                CatalogScreen(
                    viewModel = viewModel,
                    onBookClick = { id ->
                        navController.navigate(NavRoutes.BookDetail(id))
                    }
                )
            }
            composable<NavRoutes.AddBook> {
                AddBookScreen(
                    viewModel = viewModel,
                    onSaved = {
                        navController.navigate(NavRoutes.Catalog) {
                            popUpTo(NavRoutes.Catalog) { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable<NavRoutes.BookDetail> { entry ->
                val route = entry.toRoute<NavRoutes.BookDetail>()
                BookDetailScreen(
                    bookId = route.bookId,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
