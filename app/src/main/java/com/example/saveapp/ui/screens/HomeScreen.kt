package com.example.saveapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.saveapp.ui.components.OutlinedTextFieldCmp
import com.example.saveapp.ui.viewmodels.NoteViewModel

@Composable
fun HomeScreen(modifier: Modifier = Modifier, noteViewModel: NoteViewModel) {

    val uiState = noteViewModel.noteUi.collectAsStateWithLifecycle()
    val context= LocalContext.current
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Add a Note", fontSize = 24.sp, modifier = Modifier.padding(vertical = 10.dp))
        OutlinedTextFieldCmp(
            label = "Enter Title",
            value = uiState.value.title
        ) {
            noteViewModel.updateTitle(it)
        }
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextFieldCmp(
            label = "Enter content",
            value = uiState.value.content
        ) {
            noteViewModel.updateContent(it)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if(noteViewModel.noteUi.value.title.isNotBlank() && noteViewModel.noteUi.value.content.isNotBlank()){
                    noteViewModel.addNote()
                }else{
                    Toast.makeText(context, "Please Enter all the details", Toast.LENGTH_SHORT).show()
                }
            }
        ) {
            Text("Add")
        }
    }
}



