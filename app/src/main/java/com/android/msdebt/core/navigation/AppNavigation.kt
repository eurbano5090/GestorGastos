package com.android.msdebt.core.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.android.msdebt.ui.screens.home.DebtDetailScreen
import com.android.msdebt.ui.screens.home.DebtListScreen
import com.android.msdebt.ui.screens.add.AddScreen
import com.android.msdebt.ui.screens.add.EditScreen
import com.android.msdebt.ui.screens.done.DoneScreen
import com.android.msdebt.viewModel.home.DebtViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: DebtViewModel = viewModel()
    NavHost(
        navController = navController,
        startDestination = "debtList"
    ) {
        composable("debtList") {
            DebtListScreen(
                viewModel = viewModel,
                navController = navController)
        }
        composable("done") {
            DoneScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(
            route = "debtDetail/{debtItemId}",
            arguments = listOf(navArgument("debtItemId") { type = NavType.StringType })  // <- STRING no INT
        ) { backStackEntry ->
            val debtItemId = backStackEntry.arguments?.getString("debtItemId") ?: ""  // <- Así se obtiene
            DebtDetailScreen(
                debtItemId = debtItemId,
                viewModel = viewModel,
                navController = navController
            )
        }
        composable("add") {
            AddScreen(
                navController = navController,
                debt = null,
                viewModel = viewModel)
        }
        composable(
            route = "edit/{debtItemId}",
            arguments = listOf(navArgument("debtItemId") { type = NavType.StringType })
        ) { backStackEntry ->
            val debtItemId = backStackEntry.arguments?.getString("debtItemId") ?: ""
            EditScreen(
                navController = navController,
                debtItemId = debtItemId,
                viewModel = viewModel
            )
        }
    }}