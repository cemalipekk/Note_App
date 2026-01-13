package com.cemalipek.note_app.presentation.archive

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Unarchive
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
fun ArchiveScreen(
    onMenuClick: () -> Unit,
    onNoteClick: (Long) -> Unit,
    vm: ArchivedViewModel = hiltViewModel()
) {

    val notes by vm.notes.collectAsStateWithLifecycle()
    val searchQuery by vm.searchQuery.collectAsStateWithLifecycle()
    var isSearchActive by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }

    val isSelectionMode by vm.isSelectionModeActive.collectAsStateWithLifecycle()
    val selectedIds by vm.selectedNoteIds.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Arşiv",
                searchQuery = searchQuery,
                isSearchActive = isSearchActive,
                onSearchQueryChange = vm::onSearchQueryChange,
                onSearchActiveChange = { isActive ->
                    isSearchActive = isActive
                    if (!isActive) {
                        vm.onSearchQueryChange("")
                    }
                },
                searchPlaceholder = "Arşivde ara...",
                onMenuClick = onMenuClick, // Gelen fonksiyonu TopAppBar'a iletiyoruz
                focusRequester = focusRequester,
                isSelectionMode = isSelectionMode,
                selectedCount = selectedIds.size,
                onClearSelection = vm::clearSelection,
                selectionActions = listOf(
                    TopBarAction(Icons.Default.Unarchive, contentDescription = "Arşivden çıkar", onClick = vm::unarchiveSelectedNotes)
                )
            )
        }


    ) { paddingValues ->

        NotesGrid(
            notes,
            modifier = Modifier.padding(paddingValues),
            selectedIds = selectedIds ,
            onNoteClick = { note ->
                if (isSelectionMode) {
                    vm.toggleNoteSelection(noteId = note.id)
                } else {
                    onNoteClick(note.id)
                }
            },
            onNoteLongClick = { note ->
                vm.toggleNoteSelection(note.id)
            })
    }

}