package com.example.simplenotesapp.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplenotesapp.data.local.database.AppDatabase
import com.example.simplenotesapp.data.local.entity.NoteEntity
import com.example.simplenotesapp.domain.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.*

class NotesViewModel(application: Application) : AndroidViewModel(application) {

    private val noteDao = AppDatabase.getInstance(application).noteDao()

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        loadNotes()
    }

    fun loadNotes() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                noteDao.getAllNotes().collect { noteEntities ->
                    val notesList = noteEntities.map { entity ->
                        Note(
                            id = entity.id,
                            title = entity.title,
                            description = entity.description,
                            timestamp = entity.timestamp
                        )
                    }
                    _notes.value = notesList
                    _isLoading.value = false
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed to load notes: ${e.message}"
                _isLoading.value = false
            }
        }
    }

    fun addNote(title: String, description: String, onSuccess: (String) -> Unit = {}) {
        if (title.isBlank() || description.isBlank()) {
            _errorMessage.value = "Please fill all fields"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val noteId = UUID.randomUUID().toString()
                val noteEntity = NoteEntity(
                    id = noteId,
                    title = title,
                    description = description,
                    timestamp = System.currentTimeMillis()
                )
                noteDao.insert(noteEntity)
                // Note: The Flow will automatically update _notes
                onSuccess(noteId)
            } catch (e: Exception) {
                _errorMessage.value = "Failed to save note: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Get note from memory cache
    fun getNoteById(noteId: String): Note? {
        return _notes.value.find { it.id == noteId }
    }

    fun deleteNote(noteId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                noteDao.deleteById(noteId)
                // Note: The Flow will automatically update _notes
            } catch (e: Exception) {
                _errorMessage.value = "Failed to delete note: ${e.message}"
                _isLoading.value = false
            }
        }
    }

    fun clearErrorMessage() {
        _errorMessage.value = null
    }
}