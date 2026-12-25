package com.doahajidanumroh.kmh.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {
    @Query("SELECT doaId FROM bookmarks ORDER BY savedAt DESC")
    fun getAllBookmarkIds(): Flow<List<String>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE doaId = :doaId)")
    fun isBookmarked(doaId: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE doaId = :doaId")
    suspend fun removeBookmark(doaId: String)
}

@Dao
interface ChecklistDao {
    @Query("SELECT * FROM checklist")
    fun getAllChecklist(): Flow<List<ChecklistEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setChecklist(item: ChecklistEntity)

    @Query("DELETE FROM checklist WHERE ritualId = :ritualId")
    suspend fun removeChecklist(ritualId: String)
}

@Dao
interface PersonalProfileDao {
    @Query("SELECT * FROM personal_profile WHERE id = 1 LIMIT 1")
    fun getProfile(): Flow<PersonalProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProfile(profile: PersonalProfileEntity)
}

@Dao
interface TitipanDoaDao {
    @Query("SELECT * FROM titipan_doa ORDER BY createdAt DESC")
    fun getAllTitipanDoa(): Flow<List<TitipanDoaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTitipanDoa(item: TitipanDoaEntity)

    @Query("UPDATE titipan_doa SET isPrayed = :isPrayed, prayedAt = :prayedAt WHERE id = :id")
    suspend fun updatePrayedStatus(id: Long, isPrayed: Boolean, prayedAt: Long?)

    @Query("DELETE FROM titipan_doa WHERE id = :id")
    suspend fun deleteTitipanDoa(id: Long)
}
