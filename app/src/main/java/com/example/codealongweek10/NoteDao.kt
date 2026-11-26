package com.example.codealongweek10

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

/*
* DAO - Data Access Object
*
* Defines the function our app uses to communicate with the database
*
* For now only using two operations
*
* 1. Create - Save a note
* 2. Read - Retrieved Saved Notes
* */
@Dao
interface NoteDao {
    @Insert
    suspend fun insert(note: Note)

    @Query("SELECT * FROM notes ORDER BY id DESC")
    suspend fun getAllNotes() : List<Note>
}