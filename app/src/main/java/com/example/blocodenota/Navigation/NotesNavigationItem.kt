package com.example.blocodenota.Navigation



sealed class NotesNavigationItem(val route: String) {
    object SimplesScreen : NotesNavigationItem(route = "SimplesScreen")
    object HomeScreen : NotesNavigationItem(route = "home")
    object InsertNotesScreen : NotesNavigationItem(route = "InsertNotesScreen")
}



//sealed class NotesNavigationItem(val route: String) {
//    object SimplesScreen: NotesNavigationItem(route = "SimplesScreen")
//    object HomeScreen: NotesNavigationItem(route = "home")
//    object InsertNotesScreen: NotesNavigationItem(route = "InsertNotesScreen")
//
//
//}