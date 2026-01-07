package com.cemalipek.note_app.presentation.add_notes

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cemalipek.note_app.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddNoteViewModel @Inject constructor(
    private val repo : NoteRepository
) : ViewModel() {

    var title by mutableStateOf("")
        private set

    var content by mutableStateOf("")
        private set

    fun onTitleChange(v: String) { title = v}
    fun onContentChange(v: String){content = v}

    fun save(onDone: () -> Unit) {
        val t = title.trim()
        if (t.isBlank()) return

        viewModelScope.launch {
            repo.addNote(t, content.trim())
            onDone() // ekleme bitti -> geri dön
        }
    }
}