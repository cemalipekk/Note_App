package com.cemalipek.note_app.data.repository


import android.provider.ContactsContract.CommonDataKinds.Note
import com.cemalipek.note_app.data.local.NoteDao
import com.cemalipek.note_app.data.local.NoteEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import kotlin.collections.map
import kotlin.collections.toTypedArray

class NoteRepository @Inject constructor(
    private val dao : NoteDao
) {

    suspend fun addNote(title: String, content: String){
        dao.upsert(NoteEntity(title = title, content = content))
    }

    suspend fun deleteNotesByIds(ids: List<Long>) = dao.deleteNotesByIds(ids)

    // NotesScreen için bu fonksiyonu kullanacağız.
    fun observeActiveNotes() : Flow<List<NoteEntity>> = dao.observeActiveNotes()

    // ArchiveScreen için bu fonksiyonu kullanacağız.
    fun observeArchivedNotes() : Flow<List<NoteEntity>> = dao.observeArchivedNotes()

    //TrashScreen için bu fonksiyonu kullanacağız.
    fun observeTrashNotes() : Flow<List<NoteEntity>> = dao.observeTrashNotes()

    // YENİ: DAO'daki fonksiyonu çağıran repository fonksiyonu.
    suspend fun getNoteById(id: Long): NoteEntity? {
        return dao.getNoteById(id)
    }

    // Not: `addNote` fonksiyonunuzu `upsertNote` olarak yeniden adlandırabiliriz.
    // Bu, hem ekleme hem de güncelleme yaptığını daha net belirtir.
    suspend fun upsertNote(note: NoteEntity) {
        dao.upsert(note)
    }

    suspend fun archiveNotesByIds(ids: List<Long>, archive: Boolean){

        // 1. Güncellenecek notların mevcut hallerini veritabanından al.
        val notesToUpdate = dao.getNotesByIds(ids)
        // 2. Her bir notun kopyasını oluşturup 'isArchived' durumunu güncelle.
        val updatedNotes = notesToUpdate.map { note ->
            note.copy(isArchived = archive)
        }
        // 3.Güncellenmiş notları toplu olarak veritabanına geri yaz (upsert).
        // DAO'daki upsert fonksiyonunun vararg kabul ettiğinden emin ol.
        dao.upsert(*updatedNotes.toTypedArray())
    }

    suspend fun deleteNotesByIds(ids: List<Long>, archive: Boolean){

        val deleteNotesToUpdate = dao.getNotesByIds(ids)

        val updateNotes = deleteNotesToUpdate.map { note ->
            note.copy(isArchived = archive)
        }
        dao.upsert(*updateNotes.toTypedArray())

    }




}