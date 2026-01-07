package com.cemalipek.note_app.domain

import com.cemalipek.note_app.data.repository.NoteRepository
import javax.inject.Inject

class ArchivedNotesUseCase @Inject constructor(
    private val repository: NoteRepository
) {

    suspend operator fun invoke(ids : List<Long>, archive: Boolean){

        if (ids.isEmpty()) return

        repository.archiveNotesByIds(ids, archive)
    }
}