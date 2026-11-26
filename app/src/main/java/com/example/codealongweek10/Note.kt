package com.example.codealongweek10

import androidx.compose.ui.tooling.preview.Preview
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")

data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val text: String,

)
