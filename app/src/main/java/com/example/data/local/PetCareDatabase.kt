package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val itemId: String,
    val itemType: String, // "article" or "symptom"
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "pet_profiles")
data class PetProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val species: String, // "DOG" or "CAT"
    val breed: String,
    val ageText: String,
    val weightKg: Double,
    val lastVaccineDate: String,
    val lastFleaDate: String,
    val lastDewormDate: String,
    val clinicName: String,
    val clinicPhone: String,
    val notes: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "symptom_logs")
data class SymptomLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val petName: String,
    val symptomTitle: String,
    val severity: String, // "EMERGENCY", "SOON", "MONITOR"
    val dateTimeText: String,
    val notes: String,
    val photoPath: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Dao
interface BookmarkDao {
    @Query("SELECT itemId FROM bookmarks ORDER BY savedAt DESC")
    fun getAllBookmarkIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE itemId = :itemId")
    suspend fun deleteBookmark(itemId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE itemId = :itemId)")
    suspend fun isBookmarked(itemId: String): Boolean
}

@Dao
interface PetProfileDao {
    @Query("SELECT * FROM pet_profiles ORDER BY updatedAt DESC")
    fun getAllProfiles(): Flow<List<PetProfileEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: PetProfileEntity)

    @Query("DELETE FROM pet_profiles WHERE id = :id")
    suspend fun deleteProfileById(id: Long)
}

@Dao
interface SymptomLogDao {
    @Query("SELECT * FROM symptom_logs ORDER BY createdAt DESC")
    fun getAllLogs(): Flow<List<SymptomLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: SymptomLogEntity)

    @Query("DELETE FROM symptom_logs WHERE id = :id")
    suspend fun deleteLogById(id: Long)
}

@Database(
    entities = [BookmarkEntity::class, PetProfileEntity::class, SymptomLogEntity::class],
    version = 3,
    exportSchema = false
)
abstract class PetCareDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun petProfileDao(): PetProfileDao
    abstract fun symptomLogDao(): SymptomLogDao

    companion object {
        @Volatile
        private var INSTANCE: PetCareDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS pet_profiles (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        name TEXT NOT NULL,
                        species TEXT NOT NULL,
                        breed TEXT NOT NULL,
                        ageText TEXT NOT NULL,
                        weightKg REAL NOT NULL,
                        lastVaccineDate TEXT NOT NULL,
                        lastFleaDate TEXT NOT NULL,
                        lastDewormDate TEXT NOT NULL,
                        clinicName TEXT NOT NULL,
                        clinicPhone TEXT NOT NULL,
                        notes TEXT NOT NULL,
                        updatedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS symptom_logs (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        petName TEXT NOT NULL,
                        symptomTitle TEXT NOT NULL,
                        severity TEXT NOT NULL,
                        dateTimeText TEXT NOT NULL,
                        notes TEXT NOT NULL,
                        photoPath TEXT NOT NULL,
                        createdAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): PetCareDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PetCareDatabase::class.java,
                    "pet_care_bookmarks.db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

class BookmarkRepository(private val bookmarkDao: BookmarkDao) {
    val bookmarkedIds: Flow<List<String>> = bookmarkDao.getAllBookmarkIds()

    suspend fun toggleBookmark(itemId: String, itemType: String) {
        if (bookmarkDao.isBookmarked(itemId)) {
            bookmarkDao.deleteBookmark(itemId)
        } else {
            bookmarkDao.insertBookmark(BookmarkEntity(itemId = itemId, itemType = itemType))
        }
    }
}

class PetProfileRepository(private val petProfileDao: PetProfileDao) {
    val profiles: Flow<List<PetProfileEntity>> = petProfileDao.getAllProfiles()

    suspend fun saveProfile(profile: PetProfileEntity) {
        petProfileDao.upsertProfile(profile.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun deleteProfile(id: Long) {
        petProfileDao.deleteProfileById(id)
    }
}

class SymptomLogRepository(private val symptomLogDao: SymptomLogDao) {
    val logs: Flow<List<SymptomLogEntity>> = symptomLogDao.getAllLogs()

    suspend fun saveLog(log: SymptomLogEntity) {
        symptomLogDao.insertLog(log)
    }

    suspend fun deleteLog(id: Long) {
        symptomLogDao.deleteLogById(id)
    }
}
