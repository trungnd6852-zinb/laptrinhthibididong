package com.uth.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.uth.todo.data.local.AppDatabase
import com.uth.todo.data.local.PreferencesManager
import com.uth.todo.data.local.ThemeMode
import com.uth.todo.navigation.AppNavigation
import com.uth.todo.ui.theme.UTHTodoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val preferencesManager = PreferencesManager(applicationContext)

        setContent {
            val themeMode by preferencesManager.themeMode.collectAsState(initial = ThemeMode.LIGHT)
            val accentIndex by preferencesManager.accentIndex.collectAsState(initial = 0)
            val fontScale by preferencesManager.fontScale.collectAsState(initial = 1.0f)

            UTHTodoTheme(
                themeMode = themeMode,
                accentIndex = accentIndex,
                fontScale = fontScale
            ) {
                AppNavigation(
                    database = database,
                    preferencesManager = preferencesManager
                )
            }
        }
    }
}
