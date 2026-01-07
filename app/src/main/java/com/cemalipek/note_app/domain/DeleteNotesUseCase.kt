package com.cemalipek.note_app.domain

import com.cemalipek.note_app.data.repository.NoteRepository
import javax.inject.Inject
/*
2. DeleteNotesUseCase.kt Bu Use Case,
seçili notları silme işini yapacak.
domain/use_case paketi içinde DeleteNotesUseCase.kt adında yeni
bir dosya oluşturun:
 */

class DeleteNotesUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(ids: List<Long>) {
        // Gelecekte buraya iş mantığı ekleyebilirsiniz.
        // Örneğin: Silinecek not sayısı 0 ise hata fırlat.
        if (ids.isEmpty()) {
            return // Boş listeyle repository'yi yorma.
        }
        repository.deleteNotesByIds(ids)
    }
}