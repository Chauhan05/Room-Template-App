package com.example.saveapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.saveapp.ui.screens.HomeScreen
import com.example.saveapp.ui.screens.ProfileScreen
import com.example.saveapp.ui.viewmodels.NoteViewModel

@Composable
fun AppNavHost(modifier: Modifier = Modifier, bottomNavController: NavHostController) {

    val noteViewModel= hiltViewModel<NoteViewModel>()
    NavHost(
        navController = bottomNavController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        bottomNavItems.forEach { screen ->
            composable(screen.route) {
                when (screen) {
                    Screen.Home -> HomeScreen(noteViewModel=noteViewModel)
                    Screen.Profile -> ProfileScreen(noteViewModel = noteViewModel)
                }
            }

        }
    }


}