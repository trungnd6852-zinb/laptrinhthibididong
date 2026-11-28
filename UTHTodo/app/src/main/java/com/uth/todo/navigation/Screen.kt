package com.uth.todo.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Onboarding : Screen("onboarding")
    data object Login : Screen("login")
    data object Home : Screen("home")
    data object TaskList : Screen("task_list")
    data object AddTask : Screen("add_task")
    data object TaskDetail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: Long) = "task_detail/$taskId"
    }
    data object Profile : Screen("profile")
    data object Notifications : Screen("notifications")
    data object Settings : Screen("settings")
}
