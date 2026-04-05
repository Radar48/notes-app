package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview

// A simple in-memory storage for notes
object NotesStorage {
    val notes = mutableStateListOf<String>()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    NotesApp()
                }
        }
    }

}

@Composable
fun NotesApp() {
    var showAddNote by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // Add Note Button
        Button(onClick = { showAddNote = true }, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Add Note")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // List of notes
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            itemsIndexed(NotesStorage.notes) { index, note ->
                NoteItem(note = note, onDelete = { NotesStorage.notes.removeAt(index) })
            }
        }
    }

    // Show Add Note Dialog
    if (showAddNote) {
        AddNoteDialog(onAdd = { title, content ->
            NotesStorage.notes.add("$title: $content")
            showAddNote = false
        }, onCancel = { showAddNote = false })
    }
}

@Composable
fun NoteItem(note: String, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(note, modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.width(8.dp))
        Button(onClick = onDelete) { Text("Delete") }
    }
}

@Composable
fun AddNoteDialog(onAdd: (String, String) -> Unit, onCancel: () -> Unit) {
    var title by remember { mutableStateOf(TextFieldValue("")) }
    var content by remember { mutableStateOf(TextFieldValue("")) }

    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text("Add Note") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Content") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onAdd(title.text, content.text) }) {
                Text("Save")
            }
        },
        dismissButton = {
            Button(onClick = onCancel) {
                Text("Cancel")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun NotesAppPreview() {

    NotesApp()

}