package com.uth.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.uth.todo.data.local.AppDatabase
import com.uth.todo.data.local.PreferencesManager
import com.uth.todo.navigation.AppNavigation
import com.uth.todo.ui.theme.UTHTodoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val preferencesManager = PreferencesManager(applicationContext)

        setContent {
            UTHTodoTheme {
                AppNavigation(
                    database = database,
                    preferencesManager = preferencesManager
                )
            }
        }
    }
}
