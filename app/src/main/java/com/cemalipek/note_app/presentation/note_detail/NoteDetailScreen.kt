package com.cemalipek.note_app.presentation.note_detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.cemalipek.note_app.presentation.add_notes.AddNoteScreen

@Composable
fun NoteDetailScreen(
    onBack: () -> Unit,
    vm: NoteDetailViewModel = hiltViewModel()
) {
    // Otomatik kaydetme için DisposableEffect
    DisposableEffect(key1 = Unit) {
        onDispose {
            vm.saveNote()
        }
    }

    AddNoteScreen(
        title = vm.title,
        content = vm.content,
        onTitleChange = vm::onTitleChange,
        onContentChange = vm::onContentChange,
        onBack = onBack,
    )

}

