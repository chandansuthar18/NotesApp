package com.example.simplenotesapp.domain.repository

import com.example.simplenotesapp.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface INoteRepository {
    suspend fun addNote(note: Note): String
    suspend fun updateNote(note: Note)
    suspend fun deleteNote(noteId: String)
    fun getNote(noteId: String): Flow<Note?>
    fun getAllNotes(): Flow<List<Note>>
}