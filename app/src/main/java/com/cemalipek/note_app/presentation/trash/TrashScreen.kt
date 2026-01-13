package com.cemalipek.note_app.presentation.trash

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Restore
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
            AppTopBar(
                title = "Çöp Kutusu",
                searchQuery = searchQuery,
                isSearchActive = isSearchActive,
                onSearchQueryChange = vm::onSearchQueryChange,
                onSearchActiveChange = { isActive ->
                    isSearchActive = isActive
                    if (!isActive) {
                        vm.onSearchQueryChange("")
                    }
                },
                searchPlaceholder = "Çöp Kutusunda Ara",
                focusRequester = focusRequester,
                onMenuClick = onMenuClick, // Gelen fonksiyonu TopAppBar'a iletiyoruz
                isSelectionMode = isSelectionMode,
                selectedCount = selectedIds.size,
                onClearSelection = vm::clearSelection,
                selectionActions = listOf(
                    TopBarAction(
                        icon = Icons.Default.Restore,
                        contentDescription = "Geri Yükle",
                        onClick = vm::restoreSelectedNotes,
                    ),
                    TopBarAction(
                        icon = Icons.Default.DeleteForever,
                        contentDescription = "Kalıcı Sil",
                        onClick = vm::deleteSelectionNote,
                    )
                )
            )
        }
    )
            { paddingValues ->

           NotesGrid(
               notes,
               modifier = Modifier.padding(paddingValues),
               selectedIds = selectedIds ,
               onNoteClick = { note ->
                   if (isSelectionMode) {
                       vm.toggleNoteSelection(noteId = note.id)
                   } else {
                       // Not detay sayfasına git
                   }
               },
               onNoteLongClick = { note ->
                   vm.toggleNoteSelection(note.id)
               })
       }
}