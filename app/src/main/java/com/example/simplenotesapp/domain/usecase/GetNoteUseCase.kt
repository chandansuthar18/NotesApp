package com.example.simplenotesapp.domain.usecase

import com.example.simplenotesapp.domain.model.Note
import com.example.simplenotesapp.domain.repository.INoteRepository
import kotlinx.coroutines.flow.Flow

class GetNoteUseCase(
    private val repository: INoteRepository
) {
    operator fun invoke(noteId: String): Flow<Note?> {
        return repository.getNote(noteId)
    }
}