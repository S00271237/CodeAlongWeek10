package com.example.codealongweek10

import android.widget.Button
import android.widget.Space
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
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
    onSaveNote: (String) -> Unit

){

    //Text Field state. Use remember Savable Here

    var noteText by rememberSaveable() {
        mutableStateOf("")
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
        Row {
            OutlinedTextField(
                value = noteText,
                onValueChange = {
                    noteText = it
                },
                label = {
                    Text("New Note")
                },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))

            //Save Button
            Button(
                onClick = {
                    onSaveNote(noteText)
                    noteText = ""
                },
                enabled = noteText.isNotBlank()
            ) {
                Text("Save")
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
                {
                    note ->
                    Text(
                        text = note.text,
                        modifier = Modifier.padding(
                            vertical = 10.dp
                        )
                    )
                }
            }
        }
    }
}