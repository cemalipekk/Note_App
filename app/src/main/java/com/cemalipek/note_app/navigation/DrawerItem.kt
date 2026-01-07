package com.cemalipek.note_app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Note
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

data class DrawerItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

val drawerItems = listOf(
    DrawerItem(Routes.NOTES, "Notlar", Icons.Filled.Note),
    DrawerItem(Routes.ARCHIVE, "Arşiv", Icons.Filled.Archive),
    DrawerItem(Routes.TRASH, "Çöp Kutusu", Icons.Filled.Delete),
    DrawerItem(Routes.SETTINGS, "Ayarlar", Icons.Filled.Settings)
)

