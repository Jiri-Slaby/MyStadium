package com.example.mystadium.AddEditScreens

import android.app.DatePickerDialog
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mystadium.navigation.INavigationRouter
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import coil.compose.rememberAsyncImagePainter
import com.example.mystadium.R
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddStadiumScreen(
    navigation: INavigationRouter,
    viewModel: AddStadiumViewModel = hiltViewModel()
) {

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    LaunchedEffect(true) {
        viewModel.errorMessage.collect { message ->
            scope.launch {
                snackbarHostState.showSnackbar(message)
            }
        }
    }
    LaunchedEffect(Unit) {
        viewModel.isSaved.collect { saved ->
            if (saved) {
                navigation.returnBack()
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.add_stadium)) },
                navigationIcon = {
                    IconButton(onClick = { navigation.returnBack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack,"")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color.Black,
                    navigationIconContentColor = Color.Black
                )
            )
        }
    ) { innerPadding ->
        AddStadiumScreenContent(
            modifier = Modifier.padding(innerPadding),
            viewModel = viewModel,
            navigation = navigation
        )
    }
}

@Composable
fun AddStadiumScreenContent(
    modifier: Modifier = Modifier,
    viewModel: AddStadiumViewModel = hiltViewModel(),
    navigation: INavigationRouter
) {
    val context = LocalContext.current
    val stadiumName by viewModel.stadiumName.collectAsState()
    val homeTeam by viewModel.homeTeam.collectAsState()
    val awayTeam by viewModel.awayTeam.collectAsState()
    val notes by viewModel.notes.collectAsState()
    val date by viewModel.date.collectAsState()
    val selectedImageUri by viewModel.selectedImageUri.collectAsState()



    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            viewModel.onDateChange(LocalDate.of(year, month + 1, dayOfMonth))
        },
        date.year, date.monthValue - 1, date.dayOfMonth
    )

    val pickImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        viewModel.onImageSelected(uri)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = stadiumName,
            onValueChange = { if (it.length <= 40) viewModel.onStadiumNameChange(it) },
            label = { Text(stringResource(R.string.stadium_name)) },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = homeTeam,
            onValueChange = { if (it.length <= 40) viewModel.onHomeTeamChange(it) },
            label = { Text(stringResource(R.string.home_team)) },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = awayTeam,
            onValueChange = { if (it.length <= 40) viewModel.onAwayTeamChange(it) },
            label = { Text(stringResource(R.string.away_team)) },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedButton(
            onClick = { datePickerDialog.show() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(Icons.Default.EditCalendar, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                stringResource(
                    id = R.string.visit_date,
                    date.format(DateTimeFormatter.ofPattern("EEE, MMM d"))
                )
            )
        }

        Button(
            onClick = { pickImageLauncher.launch("image/*") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C5CE7)),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text(stringResource(R.string.add_photo), color = Color.White)
        }

        selectedImageUri?.let { uri ->
            Spacer(modifier = Modifier.height(8.dp))
            Image(
                painter = rememberAsyncImagePainter(uri),
                contentDescription = stringResource(R.string.selected_image),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }

        OutlinedTextField(
            value = notes,
            onValueChange = { if (it.length <= 500) viewModel.onNotesChange(it) },
            label = { Text(stringResource(R.string.notes)) },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            maxLines = 5
        )

        Button(
            onClick = {
                viewModel.submit(context)
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C5CE7)),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text(stringResource(R.string.save_stadium), color = Color.White)
        }
    }
}
