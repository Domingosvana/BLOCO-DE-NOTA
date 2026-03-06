package com.example.blocodenota.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.blocodenot.R
import com.example.blocodenota.Navigation.NotesNavigationItem

import com.example.blocodenota.ui.theme.Fundo
import kotlinx.coroutines.delay

@Composable
fun SimplesScreen(navController: NavHostController) {
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(color = Fundo)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logotipo),
                contentDescription = "Logotipo",
                modifier = Modifier
                    .size(150.dp)
                    .align(Alignment.Center)
            )
        }

        // LaunchedEffect dentro do Scaffold
        LaunchedEffect(Unit) {
            delay(2500)
            navController.navigate(NotesNavigationItem.HomeScreen.route) {
                popUpTo(NotesNavigationItem.SimplesScreen.route) { inclusive = true } // Remove a tela de splash do backstack
            }
        }
    }
}