package com.example.blocodenota.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.blocodenota.Screen.InsertNotesScreen
import com.example.blocodenota.Screen.NotesScreen
import com.example.blocodenota.Screen.SimplesScreen

@Composable
fun NoteNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "SimplesScreen" // Corrigido o nome da rota
    ) {
        composable(NotesNavigationItem.SimplesScreen.route) {
            SimplesScreen(navController) // Passando o mesmo navController
        }
        composable(NotesNavigationItem.HomeScreen.route) {
            NotesScreen(navController)
        }
        composable(NotesNavigationItem.InsertNotesScreen.route) {
            InsertNotesScreen(navController)



        }
    }
}























