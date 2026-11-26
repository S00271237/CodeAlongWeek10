package com.example.codealongweek10

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class NotesViewModel(
    application: Application
): AndroidViewModel(application) {
    //Step 1 Connect Database
    private val database = NotesDatabase.getDatabase(application)
    private val noteDao = database.noteDao()

    //Step 2 Create StateFlow

    private val _notes = MutableStateFlow<List<Note>>(emptyList())

    //Expose our notes as a read only state flow
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    //Step 3 Load notes on startup
    init {
        loadNotes()
    }

    //Step 4 Read Notes from the Room DB
    private fun loadNotes(){
        viewModelScope.launch {
            val savedNotes = noteDao.getAllNotes()

            // Update StateFlow with saved notes
            _notes.value = savedNotes
        }
    }

    //Step 5 Funtion to add notes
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

            // After Saving retrieve the ntoes so the UI can update
            _notes.value = noteDao.getAllNotes()
        }
    }

}