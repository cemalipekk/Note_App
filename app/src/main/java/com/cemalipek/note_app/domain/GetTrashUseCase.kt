package com.cemalipek.note_app.domain

import com.cemalipek.note_app.data.local.NoteEntity
import com.cemalipek.note_app.data.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetTrashUseCase @Inject constructor(
    private val repository: NoteRepository
) {

    operator fun invoke(query: String): Flow<List<NoteEntity>> {
        return repository.observeTrashNotes().map { notes ->
            if (query.isBlank()){
                notes
            }else{
                notes.filter {
                    it.title.contains(query, ignoreCase = true) || it.content.contains(query, ignoreCase = true)
                }
            }
        }
    }
}