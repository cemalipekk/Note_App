package com.cemalipek.note_app.presentation.trash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cemalipek.note_app.domain.DeleteNotesUseCase
import com.cemalipek.note_app.domain.GetTrashUseCase
import com.cemalipek.note_app.domain.TrashedNotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TrashedViewModel @Inject constructor(
    private val getTrashUseCase: GetTrashUseCase,
    private val trashNotesUseCase : TrashedNotesUseCase,
    private val deleteNotesUseCase: DeleteNotesUseCase
) : ViewModel() {

    private val _selectedNoteIds = MutableStateFlow<Set<Long>>(emptySet())
    val selectedNoteIds = _selectedNoteIds.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val isSelectionModeActive = _selectedNoteIds.map { it.isNotEmpty()}
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val notes = searchQuery.flatMapLatest { query ->
        getTrashUseCase(query)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun toggleNoteSelection(noteId: Long) {
        val currentSelection = _selectedNoteIds.value.toMutableSet()
        if (noteId in currentSelection) {
            currentSelection.remove(noteId)
        } else {
            currentSelection.add(noteId)
        }
        _selectedNoteIds.value = currentSelection
    }

    fun deleteSelectionNote(){
        viewModelScope.launch {

            val idsToDelete = _selectedNoteIds.value.toList()
            if (idsToDelete.isEmpty()) return@launch

            viewModelScope.launch {

                deleteNotesUseCase(idsToDelete)
                clearSelection()
            }
        }
    }

    fun restoreSelectedNotes() {
        viewModelScope.launch {
            val idsToRestore = _selectedNoteIds.value.toList()
            if (idsToRestore.isEmpty()) return@launch
            // UseCase'i 'archive = false' parametresiyle çağırıyoruz.

            viewModelScope.launch {
                trashNotesUseCase(idsToRestore, archive = false)
                clearSelection() // İşlem sonrası seçimi temizle
            }
        }
    }

    fun clearSelection() {
        _selectedNoteIds.value = emptySet()
    }
}