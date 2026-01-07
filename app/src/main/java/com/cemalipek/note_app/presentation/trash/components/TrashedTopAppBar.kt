package com.cemalipek.note_app.presentation.trash.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import kotlin.reflect.KFunction1

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrashedTopAppBar(
    searchQuery: String,
    isSearchActive: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onSearchActiveChange: (Boolean) -> Unit,
    onMenuClick: () -> Unit,
    focusRequester: FocusRequester,
    isSelectionMode: Boolean,
    selectedNoteCount: Int,
    onClearSelection: () -> Unit,
    restoreFromTrash: () -> Unit,
    onDeleteSelection: () -> Unit

) {
    // Arama aktif olduğunda klavyeyi aç ve TextField'a odaklan
    LaunchedEffect(isSearchActive) {
        if (isSearchActive) {
            focusRequester.requestFocus()
        }
    }

    TopAppBar(
        title = {
            // 1. Öncelik: Seçim modu aktifse, seçilen öğe sayısını göster.
            if (isSelectionMode) {
                Text("$selectedNoteCount seçildi")
            }
            // 2. Öncelik: Arama modu aktifse, arama çubuğunu göster.
            else if (isSearchActive) {
                TextField(
                    value = searchQuery,
                    onValueChange = onSearchQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    placeholder = { Text("Notlarda ara...") },
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                    )
                )
            }
            // 3. Hiçbiri aktif değilse, normal başlığı göster.
            else {
                Text("Çöp Kutusu")
            }
        },
        navigationIcon = {
            // Seçim modu aktifse "X" (kapat) ikonu göster.
            if (isSelectionMode) {
                IconButton(onClick = onClearSelection) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Seçimi temizle")
                }
            }

            // Değilse, normal menü ikonunu göster.
            else {
                IconButton(onClick = onMenuClick) {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "Menü")
                }
            }
        },
        actions = {
            // Seçim modu aktifse "Çöp Kutusu" (sil) ikonu göster.
            if (isSelectionMode) {
                IconButton(onClick = restoreFromTrash ) {
                    Icon(imageVector = Icons.Default.Restore, contentDescription = "Seçilenleri Geri YÜkle")
                }
                IconButton(onClick = onDeleteSelection) {
                    Icon(imageVector = Icons.Default.DeleteForever, contentDescription = "Seçilenleri Kalıcı olarak sil")
                }
            }
            // Değilse, normal arama ikonunu göster.
            else {
                IconButton(onClick = { onSearchActiveChange(!isSearchActive) }) {
                    Icon(imageVector = Icons.Default.Search, contentDescription = "Ara")
                }
            }
        }
    )
}