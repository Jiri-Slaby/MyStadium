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
import java.io.File
import java.io.FileOutputStream
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class EditStadiumViewModel @Inject constructor(
    private val repository: StadiumsLocalRepositoryImpl
) : ViewModel() {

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

    var editingStadiumId: Long? = null
        private set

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

    fun loadStadium(stadium: Stadium) {
        stadiumName.value = stadium.stadiumName
        homeTeam.value = stadium.homeTeam
        awayTeam.value = stadium.awayTeam
        notes.value = stadium.note
        _date.value = LocalDate.parse(stadium.visitDate)
        _selectedImageUri.value = stadium.imagePath?.let { Uri.fromFile(File(it)) }
        editingStadiumId = stadium.id
    }

    fun getStadiumById(id: Long) = repository.getStadiumById(id)

    fun submit(context: Context, onSaved: () -> Unit = {}) {
        viewModelScope.launch {
            if (stadiumName.value.isBlank() ||
                homeTeam.value.isBlank() ||
                awayTeam.value.isBlank()
            ) {
                _errorMessage.emit(context.getString(R.string.error_missing_fields))
                return@launch
            }

            val imagePath = if (selectedImageUri.value?.scheme == "content") {
                selectedImageUri.value?.let { uri -> copyImageToInternalStorage(context, uri) }
            } else {
                selectedImageUri.value?.path
            } ?: copyPlaceholderToInternalStorage(context)

            val stadium = Stadium(
                stadiumName = stadiumName.value,
                homeTeam = homeTeam.value,
                awayTeam = awayTeam.value,
                visitDate = date.value.format(DateTimeFormatter.ISO_DATE),
                note = notes.value,
                imagePath = imagePath
            ).also {
                it.id = editingStadiumId
            }

            repository.insert(stadium)
            onSaved()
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
    private fun copyPlaceholderToInternalStorage(context: Context): String? {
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

}

