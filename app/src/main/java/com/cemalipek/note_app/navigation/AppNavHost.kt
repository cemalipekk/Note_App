package com.cemalipek.note_app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.cemalipek.note_app.presentation.archive.ArchiveScreen
import com.cemalipek.note_app.presentation.settings.SettingsScreen
import com.cemalipek.note_app.presentation.trash.TrashScreen
import com.cemalipek.note_app.presentation.add_notes.AddNoteScreen
import com.cemalipek.note_app.presentation.note_detail.NoteDetailScreen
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
                onAddClick = { navController.navigate("note_detail_screen/-1L") },
                onNoteClick = {noteId ->
                    navController.navigate("note_detail_screen/$noteId")
                },

            )
        }

        composable(
            route = "note_detail_screen/{noteId}",
            arguments = listOf(navArgument("noteId") {
                type = NavType.LongType
                defaultValue = -1L

            })
        ) {
            // Burada daha önce oluşturduğunuz NoteDetailScreen'i çağıracaksınız.
            NoteDetailScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.ARCHIVE) {
            ArchiveScreen(
                onMenuClick = openDrawer,
                onNoteClick = { noteId ->
                    navController.navigate("note_detail_screen/$noteId")
                }
            ) }
        composable(Routes.TRASH) { TrashScreen(onMenuClick = openDrawer) }
        composable(Routes.SETTINGS) { SettingsScreen(onMenuClick = openDrawer) }



    }
}