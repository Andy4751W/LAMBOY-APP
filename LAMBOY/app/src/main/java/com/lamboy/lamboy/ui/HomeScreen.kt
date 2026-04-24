package com.lamboy.lamboy.ui

import com.lamboy.lamboy.ui.HomeScreen
import com.lamboy.lamboy.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items


@Composable
fun HomeScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            SectionCard(
                title = "COLONIAS",
                description = "Colonias y fragancias tanto para el o ella.",
                imageRes = R.drawable.colonias
            )
        }
        item {
            SectionCard(
                title = "PINES VIRTUALES",
                description = "Netflix, Spotify, Disney+, Star+, Crunchyroll, Prime Video, HBO y más...",
                imageRes = R.drawable.pines_virtuales
            )
        }
        item {
            SectionCard(
                title = "CONSOLAS Y VIDEOJUEGOS",
                description = "Consolas y videojuegos de XBOX, PLAYSTATION y NINTENDO.",
                imageRes = R.drawable.xbox
            )
        }
    }

}

@Composable
fun SectionCard(title: String, description: String, imageRes: Int) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = description, fontSize = 16.sp)

            Spacer(modifier = Modifier.height(12.dp))

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )}}}


