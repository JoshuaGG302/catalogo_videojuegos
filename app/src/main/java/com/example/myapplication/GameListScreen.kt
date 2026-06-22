package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

object GameRepository {
    fun getGames(): List<Game> {
        val defaultImage = android.R.drawable.ic_menu_compass

        return listOf(
            Game("The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", defaultImage),
            Game("Elden Ring", "PlayStation 5 / Xbox / PC", defaultImage),
            Game("God of War Ragnarök", "PlayStation 5", defaultImage),
            Game("Cyberpunk 2077", "PC / PS5 / Xbox Series X", defaultImage),
            Game("Spider-Man 2", "PlayStation 5", defaultImage),
            Game("Red Dead Redemption 2", "PC / PS4 / Xbox One", defaultImage),
            Game("Final Fantasy VII Rebirth", "PlayStation 5", defaultImage),
            Game("Halo Infinite", "Xbox Series X / PC", defaultImage),
            Game("Minecraft", "Multiplataforma", defaultImage),
            Game("Resident Evil 4 Remake", "PC / PS5 / Xbox", defaultImage)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen() {
    val games = GameRepository.getGames()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Mis Videojuegos",
                        fontWeight = FontWeight.ExtraBold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(games) { game ->
                GameCard(game = game)
            }
        }
    }
}