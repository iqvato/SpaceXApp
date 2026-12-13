package com.example.spacexapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.spacexapp.data.local.AppDatabase
import com.example.spacexapp.data.remote.RetrofitClient
import com.example.spacexapp.data.repository.LaunchRepository
import com.example.spacexapp.presentation.launch_detail.LaunchDetailScreen
import com.example.spacexapp.presentation.launch_detail.LaunchDetailViewModel
import com.example.spacexapp.presentation.launch_list.LaunchListScreen
import com.example.spacexapp.presentation.launch_list.LaunchListViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = AppDatabase.getDatabase(context)
    val repository = LaunchRepository(RetrofitClient.apiService, database.launchDao())

    NavHost(navController = navController, startDestination = "launch_list") {
        composable("launch_list") {
            val viewModel: LaunchListViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return LaunchListViewModel(repository) as T
                    }
                }
            )
            LaunchListScreen(
                viewModel = viewModel,
                onLaunchClick = { id ->
                    navController.navigate("launch_detail/$id")
                }
            )
        }
        composable(
            route = "launch_detail/{launchId}",
            arguments = listOf(navArgument("launchId") { type = NavType.StringType })
        ) { backStackEntry ->
            val launchId = backStackEntry.arguments?.getString("launchId") ?: ""
            val viewModel: LaunchDetailViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return LaunchDetailViewModel(repository, launchId) as T
                    }
                }
            )
            LaunchDetailScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}