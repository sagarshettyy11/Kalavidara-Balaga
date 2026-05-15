package com.kalavidarabalaga.data.db.dao

import androidx.room.*
import com.kalavidarabalaga.data.db.entities.Artist
import kotlinx.coroutines.flow.Flow

@Dao
interface ArtistDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArtist(artist: Artist): Long

    @Update
    suspend fun updateArtist(artist: Artist)

    @Delete
    suspend fun deleteArtist(artist: Artist)

    @Query("SELECT * FROM artists ORDER BY createdAt DESC")
    fun getAllArtists(): Flow<List<Artist>>

    @Query("SELECT * FROM artists WHERE id = :id")
    fun getArtistById(id: Long): Flow<Artist?>

    @Query("""
        SELECT * FROM artists 
        WHERE (:district = '' OR district = :district)
        AND (:artForm = '' OR artForm = :artForm)
        AND (:minGroupSize = 0 OR groupSize >= :minGroupSize)
        AND (:maxBudget = 0 OR pricingHalfDay <= :maxBudget)
        ORDER BY rating DESC, totalBookings DESC
    """)
    fun searchArtists(
        district: String = "",
        artForm: String = "",
        minGroupSize: Int = 0,
        maxBudget: Int = 0
    ): Flow<List<Artist>>

    @Query("SELECT * FROM artists WHERE troupeName LIKE '%' || :query || '%' OR artForm LIKE '%' || :query || '%' OR district LIKE '%' || :query || '%'")
    fun searchByKeyword(query: String): Flow<List<Artist>>

    @Query("SELECT DISTINCT district FROM artists ORDER BY district ASC")
    fun getDistricts(): Flow<List<String>>

    @Query("SELECT DISTINCT artForm FROM artists ORDER BY artForm ASC")
    fun getArtForms(): Flow<List<String>>

    @Query("UPDATE artists SET totalBookings = totalBookings + 1 WHERE id = :artistId")
    suspend fun incrementBookingCount(artistId: Long)
}
