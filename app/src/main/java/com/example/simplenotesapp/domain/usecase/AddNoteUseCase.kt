package com.example.simplenotesapp.domain.usecase

import com.example.simplenotesapp.domain.model.Note
import com.example.simplenotesapp.domain.repository.INoteRepository

class AddNoteUseCase(
    private val repository: INoteRepository
) {
    suspend operator fun invoke(note: Note): String {
        return repository.addNote(note)
    }
}