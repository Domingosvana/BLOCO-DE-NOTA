package com.example.blocodenota.Screen

import android.annotation.SuppressLint
import android.app.ProgressDialog.show
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.blocodenota.Model.Note
import com.example.blocodenota.Navigation.NotesNavigationItem
import com.example.blocodenota.ui.theme.Cinzaescuro
import com.example.blocodenota.ui.theme.Fundo
import com.google.firebase.firestore.FirebaseFirestore


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable

fun InsertNotesScreen(navHostController: NavHostController){




    val context = LocalContext.current

    var title = remember { mutableStateOf("") }
    val description = remember { mutableStateOf("") }

    val db  = FirebaseFirestore.getInstance()
    val notesdbr = db.collection("notes")









    Scaffold(
        floatingActionButton = {
            FloatingActionButton(contentColor = Color.White,
                containerColor = Color.Red,
                shape = RoundedCornerShape(corner = CornerSize(180.dp)),
                onClick = {
                    if(title.value.isEmpty() && description.value.isEmpty()){
                        Toast.makeText(context, "enter valid date", Toast.LENGTH_SHORT).show()

                    }
                    else{
                        val id = notesdbr.document().id
                        val notes = Note(
                            id = id,
                            title = title.value,
                            description = description.value

                        )
                        notesdbr.document(id).set(notes).addOnCompleteListener {
                            if (it.isSuccessful){
                                Toast.makeText(context,
                                    "Notes inserted successful",
                                    Toast.LENGTH_SHORT).show()

                                navHostController.popBackStack()

                            }

                            else{
                                Toast.makeText(context,"samething went wrong", Toast.LENGTH_SHORT).show()
                            }

                        }





                    }


                }){











                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = "Localized description")
            }
        }
    ) {InnerPading ->
        Box(
            modifier = Modifier
                .padding(InnerPading)
                .fillMaxSize()
                .background(Fundo)
        ){
            Column(modifier = Modifier.padding(15.dp)) {

                //Title of text and content
                Text(
                    text = "Insert Data", style = TextStyle(fontSize = 32.sp,
                        color=Color.White, fontWeight = FontWeight.Bold)
                )
                Spacer(Modifier.height(15.dp))

                //insert element in the title

                TextField(
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor =Cinzaescuro,
                        unfocusedContainerColor = Cinzaescuro,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor =Color.Transparent,
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White,
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,


                    ),
                    shape = RoundedCornerShape(corner= CornerSize(15.dp)),
                    /*label = {
                        Text(text = "Enter your title", style = TextStyle(fontSize = 18.sp),color=Color.White)
                    }*/
                    textStyle = TextStyle(fontSize = 20.sp),
                    value=title.value , onValueChange = {title.value=it},
                    modifier= Modifier.fillMaxWidth(),


                )
                //insert element in the content

                Spacer(Modifier.height(15.dp))

                TextField(
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor =Cinzaescuro,
                        unfocusedContainerColor = Cinzaescuro,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor =Color.Transparent,
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White,
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,

                        ),
                    shape = RoundedCornerShape(corner= CornerSize(15.dp)),
                    textStyle = TextStyle(fontSize = 17.sp),
                   /* label = {
                        Text(text = "Enter your content", style = TextStyle(fontSize = 18.sp),color=Color.White)
                    }*/
                    value=description.value, onValueChange = {description.value = it},
                    modifier= Modifier.fillMaxWidth()
                        .fillMaxHeight(0.6f)
                )


//bloco-de-not


            }
        }
        
    }
}