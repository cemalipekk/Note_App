package com.cemalipek.note_app.presentation.notes

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cemalipek.note_app.presentation.notes.components.NotesGrid
import com.cemalipek.note_app.presentation.notes.components.NotesTopAppBar



@Composable
fun NotesScreen(
    onAddClick: () -> Unit,
    onMenuClick : () -> Unit, // NavGraph'tan gelen fonksiyon
    vm: NotesViewModel = hiltViewModel()
) {
    val notes by vm.notes.collectAsStateWithLifecycle()
    val searchQuery by vm.searchQuery.collectAsStateWithLifecycle()
    var isSearchActive by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }

    val isSelectionMode by vm.isSelectionModeActive.collectAsStateWithLifecycle()
    val selectedIds by vm.selectedNoteIds.collectAsStateWithLifecycle()

    // Geri tuşuna basıldığında seçim modunu iptal etmek için
    BackHandler(enabled = isSelectionMode) {
        vm.clearSelection()
    }

    // NotesScreen kendi Scaffold'unu kullanarak kendi içindeki
    // TopAppBar ve FloatingActionButton'ı yönetir.
    Scaffold(
        topBar = {
            NotesTopAppBar(
                searchQuery = searchQuery,
                isSearchActive = isSearchActive,
                onSearchQueryChange = vm::onSearchQueryChange,
                onSearchActiveChange = { isActive ->
                    isSearchActive = isActive
                    if (!isActive) {
                        vm.onSearchQueryChange("")
                    }
                },
                onMenuClick = onMenuClick, // Gelen fonksiyonu TopAppBar'a iletiyoruz
                focusRequester = focusRequester,
                isSelectionMode = isSelectionMode,
                selectedNoteCount = selectedIds.size,
                onClearSelection = vm::clearSelection,
                onTrashSelected = vm::trashSelectedNotes,
                onArchiveSelected = vm::archiveSelectedNotes
            )
        },
        floatingActionButton = {
            if (!isSelectionMode) {
                FloatingActionButton(onClick = onAddClick) {
                    Icon(imageVector = Icons.Filled.Add, contentDescription = "Not ekle")
                }
            }
        }
    ) { padding ->
        // Scaffold'un içeriği olarak notların listelendiği grid'i koyuyoruz.
        NotesGrid(
            notes = notes,
            modifier = Modifier.padding(padding),
            selectedIds = selectedIds,
            onNoteClick = { note ->
                if (isSelectionMode) {
                    vm.toggleNoteSelection(noteId = note.id)
                } else {
                    // TODO: Not detay sayfasına git
                }
            },
            onNoteLongClick = { note ->
                vm.toggleNoteSelection(note.id)
            }
        )
    }
}