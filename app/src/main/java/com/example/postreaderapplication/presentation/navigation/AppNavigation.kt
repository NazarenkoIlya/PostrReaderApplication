package com.example.postreaderapplication.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.postreaderapplication.presentation.screens.postdetail.PostDetailScreen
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
        composable(
            route = Screen.Post.ROUTE,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                    nullable = false
                }
            )
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("id") ?: return@composable

            PostDetailScreen(
                id = id,
                onBackClick = { navHostController.popBackStack() },
            )
        }
    }
}