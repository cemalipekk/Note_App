package com.cemalipek.note_app.presentation.common.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,

    // Search
    searchQuery: String,
    isSearchActive: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onSearchActiveChange: (Boolean) -> Unit,
    searchPlaceholder: String,
    focusRequester: FocusRequester,

    // Drawer menu
    onMenuClick: () -> Unit,

    // Selection mode
    isSelectionMode: Boolean,
    selectedCount: Int,
    onClearSelection: () -> Unit,
    selectionActions: List<TopBarAction>
) {
    LaunchedEffect(isSearchActive) {
        if (isSearchActive) focusRequester.requestFocus()
    }

    TopAppBar(
        navigationIcon = {
            IconButton(
                onClick = {
                    when {
                        isSelectionMode -> onClearSelection()
                        else -> onMenuClick()
                    }
                }
            ) {
                Icon(
                    imageVector = if (isSelectionMode) Icons.Default.Close else Icons.Default.Menu,
                    contentDescription = if (isSelectionMode) "Seçimi kapat" else "Menü"
                )
            }
        },
        title = {
            when {
                isSelectionMode -> Text("$selectedCount seçildi")
                isSearchActive -> {
                    TextField(
                        value = searchQuery,
                        onValueChange = onSearchQueryChange,
                        placeholder = { Text(searchPlaceholder) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }
                else -> Text(title)
            }
        },
        actions = {
            when {
                isSelectionMode -> {
                    selectionActions.forEach { action ->
                        IconButton(onClick = action.onClick) {
                            Icon(action.icon, contentDescription = action.contentDescription)
                        }
                    }
                }
                else -> {
                    IconButton(onClick = { onSearchActiveChange(!isSearchActive) }) {
                        Icon(Icons.Default.Search, contentDescription = "Ara")
                    }
                }
            }
        }
    )
}