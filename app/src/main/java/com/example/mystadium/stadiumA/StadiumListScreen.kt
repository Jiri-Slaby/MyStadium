package com.example.mystadium.stadiumA

import com.example.mystadium.utils.formatDateEuropean
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.example.mystadium.database.Stadium
import com.example.mystadium.navigation.INavigationRouter
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.mystadium.R
import com.example.mystadium.navigation.Destination
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StadiumListScreen(
    navigation: INavigationRouter,
    navController: NavHostController,
    viewModel: StadiumListViewModel = hiltViewModel()
) {
    val stadiums by viewModel.stadiums.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: ""

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navigation.navigateToAddStadium() }) {
                Icon(Icons.Default.Add, contentDescription = stringResource(id = R.string.add_stadium))
            }
        },
        bottomBar = { StadiumBottomNavigationBar(currentRoute = currentRoute, navigation = navigation) }
    ) { innerPadding ->
        if (stadiums.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.empty),
                    contentDescription = stringResource(id = R.string.no_stadiums),
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .aspectRatio(1f),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(id = R.string.no_stadiums),
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                contentPadding = innerPadding,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(stadiums) { stadium ->
                    StadiumListItem(
                        stadium = stadium,
                        onClick = {
                            stadium.id?.let { id ->
                                navigation.navigateToStadiumDetail(id)
                            }
                        }
                    )
                }
            }
        }
    }
}


@Composable
fun StadiumListItem(
    stadium: Stadium,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(150.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
    ) {
        // Background image
        stadium.imagePath?.let { path ->
            val file = File(path)
            if (file.exists()) {
                Image(
                    painter = rememberAsyncImagePainter(model = file),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )
            }
        }

        // Overlay for readability
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(Color.Black.copy(alpha = 0.4f))
        )

        // Text content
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

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${stadium.homeTeam} vs ${stadium.awayTeam}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = stringResource(id = R.string.visited_on) + ": " + formatDateEuropean(stadium.visitDate),
                style = MaterialTheme.typography.bodySmall,
                color = Color.White
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StadiumBottomNavigationBar(
    currentRoute: String,
    navigation: INavigationRouter
) {
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            selected = currentRoute == Destination.StadiumsListScreen.route,
            onClick = { navigation.navigateToStadiumListScreen() }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
            selected = currentRoute == Destination.SearchScreen.route,
            onClick = { navigation.navigateToSearchScreen() }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.CalendarToday, contentDescription = "Calendar") },
            selected = currentRoute == Destination.CalendarScreen.route,
            onClick = { navigation.navigateToCalendarScreen() }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Account") },
            selected = currentRoute == Destination.AccountScreen.route,
            onClick = { navigation.navigateToAccount() }
        )
    }
}

@Composable
fun StadiumDetailScreenRoute(
    stadiumId: Long,
    navigation: INavigationRouter,
    viewModel: StadiumListViewModel = hiltViewModel()
) {
    val stadium = viewModel.getStadiumById(stadiumId).collectAsState(initial = null).value

    stadium?.let {
        StadiumDetailScreen(
            stadium = it,
            navigation = navigation,
            onDeleteClick = { s ->
                viewModel.deleteStadium(s)
                navigation.returnBack()
            }
        )
    }
}

