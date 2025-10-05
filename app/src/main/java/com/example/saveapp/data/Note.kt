package com.example.saveapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey


// create an entity

@Entity(tableName = "notes")
data  class Note(
    @PrimaryKey(autoGenerate = true)
    val id:Int=0,
    val title:String,
    val content:String
)