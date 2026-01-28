package com.example.simplenotesapp.domain.usecase

import com.example.simplenotesapp.domain.model.Note
import com.example.simplenotesapp.domain.repository.INoteRepository
import kotlinx.coroutines.flow.Flow

class GetNotesUseCase(
    private val repository: INoteRepository
) {
    operator fun invoke(): Flow<List<Note>> {
        return repository.getAllNotes()
    }
}