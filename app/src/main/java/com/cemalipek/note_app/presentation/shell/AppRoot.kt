package com.cemalipek.note_app.presentation.shell

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.cemalipek.note_app.ThemePReferences.ThemeMode
import com.cemalipek.note_app.ThemePReferences.ThemeViewModel
import com.cemalipek.note_app.navigation.AppNavHost
import com.cemalipek.note_app.ui.theme.Note_AppTheme
import kotlinx.coroutines.launch

@Composable
fun AppRoot() {
    val themeVm: ThemeViewModel = hiltViewModel()
    val mode = themeVm.themeMode.collectAsStateWithLifecycle().value

    val darkTheme = when (mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }

    Note_AppTheme(darkTheme = darkTheme) {

        val navController = rememberNavController()
        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val scope = rememberCoroutineScope()

        val currentRoute =
            navController.currentBackStackEntryAsState().value?.destination?.route

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                AppDrawer(
                    currentRoute = currentRoute,
                    onItemClick = { route ->
                        scope.launch { drawerState.close() }
                        if (currentRoute != route) {
                            navController.navigate(route) { launchSingleTop = true }
                        }
                    }
                )
            }
        ) {
            AppNavHost(
                navController = navController,
                openDrawer = { scope.launch { drawerState.open() } }
            )
        }
    }
}