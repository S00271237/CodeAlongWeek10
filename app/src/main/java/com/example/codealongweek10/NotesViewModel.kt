package com.example.codealongweek10

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch


//USed ti convert Flow into StateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class NotesViewModel(
    application: Application
): AndroidViewModel(application) {
    //Step 1 Connect Database
    private val database = NotesDatabase.getDatabase(application)
    private val noteDao = database.noteDao()

// Step 2: Create stateFlow
    val notes: StateFlow<List<Note>> =
        noteDao.getAllNotes().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )


    //Step 3: Funtion to add notes
    fun addNote(text: String){
        //Remove spaces from start or end
        val cleantext = text.trim()

        //Dont save empty notes
        if (cleantext.isEmpty()) return

        //start a corutine assoiciated with the ViewModel

        viewModelScope.launch {
            //Create a new note Object
            val newNote = Note(text = cleantext)

            //call DAO to insert new note into the DB
            noteDao.insert(newNote)

        }
    }

}