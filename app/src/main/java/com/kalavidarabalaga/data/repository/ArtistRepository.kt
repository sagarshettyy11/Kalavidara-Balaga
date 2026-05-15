package com.kalavidarabalaga.data.repository

import com.kalavidarabalaga.data.db.dao.ArtistDao
import com.kalavidarabalaga.data.db.entities.Artist
import kotlinx.coroutines.flow.Flow

class ArtistRepository(private val artistDao: ArtistDao) {

    fun getAllArtists(): Flow<List<Artist>> = artistDao.getAllArtists()

    fun getArtistById(id: Long): Flow<Artist?> = artistDao.getArtistById(id)

    fun searchArtists(
        district: String = "",
        artForm: String = "",
        minGroupSize: Int = 0,
        maxBudget: Int = 0
    ): Flow<List<Artist>> = artistDao.searchArtists(district, artForm, minGroupSize, maxBudget)

    fun searchByKeyword(query: String): Flow<List<Artist>> = artistDao.searchByKeyword(query)

    fun getDistricts(): Flow<List<String>> = artistDao.getDistricts()

    fun getArtForms(): Flow<List<String>> = artistDao.getArtForms()

    suspend fun insertArtist(artist: Artist): Long = artistDao.insertArtist(artist)

    suspend fun updateArtist(artist: Artist) = artistDao.updateArtist(artist)

    suspend fun deleteArtist(artist: Artist) = artistDao.deleteArtist(artist)

    suspend fun incrementBookingCount(artistId: Long) = artistDao.incrementBookingCount(artistId)
}
