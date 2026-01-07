package com.cemalipek.note_app.presentation.trash

import androidx.compose.foundation.layout.padding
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
import com.cemalipek.note_app.presentation.trash.components.TrashedTopAppBar

@Composable
fun TrashScreen(
    onMenuClick: () -> Unit,
    vm: TrashedViewModel = hiltViewModel()
) {

    val notes by vm.notes.collectAsStateWithLifecycle()
    val searchQuery by vm.searchQuery.collectAsStateWithLifecycle()
    var isSearchActive by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }

    val isSelectionMode by vm.isSelectionModeActive.collectAsStateWithLifecycle()
    val selectedIds by vm.selectedNoteIds.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TrashedTopAppBar(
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
                restoreFromTrash = vm::restoreSelectedNotes,
                onDeleteSelection = vm::deleteSelectionNote

            )
        },


        ) { paddingValues ->

        NotesGrid(
            notes,
            modifier = Modifier.padding(paddingValues),
            selectedIds = selectedIds ,
            onNoteClick = { note ->
                if (isSelectionMode) {
                    vm.toggleNoteSelection(noteId = note.id)
                } else {
                    // TODO: Not detay sayfasına git
                }
            },
            onNoteLongClick = { note ->
                vm.toggleNoteSelection(note.id)
            })
    }

}