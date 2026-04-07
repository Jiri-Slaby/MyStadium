package com.example.mystadium.navigation

interface INavigationRouter {
    fun navigateToAddStadium()
    fun navigateToAccount()
    fun returnBack()
    fun navigateToStadiumDetail(id: Long)
    fun navigateToEditStadium(id: Long)
    fun navigateToCalendarScreen()
    fun navigateToSearchScreen()
    fun navigateToStadiumListScreen()
    fun navigateToQuiz()
}