package com.example.codealongweek10

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// ROOM DATABASE CLASS

@Database (
    entities = [Note::class],
    version = 1,
    exportSchema = false
)

abstract class NotesDatabase : RoomDatabase() {

    abstract fun noteDao(): NoteDao

    //New Database Instance

    companion object {
        // We want a single database through app
        @Volatile
        private var INSTANCE: NotesDatabase? = null

        //Function to return database
        fun getDatabase(context: Context): NotesDatabase {
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    // App context
                    context.applicationContext,
                    // DB class
                    NotesDatabase::class.java,
                    //Db name
                    "notes_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }

}