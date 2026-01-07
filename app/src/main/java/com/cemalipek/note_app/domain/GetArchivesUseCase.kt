package com.cemalipek.note_app.domain

import androidx.room.Query
import com.cemalipek.note_app.data.local.NoteEntity
import com.cemalipek.note_app.data.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetArchivesUseCase @Inject constructor(
    private val repository: NoteRepository
) {

    operator fun invoke(query: String): Flow<List<NoteEntity>>{
        return repository.observeArchivedNotes().map { notes ->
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