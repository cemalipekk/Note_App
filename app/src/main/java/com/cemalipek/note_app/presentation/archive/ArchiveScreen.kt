package com.cemalipek.note_app.presentation.archive

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cemalipek.note_app.presentation.archive.companent.ArchivesTopAppBar
import com.cemalipek.note_app.presentation.common.SimpleScreen
import com.cemalipek.note_app.presentation.notes.components.NotesGrid
import com.cemalipek.note_app.presentation.notes.components.NotesTopAppBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArchiveScreen(
    onMenuClick: () -> Unit,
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
            ArchivesTopAppBar(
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
                unarchiveSelectedNotes = vm::unarchiveSelectedNotes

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