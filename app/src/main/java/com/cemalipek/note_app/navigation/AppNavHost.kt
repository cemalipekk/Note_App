package com.cemalipek.note_app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.cemalipek.note_app.presentation.archive.ArchiveScreen
import com.cemalipek.note_app.presentation.settings.SettingsScreen
import com.cemalipek.note_app.presentation.trash.TrashScreen
import com.cemalipek.note_app.presentation.add_notes.AddNoteScreen
import com.cemalipek.note_app.presentation.notes.NotesScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    openDrawer: () -> Unit,
) {
    NavHost(navController = navController, startDestination = Routes.NOTES) {

        composable(Routes.NOTES) {
            NotesScreen(
                onMenuClick = openDrawer,
                onAddClick = { navController.navigate(Routes.ADD_NOTE) }
            )
        }
        composable(Routes.ADD_NOTE) {
            AddNoteScreen(
                onBack = { navController.popBackStack()}
            )
        }

        composable(Routes.ARCHIVE) { ArchiveScreen(onMenuClick = openDrawer) }
        composable(Routes.TRASH) { TrashScreen(onMenuClick = openDrawer) }
        composable(Routes.SETTINGS) { SettingsScreen(onMenuClick = openDrawer) }



    }
}