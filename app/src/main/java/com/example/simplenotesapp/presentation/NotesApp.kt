package com.example.simplenotesapp.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.simplenotesapp.presentation.screen.AddNoteScreen
import com.example.simplenotesapp.presentation.screen.NoteListScreen
import com.example.simplenotesapp.presentation.screen.ViewNoteScreen

@Composable
fun NotesApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "note_list"
    ) {
        composable("note_list") {
            NoteListScreen(navController = navController)
        }

        composable("add_note") {
            AddNoteScreen(navController = navController)
        }

        composable("view_note/{noteId}") { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString("noteId") ?: ""
            ViewNoteScreen(
                navController = navController,
                noteId = noteId
            )
        }
    }
}