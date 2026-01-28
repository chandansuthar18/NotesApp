package com.example.simplenotesapp.data.repository

import com.example.simplenotesapp.data.local.database.NoteDao
import com.example.simplenotesapp.data.local.entity.NoteEntity
import com.example.simplenotesapp.domain.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NoteRepository(private val noteDao: NoteDao) {

    suspend fun insertNote(note: Note) {
        noteDao.insert(note.toEntity())
    }

    suspend fun updateNote(note: Note) {
        noteDao.update(note.toEntity())
    }

    suspend fun deleteNote(noteId: String) {
        noteDao.deleteById(noteId)
    }

    fun getNoteById(noteId: String): Flow<Note?> {
        return noteDao.getNoteById(noteId).map { it?.toNote() }
    }

    fun getAllNotes(): Flow<List<Note>> {
        return noteDao.getAllNotes().map { entities ->
            entities.map { it.toNote() }
        }
    }

    private fun Note.toEntity(): NoteEntity {
        return NoteEntity(
            id = this.id,
            title = this.title,
            description = this.description,
            timestamp = this.timestamp
        )
    }

    private fun NoteEntity.toNote(): Note {
        return Note(
            id = this.id,
            title = this.title,
            description = this.description,
            timestamp = this.timestamp
        )
    }
}