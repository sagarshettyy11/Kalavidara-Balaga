package com.kalavidarabalaga.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.kalavidarabalaga.data.db.dao.ArtistDao
import com.kalavidarabalaga.data.db.dao.BookingDao
import com.kalavidarabalaga.data.db.entities.Artist
import com.kalavidarabalaga.data.db.entities.BookingInquiry
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Artist::class, BookingInquiry::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun artistDao(): ArtistDao
    abstract fun bookingDao(): BookingDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kalavidara_database"
                )
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            INSTANCE?.let { database ->
                                CoroutineScope(Dispatchers.IO).launch {
                                    populateSampleData(database.artistDao())
                                }
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private suspend fun populateSampleData(artistDao: ArtistDao) {
            val sampleArtists = listOf(
                Artist(
                    troupeName = "Chennamma Dollu Sangha",
                    leadArtistName = "Rajesh Kumar",
                    artForm = "Dollu Kunitha",
                    district = "Bengaluru Rural",
                    groupSize = 12,
                    instruments = "Dollu (Drums), Cymbals, Harmonium",
                    bio = "A renowned Dollu Kunitha troupe from Bengaluru Rural with over 15 years of experience. Known for energetic performances at corporate events and cultural festivals. Led by the award-winning artist Rajesh Kumar, who has performed at Rajyotsava and Dasara celebrations.",
                    phoneNumber = "9876543210",
                    serviceAreas = "Bengaluru, Mysuru, Tumkur, Mandya",
                    pricingHalfDay = 8000,
                    pricingFullDay = 15000,
                    pricingDestination = 25000,
                    experienceYears = 15,
                    youtubeLink = "https://youtube.com/watch?v=example1",
                    isVerified = true,
                    rating = 4.8f,
                    totalBookings = 48
                ),
                Artist(
                    troupeName = "Mysuru Yaksha Mandali",
                    leadArtistName = "Suresh Bhat",
                    artForm = "Yakshagana",
                    district = "Mysuru",
                    groupSize = 20,
                    instruments = "Chande, Maddale, Harmonium, Violin, Flute",
                    bio = "A celebrated Yakshagana troupe from the cultural capital of Karnataka — Mysuru. We perform traditional Tulu and Kannada Yakshagana with authentic costumes and props. Our performances have graced prestigious stages across South India including Udupi Paryaya and Dharmasthala.",
                    phoneNumber = "9845123456",
                    serviceAreas = "Mysuru, Mandya, Hassan, Kodagu, Chamarajanagar",
                    pricingHalfDay = 20000,
                    pricingFullDay = 35000,
                    pricingDestination = 55000,
                    experienceYears = 25,
                    youtubeLink = "https://youtube.com/watch?v=example2",
                    isVerified = true,
                    rating = 4.9f,
                    totalBookings = 95
                ),
                Artist(
                    troupeName = "Veerabhadra Gorava Kunitha",
                    leadArtistName = "Nagaraj M",
                    artForm = "Gorava Kunitha",
                    district = "Davangere",
                    groupSize = 8,
                    instruments = "Devaranama, Thamte, Kamsale",
                    bio = "Devotional Gorava Kunitha performers dedicated to the tradition of Lord Veerabhadra. We specialize in temple festivals, Jatras, and religious gatherings. Our troupe has been performing for over 20 years across North Karnataka with authentic attire and sacred rituals.",
                    phoneNumber = "9741234567",
                    serviceAreas = "Davangere, Chitradurga, Haveri, Shimoga",
                    pricingHalfDay = 6000,
                    pricingFullDay = 10000,
                    pricingDestination = 18000,
                    experienceYears = 20,
                    isVerified = true,
                    rating = 4.7f,
                    totalBookings = 62
                ),
                Artist(
                    troupeName = "Shakthi Pooja Kunitha",
                    leadArtistName = "Kavitha Devi",
                    artForm = "Pooja Kunitha",
                    district = "Tumkur",
                    groupSize = 10,
                    instruments = "Nagara, Kombu, Dasara Padams",
                    bio = "An all-women Pooja Kunitha troupe led by the charismatic Kavitha Devi. Performing the sacred Pooja Kunitha art form dedicated to Goddess Shakti. Featured in Dasara processions and state-level cultural competitions. Brings grace, devotion, and vibrancy to every event.",
                    phoneNumber = "9632145870",
                    serviceAreas = "Tumkur, Bengaluru, Ramanagara, Madhugiri",
                    pricingHalfDay = 7000,
                    pricingFullDay = 12000,
                    pricingDestination = 20000,
                    experienceYears = 12,
                    isVerified = false,
                    rating = 4.6f,
                    totalBookings = 33
                ),
                Artist(
                    troupeName = "Kambala Veeragase Sangha",
                    leadArtistName = "Manjunath Gowda",
                    artForm = "Veeragase",
                    district = "Hassan",
                    groupSize = 15,
                    instruments = "Nadaswara, Thamte, Shankha, Dasara Padams",
                    bio = "Veeragase — the warrior dance of Karnataka — performed with fervor by the Kambala Veeragase Sangha. Our artists wear the iconic feathered headgear and perform acrobatic warrior sequences. A spectacular visual feast ideal for inaugurations, cultural events, and brand launches.",
                    phoneNumber = "9512345678",
                    serviceAreas = "Hassan, Arsikere, Belur, Sakleshpur, Bengaluru",
                    pricingHalfDay = 10000,
                    pricingFullDay = 18000,
                    pricingDestination = 30000,
                    experienceYears = 18,
                    isVerified = true,
                    rating = 4.5f,
                    totalBookings = 41
                ),
                Artist(
                    troupeName = "Karavali Lambani Nritya",
                    leadArtistName = "Asha Bai",
                    artForm = "Lambani Folk Dance",
                    district = "Bellary",
                    groupSize = 16,
                    instruments = "Dolu, Kinni, Kamsale",
                    bio = "Vibrant Lambani folk dance troupe celebrating the colorful culture of the Lambani community. Asha Bai leads this energetic group dressed in traditional embroidered attire. Perfect for cultural exhibitions, wedding receptions, and tourism events. Bring the colors of Bellary's folk heritage to your stage.",
                    phoneNumber = "9898765432",
                    serviceAreas = "Bellary, Hospet, Koppal, Raichur",
                    pricingHalfDay = 9000,
                    pricingFullDay = 16000,
                    pricingDestination = 27000,
                    experienceYears = 10,
                    isVerified = false,
                    rating = 4.4f,
                    totalBookings = 28
                )
            )
            sampleArtists.forEach { artistDao.insertArtist(it) }
        }
    }
}
