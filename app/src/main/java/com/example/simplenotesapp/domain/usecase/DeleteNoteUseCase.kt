package com.example.simplenotesapp.domain.usecase

import com.example.simplenotesapp.domain.repository.INoteRepository

class DeleteNoteUseCase(
    private val repository: INoteRepository
) {
    suspend operator fun invoke(noteId: String) {
        repository.deleteNote(noteId)
    }
}