package com.cemalipek.note_app.presentation.archive

import androidx.activity.result.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cemalipek.note_app.data.local.NoteEntity
import com.cemalipek.note_app.domain.ArchivedNotesUseCase
import com.cemalipek.note_app.domain.GetArchivesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArchivedViewModel @Inject constructor(
    private val getArchivesUseCase: GetArchivesUseCase,
    private val archivedNotesUseCase: ArchivedNotesUseCase

) : ViewModel() {

    private val _selectedNoteIds = MutableStateFlow<Set<Long>>(emptySet())
    val selectedNoteIds = _selectedNoteIds.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val isSelectionModeActive = _selectedNoteIds.map { it.isNotEmpty() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), false)

    val notes = searchQuery.flatMapLatest { query ->
        getArchivesUseCase(query)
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

    fun unarchiveSelectedNotes() {
        viewModelScope.launch {
            val idsToUnarchive = _selectedNoteIds.value.toList()
            // UseCase'i 'archive = false' parametresiyle çağırıyoruz.
            archivedNotesUseCase(idsToUnarchive, archive = false)
            clearSelection() // İşlem sonrası seçimi temizle
        }
    }

    fun clearSelection() {
        _selectedNoteIds.value = emptySet()
    }






}