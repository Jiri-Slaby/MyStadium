package com.example.mystadium.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mystadium.account.AccountScreen
import com.example.mystadium.AddEditScreens.AddStadiumScreen
import com.example.mystadium.AddEditScreens.EditStadiumScreen
import com.example.mystadium.AddEditScreens.EditStadiumViewModel
import com.example.mystadium.quiz.QuizScreen
import com.example.mystadium.stadiumA.StadiumCalendarScreen
import com.example.mystadium.stadiumA.StadiumDetailScreenRoute
import com.example.mystadium.stadiumA.StadiumListScreen
import com.example.mystadium.stadiumA.StadiumSearchScreen


@Composable
fun NavGraph(
    startDestination: String,
    navHostController: NavHostController = rememberNavController(),
    navRouter: INavigationRouter = remember { NavigationRouterImpl(navHostController) }
){

    NavHost(navController = navHostController, startDestination = startDestination) {

        composable(route = Destination.AccountScreen.route) {
            AccountScreen(navRouter, navHostController)
        }

        composable(route = Destination.StadiumsListScreen.route) {
            StadiumListScreen(navRouter, navHostController)
        }

        composable(route = Destination.AddStadiumScreen.route) {
            AddStadiumScreen(navRouter)
        }
        composable(route = Destination.SearchScreen.route) {
            StadiumSearchScreen(navRouter, navHostController)
        }
        composable(route = Destination.CalendarScreen.route) {
            StadiumCalendarScreen(navRouter, navHostController)
        }

        composable(Destination.QuizScreen.route) {
            QuizScreen(
                navigation = navRouter,
                navController = navHostController,
                onQuizFinished = {
                    navHostController.navigate(Destination.AccountScreen.route) {
                        popUpTo(Destination.QuizScreen.route) { inclusive = true }
                    }
                }
            )
        }


        composable("stadium_detail/{stadiumId}") { backStackEntry ->
            val stadiumId = backStackEntry.arguments?.getString("stadiumId")?.toLongOrNull()
            if (stadiumId != null) {
                StadiumDetailScreenRoute(
                    stadiumId = stadiumId,
                    navigation = navRouter
                )
            }
        }

        composable("stadium_edit/{stadiumId}") { backStackEntry ->
            val stadiumId = backStackEntry.arguments?.getString("stadiumId")?.toLongOrNull()
            val viewModel: EditStadiumViewModel = hiltViewModel()

            val stadium = viewModel.getStadiumById(stadiumId ?: -1)
                .collectAsState(initial = null).value

            LaunchedEffect(key1 = stadium) {
                if (stadium != null && viewModel.editingStadiumId == null) {
                    viewModel.loadStadium(stadium)
                }
            }

            EditStadiumScreen(
                navigation = navRouter,
                viewModel = viewModel
            )
        }




    }

}