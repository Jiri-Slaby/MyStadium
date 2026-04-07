package com.example.mystadium.account


import android.graphics.Typeface
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.mystadium.R
import com.example.mystadium.stadiumA.StadiumBottomNavigationBar
import com.example.mystadium.navigation.INavigationRouter
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.ValueFormatter
import com.github.mikephil.charting.utils.ColorTemplate
import java.time.LocalDate
import java.time.format.DateTimeFormatter



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(navigation: INavigationRouter, navController: NavHostController) {

    val viewModel: AccountViewModel = hiltViewModel()
    val count by viewModel.stadiumCount.collectAsState()
    val teams by viewModel.uniqueTeamsCount.collectAsState()
    val topTeam by viewModel.mostVisitedTeam.collectAsState()
    val visitsPerMonth by viewModel.visitsPerMonth.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: ""
    val context = LocalContext.current
    val appVersion = try {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "N/A"
    } catch (e: Exception) {
        "N/A"
    }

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
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = stringResource(R.string.profile),
                modifier = Modifier.size(100.dp)
            )
            Button(
                onClick = { navigation.navigateToQuiz() },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(25.dp)
            ) {
                Text(text = stringResource(R.string.play_quiz))
            }
            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(text = stringResource(R.string.statistics), style = MaterialTheme.typography.titleLarge)
                Text(text = stringResource(R.string.number_of_stadiums, count))
                Text(text = stringResource(R.string.number_of_teams, teams))
                Text(text = stringResource(R.string.most_visited_team, topTeam ?: "–"))
            }


            Spacer(modifier = Modifier.height(8.dp))

            Text(text = stringResource(R.string.stadium_visits_last_12_months), style = MaterialTheme.typography.titleMedium)

            VisitsLast6MonthsBarChart(visitsPerMonth = visitsPerMonth)


            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = stringResource(R.string.app_version, appVersion),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun VisitsLast6MonthsBarChart(visitsPerMonth: Map<String, Int>) {
    // Výpočet posledních 6 měsíců ve formátu "yyyy-MM"
    val now = LocalDate.now()
    val startMonth = now.minusMonths(5).withDayOfMonth(1)

    val last6Months = (0..5).map { i ->
        val month = startMonth.plusMonths(i.toLong())
        month.format(DateTimeFormatter.ofPattern("yyyy-MM"))
    }

    // Připravíme data pro graf - BarEntry(xIndex, value)
    val entries = last6Months.mapIndexed { index, monthKey ->
        BarEntry(index.toFloat(), visitsPerMonth[monthKey]?.toFloat() ?: 0f)
    }

    // Popisky osy X - zkrácené názvy měsíců
    val labels = last6Months.map { monthKey ->
        val date = LocalDate.parse("$monthKey-01")
        date.month.getDisplayName(java.time.format.TextStyle.SHORT, java.util.Locale.getDefault())
    }

    // AndroidView k zobrazení MPAndroidChart
    AndroidView(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp),
        factory = { context ->
            BarChart(context).apply {
                description.isEnabled = false
                setDrawGridBackground(false)
                setFitBars(true) // Sloupce přesně do osy X
                axisRight.isEnabled = false

                xAxis.apply {
                    position = XAxis.XAxisPosition.BOTTOM
                    granularity = 1f
                    setDrawGridLines(false)
                    textSize = 14f                  // zvětšený text na ose X
                    typeface = Typeface.DEFAULT_BOLD // tučný text na ose X
                    valueFormatter = object : ValueFormatter() {
                        override fun getFormattedValue(value: Float): String {
                            val i = value.toInt()
                            return if (i >= 0 && i < labels.size) labels[i] else ""
                        }
                    }
                }

                axisLeft.apply {
                    axisMinimum = 0f
                    granularity = 1f
                    setDrawGridLines(true)
                    textSize = 14f                 // zvětšený text na ose Y
                    typeface = Typeface.DEFAULT_BOLD // tučný text na ose Y
                    valueFormatter = object : ValueFormatter() {
                        override fun getFormattedValue(value: Float): String {
                            // Zobrazujeme jen celá čísla
                            return if (value % 1f == 0f) value.toInt().toString() else ""
                        }
                    }
                }

                legend.isEnabled = false
                animateY(1000)
            }
        },
        update = { chart ->
            val dataSet = BarDataSet(entries, "Visits").apply {
                color = ColorTemplate.COLORFUL_COLORS[0]
                valueTextColor = android.graphics.Color.BLACK
                valueTextSize = 16f                  // Větší velikost textu
                valueTypeface = Typeface.DEFAULT_BOLD // Tučný text
                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        return value.toInt().toString() // Zobrazí celé číslo bez desetinných míst
                    }
                }
            }

            chart.data = BarData(dataSet)
            chart.invalidate()
        }
    )
}