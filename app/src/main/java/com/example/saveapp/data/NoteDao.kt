package com.example.saveapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface NoteDao {

    @Query("SELECT * FROM NOTES ")
    fun getAllNotes(): Flow<List<Note>>

    @Insert
    suspend fun insertNote(note:Note)

    @Query("DELETE FROM NOTES WHERE ID =:id")
    suspend fun deleteNote(id:Int)
}