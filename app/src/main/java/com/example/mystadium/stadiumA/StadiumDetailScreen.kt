package com.example.mystadium.stadiumA

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.mystadium.database.Stadium
import com.example.mystadium.navigation.INavigationRouter
import androidx.compose.ui.res.stringResource
import com.example.mystadium.R
import java.io.File
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StadiumDetailScreen(
    stadium: Stadium,
    navigation: INavigationRouter,
    onDeleteClick: (Stadium) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stadium.stadiumName) },
                navigationIcon = {
                    IconButton(onClick = { navigation.returnBack() }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { onDeleteClick(stadium) }) {
                        Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.delete))
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    stadium.id?.let { id -> navigation.navigateToEditStadium(id) }
                },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.edit))
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Obrázek stadionu
            stadium.imagePath?.let { path ->
                val file = File(path)
                if (file.exists()) {
                    Image(
                        painter = rememberAsyncImagePainter(file),
                        contentDescription = "",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = stadium.stadiumName,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(12.dp))

                InfoRow(label = stringResource(R.string.home_team), value = stadium.homeTeam)
                InfoRow(label = stringResource(R.string.away_team), value = stadium.awayTeam)

                stadium.visitDate?.let { date ->
                    val formatted = formatDateToEuropean(date)
                    InfoRow(label = stringResource(R.string.visit_date), value = formatted)
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (stadium.note?.isNotBlank() == true) {
                    Text(
                        text = stringResource(R.string.notes),
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = stadium.note,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

// Převod datumu ve formátu YYYY-MM-DD na DD.MM.YYYY
fun formatDateToEuropean(date: String): String {
    return try {
        val parsed = LocalDate.parse(date)
        parsed.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
    } catch (e: Exception) {
        date // fallback
    }
}
