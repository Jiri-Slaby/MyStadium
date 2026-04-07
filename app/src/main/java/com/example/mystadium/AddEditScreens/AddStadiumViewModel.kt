package com.example.mystadium.AddEditScreens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mystadium.R
import com.example.mystadium.database.Stadium
import com.example.mystadium.database.StadiumsLocalRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream

@HiltViewModel
class AddStadiumViewModel @Inject constructor(private val repository: StadiumsLocalRepositoryImpl) : ViewModel() {

    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved.asStateFlow()

    private val _errorMessage = MutableSharedFlow<String>()
    val errorMessage = _errorMessage.asSharedFlow()

    var stadiumName = MutableStateFlow("")
        private set

    var homeTeam = MutableStateFlow("")
        private set

    var awayTeam = MutableStateFlow("")
        private set

    var notes = MutableStateFlow("")
        private set

    private val _date = MutableStateFlow(LocalDate.now())
    val date: StateFlow<LocalDate> = _date.asStateFlow()

    private val _selectedImageUri = MutableStateFlow<Uri?>(null)
    val selectedImageUri: StateFlow<Uri?> = _selectedImageUri.asStateFlow()


    fun onStadiumNameChange(value: String) {
        stadiumName.value = value
    }

    fun onHomeTeamChange(value: String) {
        homeTeam.value = value
    }

    fun onAwayTeamChange(value: String) {
        awayTeam.value = value
    }

    fun onNotesChange(value: String) {
        notes.value = value
    }

    fun onDateChange(newDate: LocalDate) {
        _date.value = newDate
    }

    fun onImageSelected(uri: Uri?) {
        _selectedImageUri.value = uri
    }
    //context.getDrawable(R.drawable.stadium_bg_1)

    fun submit(context: Context) {
        viewModelScope.launch {
            if (stadiumName.value.isBlank() ||
                homeTeam.value.isBlank() ||
                awayTeam.value.isBlank()
            ) {
                _errorMessage.emit(context.getString(R.string.error_missing_fields))
                _isSaved.value = false
                return@launch
            }

            val imagePath = selectedImageUri.value?.let { uri ->
                copyImageToInternalStorage(context, uri)
            } ?: savePlaceholderToInternalStorage(context)

            val stadium = Stadium(
                stadiumName = stadiumName.value,
                homeTeam = homeTeam.value,
                awayTeam = awayTeam.value,
                visitDate = date.value.format(DateTimeFormatter.ISO_DATE),
                note = notes.value,
                imagePath = imagePath
            )

            repository.insert(stadium)
            _isSaved.value = true
        }
    }




}

private fun copyImageToInternalStorage(context: Context, uri: Uri): String? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val fileName = "stadium_${System.currentTimeMillis()}.jpg"
        val file = File(context.filesDir, fileName)

        inputStream.use { input ->
            FileOutputStream(file).use { output ->
                input.copyTo(output)
            }
        }

        file.absolutePath
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

private fun savePlaceholderToInternalStorage(context: Context): String? {
    return try {
        val drawable = ContextCompat.getDrawable(context, R.drawable.stadium_bg_1)
        val bitmap = (drawable as BitmapDrawable).bitmap

        val fileName = "placeholder_${System.currentTimeMillis()}.jpg"
        val file = File(context.filesDir, fileName)

        FileOutputStream(file).use { output ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, output)
        }

        file.absolutePath
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

