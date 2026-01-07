package com.cemalipek.note_app.presentation.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cemalipek.note_app.data.local.NoteEntity
import com.cemalipek.note_app.domain.DeleteNotesUseCase
import com.cemalipek.note_app.domain.ArchivedNotesUseCase
import com.cemalipek.note_app.domain.GetNotesUseCase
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
class NotesViewModel @Inject constructor(
    private val getNotesUseCase: GetNotesUseCase,
    private val trashedNotesUseCase: TrashedNotesUseCase,
    private val archivedNotesUseCase: ArchivedNotesUseCase,

) : ViewModel() {

    private val _selectedNoteIds = MutableStateFlow<Set<Long>>(emptySet())
    val selectedNoteIds = _selectedNoteIds.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val isSelectionModeActive = _selectedNoteIds.map { it.isNotEmpty() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), false)

    // --- YENİ ve TEMİZ NOT LİSTESİ AKIŞI ---
    // Arama sorgusu her değiştiğinde, GetNotesUseCase'i yeniden tetikle.
    val notes = searchQuery.flatMapLatest { query ->
        getNotesUseCase(query)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    fun archiveSelectedNotes(){
        viewModelScope.launch {
            val idsToArchive = _selectedNoteIds.value.toList()

            archivedNotesUseCase(idsToArchive, archive = true)

            clearSelection()
        }
    }

    fun trashSelectedNotes(){
        viewModelScope.launch {
            val idsToTrash = _selectedNoteIds.value.toList()

            trashedNotesUseCase(idsToTrash, archive = true)

            clearSelection()
        }

    }
    // --- Geri kalan yardımcı fonksiyonlar ---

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

    fun clearSelection() {
        _selectedNoteIds.value = emptySet()
    }
}