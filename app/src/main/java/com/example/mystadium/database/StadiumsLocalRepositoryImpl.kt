package com.example.mystadium.database

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.flow.Flow
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject

class StadiumsLocalRepositoryImpl@Inject constructor(private val stadiumsDao: StadiumsDao) : IStadiumLocalRepository {

    override suspend fun insert(stadium: Stadium) {
        return stadiumsDao.insert(stadium)
    }

    override fun getAll(): Flow<List<Stadium>> {
        return stadiumsDao.getAll()
    }

    override fun copyImageToInternalStorage(context: Context, uri: Uri): String? {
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

    override fun getStadiumById(id: Long): Flow<Stadium?> {
        return stadiumsDao.getStadiumById(id)
    }

    override suspend fun delete(stadium: Stadium) {
        stadiumsDao.delete(stadium)
    }


}