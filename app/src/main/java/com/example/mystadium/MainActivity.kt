package com.example.mystadium

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.example.mystadium.appIntro.OnboardingScreen
import com.example.mystadium.database.AppInitializer
import com.example.mystadium.datastore.IDataStoreRepository
import com.example.mystadium.navigation.Destination
import com.example.mystadium.navigation.NavGraph
import com.example.mystadium.ui.theme.MyStadiumTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var initializer: AppInitializer

    @Inject
    lateinit var dataStore: IDataStoreRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val isFirstLaunch = remember { mutableStateOf<Boolean?>(null) }

            LaunchedEffect(Unit) {
                //dataStore.saveFirstRun(true) // ← smaž nebo zakomentuj pro produkci

                val result = dataStore.isFirstLaunch()
                isFirstLaunch.value = result

                if (result) {
                    initializer.seedDatabaseIfEmpty()
                }
            }

            MyStadiumTheme {
                when (isFirstLaunch.value) {
                    null -> {
                        // Loader
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    true -> {
                        OnboardingScreen(
                            onContinueClick = {
                                lifecycleScope.launch {
                                    dataStore.setFirstLaunchDone()
                                    isFirstLaunch.value = false
                                }
                            }
                        )
                    }

                    false -> {
                        NavGraph(startDestination = Destination.StadiumsListScreen.route)
                    }
                }
            }
        }
    }
}
