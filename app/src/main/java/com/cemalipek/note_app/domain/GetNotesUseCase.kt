package com.cemalipek.note_app.domain

import com.cemalipek.note_app.data.repository.NoteRepository
import com.cemalipek.note_app.data.local.NoteEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.text.contains

/*
Şimdi ViewModel'inizdeki
her bir eylem için bir Use Case sınıfı oluşturalım.
1. GetNotesUseCase.kt Bu Use Case, notları getirme ve arama
mantığını içerecek
 */


class GetNotesUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    // 'invoke' operatörü, bu sınıfı bir fonksiyon gibi çağırmamızı sağlar.
    // Örn: getNotesUseCase(searchQuery)
    operator fun invoke(
        query: String,
    ): Flow<List<NoteEntity>> {
        return repository.observeActiveNotes().map { notes ->
            if (query.isBlank()) {
                notes
            } else {
                notes.filter {
                    it.title.contains(query, ignoreCase = true) ||
                            it.content.contains(query, ignoreCase = true)
                }
            }
        }
    }
    }
