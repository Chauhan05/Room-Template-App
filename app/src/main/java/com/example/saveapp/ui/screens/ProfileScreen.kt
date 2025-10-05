package com.example.saveapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.saveapp.data.Note
import com.example.saveapp.ui.viewmodels.NoteViewModel

@Composable
fun ProfileScreen(modifier: Modifier = Modifier, noteViewModel: NoteViewModel) {

    val notesList = noteViewModel.notes.collectAsStateWithLifecycle(emptyList())
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("All Notes", fontSize = 24.sp, modifier = Modifier.padding(vertical = 10.dp))
        Spacer(modifier = Modifier.height(16.dp))

        if (notesList.value.isEmpty()) {
            EmptyListCmp()
        } else {
            NotesList(notesList.value)
        }

    }
}

@Composable
fun EmptyListCmp() {
    Box(
        modifier=Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text("Empty List ")
    }
}

@Composable
fun NotesList(noteList: List<Note>) {

    val listState = rememberLazyListState()
    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxWidth()
    ) {
        items(noteList) { note ->
            NoteItem(note)
        }
    }
}

@Composable
fun NoteItem(note: Note) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(note.title)
        Spacer(modifier = Modifier.height(16.dp))
        Text(note.content)
    }
}

