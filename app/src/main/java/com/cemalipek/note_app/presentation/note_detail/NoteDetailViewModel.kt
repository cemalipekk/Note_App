package com.cemalipek.note_app.presentation.note_detail


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cemalipek.note_app.data.local.NoteEntity
import com.cemalipek.note_app.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteDetailViewModel @Inject constructor(
    private val repository: NoteRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    var title by mutableStateOf("")
        private set
    var content by mutableStateOf("")
        private set

    private var currentNoteId: Long? = null

    private var originalCreatedAt: Long = System.currentTimeMillis()
    private var isArchived by mutableStateOf(false)
    private var isDeleted by mutableStateOf(false)

    init {
        // Navigasyondan gelen 'noteId' argümanını al
        savedStateHandle.get<Long>("noteId")?.let { noteId ->
            // Eğer noteId -1 değilse (yani gerçek bir not ise), notu yükle
            if (noteId != -1L) {
                viewModelScope.launch {
                    repository.getNoteById(noteId)?.also { note ->
                        currentNoteId = note.id
                        title = note.title
                        content = note.content

                        originalCreatedAt = note.createdAt
                        isArchived = note.isArchived


                    }
                }
            }
        }
    }
    fun onTitleChange(newTitle: String) {
        title = newTitle
    }

    fun onContentChange(newContent: String) {
        content = newContent
    }

    // Güncelleme veya Ekleme işlemini yapan fonksiyon
    fun saveNote() {
        // Eğer başlık ve içerik boşsa, hiçbir şey yapma
        if (title.isBlank() && content.isBlank()) {
            return
        }

        viewModelScope.launch {
            val noteToSave = NoteEntity(
                id = currentNoteId ?: 0L,
                title = title.trim(),
                content = content.trim(),
                // --- GÜNCELLENMİŞ ALANLAR ---
                createdAt = if (currentNoteId == null) System.currentTimeMillis() else originalCreatedAt, // Yeni notsa yeni tarih, değilse orijinal tarihi koru
                isArchived = isArchived, // Hafızadaki değeri kullan
                // Hafızadaki değeri kullan
                // ---------------------------
            )
            repository.upsertNote(noteToSave)
        }
    }
}

