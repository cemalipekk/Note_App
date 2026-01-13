package com.cemalipek.note_app.presentation.add_notes

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun AddNoteRoute(
    onBack: () -> Unit,
    vm: AddNoteViewModel = hiltViewModel() // AddNoteViewModel'i burada çağırıyoruz
) {
    // Otomatik kaydetme mantığını buraya da ekleyelim
    DisposableEffect(Unit) {
        onDispose {
            vm.save(onBack) // Ekran kapanırken kaydet
        }
    }

    // Şimdi, yeniden kullanılabilir AddNoteScreen'i doğru parametrelerle çağırabiliriz.
    AddNoteScreen(
        title = vm.title,
        content = vm.content,
        onTitleChange = vm::onTitleChange,
        onContentChange = vm::onContentChange,
        onBack = onBack
    )
}