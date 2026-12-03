package com.example.codealongweek10

import android.widget.Button
import android.widget.Space
import androidx.collection.emptyLongSet
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.unit.dp
import org.w3c.dom.Text
import java.nio.file.WatchEvent


/*
* Notes Screen. This si the View part of our MVVM
* */

@Composable
fun NotesScreen(
    //List of notes from view model
    notes: List<Note>,

    // A callback that receives a String
    onSaveNote: (String) -> Unit,
    onUpdateNote: (Note) -> Unit,
    onDeleteNote: (Note) -> Unit

){

    //Text Field state. Use remember Savable Here

    var noteText by rememberSaveable() {
        mutableStateOf("")
    }

    // Store the ID of the note to be edited
    var editingId by rememberSaveable() {
        mutableStateOf<Int?>(null)
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        //Display the Screen title
        Text(
            text = "Notes",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.height(16.dp))

        //Show Text Fields and Save button
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = noteText,
                onValueChange = {
                    noteText = it
                },
                label = {
                    Text(
                        if(editingId == null) "New Note"
                    else "Edit Note"
                    )
                },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))

            //Save Button
            Button(
                onClick = {
                    // Check whether we are editing a note
                    val id = editingId

                    if (id == null){
                        //Create
                        // No Existing Note selected
                        // Save a new note
                        onSaveNote(noteText)
                    }
                    else{
                        //Updating
                        //Create a note using existing ID abd tge new text

                        val updateNote = Note(
                            id = id,
                            text = noteText
                        )

                        //Pass the updated note to the viewModel
                        onUpdateNote(updateNote)
                    }
                    // Clear text field after saving
                    noteText = ""
                    // Return to creating new notes
                    editingId = null
                },
                enabled = noteText.isNotBlank()
            ) {
                Text(
                    if (editingId == null) "Save"
                    else "Update"
                )
            }
        }

        //Step 2 Cancel editing
        //Only Display this button when edditing Note
        if (editingId != null){
            TextButton(
                onClick = {
                    // Clear the text
                    noteText = ""
                    //Stop editing
                    editingId = null
                }
            ) {
                Text("Cancel Edit")

            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Saved Notes",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn() {
            items(
                items = notes,
                key = {note -> note.id}
            )
            { note ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = note.text,
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 10.dp)
                    )
                    TextButton(
                        onClick = {
                            editingId = note.id

                            noteText = note.text
                        }
                    ) {
                        Text("Edit")
                    }
                    //Delete Button
                    TextButton(
                        onClick = {
                            onDeleteNote(note)

                            // if editing cancel it
                            if(editingId == note.id){
                                editingId = null
                                noteText = ""
                            }
                        }
                    ) {

                        Text("Delete")
                    }
                }

                HorizontalDivider()
            }
        }
    }
}