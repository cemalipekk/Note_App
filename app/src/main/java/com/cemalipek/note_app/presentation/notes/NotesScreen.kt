package com.cemalipek.note_app.presentation.notes

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Delete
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
import com.cemalipek.note_app.presentation.common.components.AppTopBar
import com.cemalipek.note_app.presentation.common.components.TopBarAction
import com.cemalipek.note_app.presentation.notes.components.NotesGrid




@Composable
fun NotesScreen(
    onAddClick: () -> Unit,
    onMenuClick : () -> Unit, // NavGraph'tan gelen fonksiyon
    onNoteClick : (Long) -> Unit,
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
            AppTopBar(
                title = "Notlar",
                searchQuery = searchQuery,
                isSearchActive = isSearchActive,
                onSearchQueryChange = vm::onSearchQueryChange,
                onSearchActiveChange = { isActive ->
                    isSearchActive = isActive
                    if (!isActive) {
                        vm.onSearchQueryChange("")
                    }
                },
                searchPlaceholder = "Notlarda ara...",
                onMenuClick = onMenuClick, // Gelen fonksiyonu TopAppBar'a iletiyoruz
                focusRequester = focusRequester,
                isSelectionMode = isSelectionMode,
                selectedCount = selectedIds.size,
                onClearSelection = vm::clearSelection,
                selectionActions = listOf(
                    TopBarAction(Icons.Default.Archive, "Arşivle", vm::archiveSelectedNotes),
                    TopBarAction(Icons.Default.Delete, "Sil", vm::trashSelectedNotes),
                )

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
                    //Dışardan gelen fonksiyonu notun idsiyle çağırdık
                    onNoteClick(note.id)
                }
            },
            onNoteLongClick = { note ->
                vm.toggleNoteSelection(note.id)
            }
        )
    }
}