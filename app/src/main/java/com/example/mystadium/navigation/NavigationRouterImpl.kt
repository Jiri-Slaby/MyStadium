package com.example.mystadium.navigation

import androidx.navigation.NavController

class NavigationRouterImpl(private val navController: NavController) : INavigationRouter {

    override fun navigateToAccount() {
        navController.navigate(Destination.AccountScreen.route)
    }

    override fun navigateToAddStadium() {
        navController.navigate(Destination.AddStadiumScreen.route)
    }

    override fun returnBack() {
        navController.popBackStack()
    }

    override fun navigateToStadiumDetail(id: Long) {
        navController.navigate("stadium_detail/$id")
    }

    override fun navigateToEditStadium(id: Long) {
        navController.navigate("stadium_edit/$id")
    }

    override fun navigateToCalendarScreen() {
        navController.navigate(Destination.CalendarScreen.route)
    }

    override fun navigateToSearchScreen() {
        navController.navigate(Destination.SearchScreen.route)
    }

    override fun navigateToStadiumListScreen() {
        navController.navigate(Destination.StadiumsListScreen.route)
    }

    override fun navigateToQuiz() {
        navController.navigate(Destination.QuizScreen.route)
    }

}