package com.example.postreaderapplication.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.postreaderapplication.presentation.screens.postlist.PostListScreen

sealed class Screen(val route: String) {

    object PostList : Screen("post_list")

    data class Post(val id: Int) :
        Screen("post/{id}") {
        companion object {
            fun createRoute(id: Int): String {
                return "post/$id"
            }
            const val ROUTE = "post/{id}"
        }
    }
}

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navHostController,
        startDestination = Screen.PostList.route
    ) {
        composable(Screen.PostList.route) {
            PostListScreen { navigateTo ->
                navHostController.navigate(navigateTo)
            }
        }
    }
}