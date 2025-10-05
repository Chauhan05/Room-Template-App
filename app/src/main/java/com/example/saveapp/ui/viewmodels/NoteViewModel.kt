package com.example.saveapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saveapp.data.Note
import com.example.saveapp.data.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class NoteViewModel
@Inject constructor(
    private val repo: NoteRepository
) : ViewModel() {

    private val _noteUi = MutableStateFlow(Note(title = "", content = ""))
    val noteUi = _noteUi.asStateFlow()


    fun updateTitle(newValue: String) {
        _noteUi.update {
            it.copy(title = newValue)
        }
    }

    fun updateContent(newValue: String) {
        _noteUi.update {
            it.copy(content = newValue)
        }
    }


    val notes = repo.notes

    fun addNote() {
        viewModelScope.launch {
            repo.insertNote(Note(title = _noteUi.value.title, content = _noteUi.value.content))
        }
        _noteUi.value = Note(title = "", content = "")
    }

    fun deleteNote(id: Int) {
        viewModelScope.launch {
            repo.deleteNote(id)
        }
    }

}