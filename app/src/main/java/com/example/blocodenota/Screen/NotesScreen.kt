package com.example.blocodenota.Screen

import android.annotation.SuppressLint
import android.app.AlertDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.PopupProperties
import androidx.navigation.NavHostController
import com.example.blocodenota.Model.Note
import com.example.blocodenota.Navigation.NotesNavigationItem
import com.example.blocodenota.ui.theme.Cinzaescuro
import com.example.blocodenota.ui.theme.Fundo
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.FirebaseFirestore

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun NotesScreen(navHostController: NavHostController) {
    val db = FirebaseFirestore.getInstance()
    val notesdbr = db.collection("notes")
    val noteList = remember { mutableStateListOf<Note>() }
    val datavalues = remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        notesdbr.addSnapshotListener { value, error ->
            if (error == null) {
                val data = value?.toObjects(Note::class.java)
                noteList.clear()
                if (data != null) {
                    noteList.addAll(data)
                }
                datavalues.value = true
            } else {
                datavalues.value = false
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                contentColor = Color.White,
                containerColor = Color.Red,
                shape = RoundedCornerShape(CornerSize(180.dp)),
                onClick = {
                    navHostController.navigate(NotesNavigationItem.InsertNotesScreen.route)
                }
            ) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Add note")
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Fundo)
        ) {
            Column(modifier = Modifier.padding(15.dp)) {
                Text(
                    text = "Create Notes \nCRUD",
                    style = TextStyle(
                        fontSize = 32.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                )

                if (datavalues.value) {
                    LazyColumn {
                        items(noteList) { note ->
                            ListItems(note, notesdbr)
                        }
                    }
                } else {
                    Box(modifier = Modifier.fillMaxSize()) {
                        CircularProgressIndicator(
                            modifier = Modifier
                                .size(25.dp)
                                .align(Alignment.Center)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ListItems(notes: Note, notesdbr: CollectionReference) {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    var showUpdateDialog by remember { mutableStateOf(false) }

    // Estados para edição
    var updatedTitle by remember { mutableStateOf(notes.title) }
    var updatedDescription by remember { mutableStateOf(notes.description) }

    // Diálogo de atualização
    if (showUpdateDialog) {
        AlertDialog(
            onDismissRequest = { showUpdateDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    val updatedNote = mapOf(
                        "title" to updatedTitle,
                        "description" to updatedDescription
                    )
                    notesdbr.document(notes.id).update(updatedNote)
                    showUpdateDialog = false
                }) {
                    Text("Salve")
                }
            },
            dismissButton = {
                TextButton(onClick = { showUpdateDialog = false }) {
                    Text("Cancel")
                }
            },
            title = { Text("Update Nota") },
            text = {
                Column {
                    OutlinedTextField(
                        value = updatedTitle,
                        onValueChange = { updatedTitle = it },
                        label = { Text("Title") }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = updatedDescription,
                        onValueChange = { updatedDescription = it },
                        label = { Text("Description") }
                    )
                }
            }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .clip(RoundedCornerShape(CornerSize(20.dp)))
            .background(Cinzaescuro)
    ) {
        DropdownMenu(
            modifier = Modifier.background(Cinzaescuro),
            properties = PopupProperties(clippingEnabled = true),
            offset = DpOffset(x = (-40).dp, y = 0.dp),
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text("update", style = TextStyle(color = Color.White)) },
                onClick = {
                    expanded = false
                    showUpdateDialog = true
                }
            )
            DropdownMenuItem(
                text = { Text("delete", style = TextStyle(color = Color.White)) },
                onClick = {
                    expanded = false
                    val alertDialog = AlertDialog.Builder(context)
                        .setMessage("Are you sure you want to delete this note?")
                        .setPositiveButton("Yes") { dialog, _ ->
                            notesdbr.document(notes.id).delete()
                            dialog.dismiss()
                        }
                        .setNegativeButton("No") { dialog, _ ->
                            dialog.dismiss()
                        }
                        .create()
                    alertDialog.show()
                }
            )
        }

        Icon(
            imageVector = Icons.Default.MoreVert,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(10.dp)
                .clickable { expanded = true }
        )

        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = notes.title,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontSize = 20.sp
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = notes.description,
                color = Color.LightGray,
                fontSize = 16.sp
            )
        }
    }
}
