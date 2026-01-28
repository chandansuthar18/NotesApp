package com.example.simplenotesapp.data.mapper

import com.example.simplenotesapp.data.local.entity.NoteEntity
import com.example.simplenotesapp.domain.model.Note

object NoteMapper {
    fun toEntity(note: Note): NoteEntity {
        return NoteEntity(
            id = note.id,
            title = note.title,
            description = note.description,
            timestamp = note.timestamp
        )
    }

    fun toDomain(entity: NoteEntity): Note {
        return Note(
            id = entity.id,
            title = entity.title,
            description = entity.description,
            timestamp = entity.timestamp
        )
    }

    fun toDomainList(entities: List<NoteEntity>): List<Note> {
        return entities.map { toDomain(it) }
    }
}