package com.example.mystadium.stadiumA

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.mystadium.R
import com.example.mystadium.database.SearchableStadium
import com.example.mystadium.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StadiumSearchScreen(
    navigation: INavigationRouter,
    navController: NavHostController,
    viewModel: SearchableStadiumsViewModel = hiltViewModel()
) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route ?: ""
    val query by viewModel.searchQuery.collectAsState()
    val stadiums by viewModel.filteredStadiums.collectAsState()

    Scaffold(
        bottomBar = {
            StadiumBottomNavigationBar(currentRoute = currentRoute, navigation = navigation)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hledání
            OutlinedTextField(
                value = query,
                onValueChange = viewModel::onSearchQueryChange,
                label = { Text(stringResource(R.string.search_stadium)) },
                modifier = Modifier.fillMaxWidth()
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(stadiums) { stadium ->
                    SearchableStadiumItem(
                        stadium = stadium,
                        onLikeClick = { viewModel.toggleLike(it) }
                    )
                }
            }
        }
    }
}

@Composable
fun SearchableStadiumItem(
    stadium: SearchableStadium,
    onLikeClick: (SearchableStadium) -> Unit,
    modifier: Modifier = Modifier
) {
    val images = listOf(
        R.drawable.stadium_bg_1,
        R.drawable.stadium_bg_2,
        R.drawable.stadium_bg_3,
        R.drawable.stadium_bg_4,
        R.drawable.stadium_bg_5
    )
    val imageRes = remember(stadium.id) {
        images[(stadium.id % images.size).toInt()]
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(150.dp)
            .clickable { onLikeClick(stadium) },
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background image
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )

            // Dark overlay
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(Color.Black.copy(alpha = 0.4f))
            )

            // Stadium info (top-aligned)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    text = stadium.stadiumName,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )
                Text(
                    text = stringResource(
                        R.string.stadium_location_capacity,
                        stadium.location,
                        stadium.capacity
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White
                )
            }

            // Like icon
            IconButton(
                onClick = { onLikeClick(stadium) },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = stringResource(R.string.like),
                    tint = if (stadium.liked) Color.Red else Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}