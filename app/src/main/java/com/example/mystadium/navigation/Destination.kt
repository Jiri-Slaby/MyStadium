package com.example.mystadium.navigation

sealed class Destination(val route: String)
{
    object AddStadiumScreen : Destination("add")
    object StadiumsListScreen : Destination("list_screen")
    object AccountScreen : Destination("account_screen")
    object CalendarScreen : Destination("calendar_screen")
    object SearchScreen : Destination("search_screen")
    object QuizScreen : Destination("quiz_screen")
}