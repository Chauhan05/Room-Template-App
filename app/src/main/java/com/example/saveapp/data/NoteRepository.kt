package com.example.saveapp.data

import javax.inject.Inject


class NoteRepository @Inject constructor(private val dao: NoteDao){


    val notes=dao.getAllNotes()


    suspend fun insertNote(note:Note)=dao.insertNote(note)

    suspend fun deleteNote(id:Int)=dao.deleteNote(id)


}