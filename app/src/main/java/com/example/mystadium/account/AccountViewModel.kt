package com.example.mystadium.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mystadium.database.Stadium
import com.example.mystadium.database.StadiumsLocalRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(private val repository: StadiumsLocalRepositoryImpl) : ViewModel() {

    // Všechny stadiony jako seznam
    val stadiums: StateFlow<List<Stadium>> = repository.getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Počet všech stadionů
    val stadiumCount: StateFlow<Int> = stadiums
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    // Počet unikátních týmů (domácích i hostů)
    val uniqueTeamsCount: StateFlow<Int> = stadiums
        .map { list ->
            list.flatMap { listOf(it.homeTeam, it.awayTeam) }
                .toSet()
                .size
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    val mostVisitedTeam: StateFlow<String?> = stadiums
        .map { list ->
            list.flatMap { listOf(it.homeTeam, it.awayTeam) }
                .groupingBy { it }
                .eachCount()
                .maxByOrNull { it.value }
                ?.key
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    // Agregace návštěv podle měsíců za posledních 12 měsíců
    val visitsPerMonth: StateFlow<Map<String, Int>> = stadiums
        .map { list ->
            val now = LocalDate.now()
            val startMonth = now.minusMonths(11).withDayOfMonth(1)

            val monthCounts = mutableMapOf<String, Int>()
            for (i in 0..11) {
                val month = startMonth.plusMonths(i.toLong())
                val key = month.format(DateTimeFormatter.ofPattern("yyyy-MM"))
                monthCounts[key] = 0
            }

            list.forEach { stadium ->
                val visitDate = runCatching { LocalDate.parse(stadium.visitDate) }.getOrNull()
                visitDate?.let {
                    val monthKey = it.format(DateTimeFormatter.ofPattern("yyyy-MM"))
                    if (monthCounts.containsKey(monthKey)) {
                        monthCounts[monthKey] = monthCounts[monthKey]!! + 1
                    }
                }
            }

            monthCounts.toSortedMap()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

}
