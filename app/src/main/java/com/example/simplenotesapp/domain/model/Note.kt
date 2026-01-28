package com.example.simplenotesapp.domain.model

import java.text.SimpleDateFormat
import java.util.*

data class Note(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val timestamp: Long = System.currentTimeMillis()
) {
    fun getFormattedDate(): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }

    companion object {
        fun generateId(): String = UUID.randomUUID().toString()
    }
}