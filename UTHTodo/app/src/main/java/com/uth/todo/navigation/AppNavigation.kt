package com.uth.todo.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.uth.todo.data.auth.FirebaseAuthHelper
import com.uth.todo.data.local.AppDatabase
import com.uth.todo.data.local.PreferencesManager
import com.uth.todo.data.local.SampleDataSeeder
import com.uth.todo.data.local.ThemeMode
import com.uth.todo.data.repository.TaskRepository
import com.uth.todo.ui.addtask.AddTaskScreen
import com.uth.todo.ui.addtask.AddTaskViewModel
import com.uth.todo.ui.addtask.AddTaskViewModelFactory
import com.uth.todo.ui.home.HomeScreen
import com.uth.todo.ui.home.HomeViewModel
import com.uth.todo.ui.home.HomeViewModelFactory
import com.uth.todo.ui.login.LoginScreen
import com.uth.todo.ui.notifications.NotificationsScreen
import com.uth.todo.ui.notifications.NotificationsViewModel
import com.uth.todo.ui.onboarding.OnboardingScreen
import com.uth.todo.ui.profile.ProfileScreen
import com.uth.todo.ui.settings.SettingsScreen
import com.uth.todo.ui.splash.SplashScreen
import com.uth.todo.ui.taskdetail.TaskDetailScreen
import com.uth.todo.ui.taskdetail.TaskDetailViewModel
import com.uth.todo.ui.taskdetail.TaskDetailViewModelFactory
import com.uth.todo.ui.tasklist.TaskListScreen
import com.uth.todo.ui.tasklist.TaskListViewModel
import com.uth.todo.ui.tasklist.TaskListViewModelFactory
import com.uth.todo.ui.theme.UTHWhite
import kotlinx.coroutines.launch

data class BottomNavItem(
    val route: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val label: String
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Home.route, Icons.Filled.Home, Icons.Outlined.Home, "Trang chủ"),
    BottomNavItem(Screen.TaskList.route, Icons.Filled.List, Icons.Outlined.List, "Danh sách"),
    BottomNavItem("add", Icons.Filled.Add, Icons.Filled.Add, ""),
    BottomNavItem(Screen.Notifications.route, Icons.Filled.Notifications, Icons.Outlined.Notifications, "Thông báo"),
    BottomNavItem(Screen.Settings.route, Icons.Filled.Settings, Icons.Outlined.Settings, "Cài đặt"),
)

@Composable
fun AppNavigation(
    database: AppDatabase,
    preferencesManager: PreferencesManager
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val repository = remember { TaskRepository(database.taskDao()) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        SampleDataSeeder.seedIfEmpty(repository)
    }

    val isOnboardingCompleted by preferencesManager.isOnboardingCompleted.collectAsState(initial = null)
    val isLoggedIn by preferencesManager.isLoggedIn.collectAsState(initial = null)
    val userName by preferencesManager.userName.collectAsState(initial = "Minh Anh")
    val userEmail by preferencesManager.userEmail.collectAsState(initial = "minhanh@gmail.com")

    val themeMode by preferencesManager.themeMode.collectAsState(initial = ThemeMode.LIGHT)
    val accentIndex by preferencesManager.accentIndex.collectAsState(initial = 0)
    val fontScale by preferencesManager.fontScale.collectAsState(initial = 1.0f)
    val reminderEnabled by preferencesManager.reminderEnabled.collectAsState(initial = true)
    val soundEnabled by preferencesManager.soundEnabled.collectAsState(initial = true)
    val dailySummaryEnabled by preferencesManager.dailySummaryEnabled.collectAsState(initial = false)
    val language by preferencesManager.language.collectAsState(initial = "Tiếng Việt")

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in listOf(
        Screen.Home.route,
        Screen.TaskList.route,
        Screen.Notifications.route,
        Screen.Settings.route
    )

    if (isOnboardingCompleted == null || isLoggedIn == null) return

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    currentRoute = currentRoute,
                    onItemClick = { route ->
                        if (route == "add") {
                            navController.navigate(Screen.AddTask.route)
                        } else {
                            navController.navigate(route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onSplashFinished = {
                        val dest = when {
                            isOnboardingCompleted != true -> Screen.Onboarding.route
                            isLoggedIn != true -> Screen.Login.route
                            else -> Screen.Home.route
                        }
                        navController.navigate(dest) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onFinished = {
                        scope.launch { preferencesManager.setOnboardingCompleted() }
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Login.route) {
                LoginScreen(
                    onGoogleLoginSuccess = { name, email ->
                        scope.launch { preferencesManager.setUserInfo(name, email) }
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onGuestContinue = {
                        scope.launch { preferencesManager.setUserInfo("Minh Anh", "minhanh@gmail.com") }
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Home.route) {
                val vm: HomeViewModel = viewModel(factory = HomeViewModelFactory(repository))
                HomeScreen(
                    viewModel = vm,
                    userName = userName,
                    onTaskClick = { taskId -> navController.navigate(Screen.TaskDetail.createRoute(taskId)) },
                    onAddTaskClick = { navController.navigate(Screen.AddTask.route) },
                    onSeeAllClick = {
                        navController.navigate(Screen.TaskList.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNotificationClick = {
                        navController.navigate(Screen.Notifications.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }

            composable(Screen.TaskList.route) {
                val vm: TaskListViewModel = viewModel(factory = TaskListViewModelFactory(repository))
                TaskListScreen(
                    viewModel = vm,
                    onTaskClick = { taskId -> navController.navigate(Screen.TaskDetail.createRoute(taskId)) }
                )
            }

            composable(Screen.AddTask.route) {
                val vm: AddTaskViewModel = viewModel(factory = AddTaskViewModelFactory(repository))
                AddTaskScreen(
                    viewModel = vm,
                    onCancel = { navController.popBackStack() },
                    onSaved = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.TaskDetail.route,
                arguments = listOf(navArgument("taskId") { type = NavType.LongType })
            ) { backStackEntry ->
                val taskId = backStackEntry.arguments?.getLong("taskId") ?: 0L
                val vm: TaskDetailViewModel = viewModel(factory = TaskDetailViewModelFactory(repository, taskId))
                TaskDetailScreen(
                    viewModel = vm,
                    onBack = { navController.popBackStack() },
                    onDelete = { navController.popBackStack() }
                )
            }

            composable(Screen.Notifications.route) {
                val vm: NotificationsViewModel = viewModel()
                NotificationsScreen(
                    viewModel = vm,
                    onAddTaskClick = { navController.navigate(Screen.AddTask.route) },
                    onReminderSettingsClick = {
                        navController.navigate(Screen.Settings.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }

            composable(Screen.Settings.route) {
                SettingsScreen(
                    userName = userName,
                    themeMode = themeMode,
                    accentIndex = accentIndex,
                    fontScale = fontScale,
                    reminderEnabled = reminderEnabled,
                    soundEnabled = soundEnabled,
                    dailySummaryEnabled = dailySummaryEnabled,
                    language = language,
                    onThemeModeChange = { mode -> scope.launch { preferencesManager.setThemeMode(mode) } },
                    onAccentIndexChange = { idx -> scope.launch { preferencesManager.setAccentIndex(idx) } },
                    onFontScaleChange = { scale -> scope.launch { preferencesManager.setFontScale(scale) } },
                    onReminderChange = { enabled -> scope.launch { preferencesManager.setReminderEnabled(enabled) } },
                    onSoundChange = { enabled -> scope.launch { preferencesManager.setSoundEnabled(enabled) } },
                    onDailySummaryChange = { enabled -> scope.launch { preferencesManager.setDailySummaryEnabled(enabled) } },
                    onLanguageChange = { lang -> scope.launch { preferencesManager.setLanguage(lang) } },
                    onProfileClick = { navController.navigate(Screen.Profile.route) }
                )
            }

            composable(Screen.Profile.route) {
                val completedCount by repository.getCompletedCount().collectAsState(initial = 0)
                val totalCount by repository.getTotalCount().collectAsState(initial = 0)

                ProfileScreen(
                    userName = userName,
                    userEmail = userEmail,
                    completedCount = completedCount,
                    totalCount = totalCount,
                    onBackClick = { navController.popBackStack() },
                    onLogout = {
                        FirebaseAuthHelper.signOut(context)
                        scope.launch { preferencesManager.logout() }
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun BottomNavBar(
    currentRoute: String?,
    onItemClick: (String) -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    val surface = MaterialTheme.colorScheme.surface
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    Surface(color = surface, shadowElevation = 8.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            bottomNavItems.forEach { item ->
                if (item.route == "add") {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .shadow(4.dp, CircleShape)
                            .clip(CircleShape)
                            .background(primary)
                            .clickable { onItemClick("add") },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Add, "Thêm", tint = UTHWhite, modifier = Modifier.size(28.dp))
                    }
                } else {
                    val isSelected = currentRoute == item.route
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable { onItemClick(item.route) }
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.label,
                            tint = if (isSelected) primary else onVar,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.label,
                            fontSize = 10.sp,
                            color = if (isSelected) primary else onVar,
                            fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                        )
                    }
                }
            }
        }
    }
}
