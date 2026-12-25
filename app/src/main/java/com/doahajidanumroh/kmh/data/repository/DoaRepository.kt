package com.doahajidanumroh.kmh.data.repository

import com.doahajidanumroh.kmh.data.local.BookmarkDao
import com.doahajidanumroh.kmh.data.local.BookmarkEntity
import com.doahajidanumroh.kmh.data.local.ChecklistDao
import com.doahajidanumroh.kmh.data.local.ChecklistEntity
import com.doahajidanumroh.kmh.data.local.PersonalProfileDao
import com.doahajidanumroh.kmh.data.local.PersonalProfileEntity
import com.doahajidanumroh.kmh.data.local.TitipanDoaDao
import com.doahajidanumroh.kmh.data.local.TitipanDoaEntity
import com.doahajidanumroh.kmh.data.model.Chapter
import com.doahajidanumroh.kmh.data.model.DoaItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.map

class DoaRepository(
    private val bookmarkDao: BookmarkDao,
    private val checklistDao: ChecklistDao,
    private val personalProfileDao: PersonalProfileDao? = null,
    private val titipanDoaDao: TitipanDoaDao? = null
) {
    fun getChapters(): List<Chapter> = DoaDataSource.chapters

    fun getDoasByChapter(chapterId: String): List<DoaItem> {
        return DoaDataSource.doas.filter { it.chapterId == chapterId }
    }

    fun getDoaById(doaId: String): DoaItem? {
        return DoaDataSource.doas.find { it.id == doaId }
    }

    private fun normalizeSearchText(text: String): String {
        return text.lowercase()
            .replace("'", "")
            .replace("’", "")
            .replace("ll", "l")
            .replace("th", "t")
            .replace("sh", "s")
            .replace("dh", "d")
            .replace("zh", "z")
            .replace("kh", "k")
            .replace("qashar", "qosor")
            .replace("qasar", "qosor")
            .replace("umrah", "umroh")
            .replace("salat", "sholat")
    }

    fun searchDoas(query: String): List<DoaItem> {
        if (query.isBlank()) return emptyList()
        val q = query.trim().lowercase()
        val qNorm = normalizeSearchText(q)
        return DoaDataSource.doas.filter { item ->
            item.title.lowercase().contains(q) ||
            item.latin.lowercase().contains(q) ||
            item.translation.lowercase().contains(q) ||
            item.chapterTitle.lowercase().contains(q) ||
            item.notes.lowercase().contains(q) ||
            item.category.lowercase().contains(q) ||
            normalizeSearchText(item.title).contains(qNorm) ||
            normalizeSearchText(item.chapterTitle).contains(qNorm) ||
            normalizeSearchText(item.notes).contains(qNorm) ||
            normalizeSearchText(item.category).contains(qNorm)
        }
    }

    fun getBookmarkIds(): Flow<List<String>> = bookmarkDao.getAllBookmarkIds()

    fun isBookmarked(doaId: String): Flow<Boolean> = bookmarkDao.isBookmarked(doaId)

    suspend fun toggleBookmark(doaId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) {
            bookmarkDao.removeBookmark(doaId)
        } else {
            bookmarkDao.insertBookmark(BookmarkEntity(doaId = doaId))
        }
    }

    fun getBookmarkedDoas(): Flow<List<DoaItem>> {
        return bookmarkDao.getAllBookmarkIds().map { bookmarkIds ->
            val set = bookmarkIds.toSet()
            DoaDataSource.doas.filter { set.contains(it.id) }
        }
    }

    fun getChecklistEntities(): Flow<List<ChecklistEntity>> = checklistDao.getAllChecklist()

    suspend fun toggleChecklist(ritualId: String, completed: Boolean) {
        if (completed) {
            checklistDao.setChecklist(ChecklistEntity(ritualId = ritualId, isCompleted = true, completedAt = System.currentTimeMillis()))
        } else {
            checklistDao.removeChecklist(ritualId)
        }
    }

    fun getPersonalProfile(): Flow<PersonalProfileEntity?> {
        return personalProfileDao?.getProfile() ?: emptyFlow()
    }

    suspend fun savePersonalProfile(profile: PersonalProfileEntity) {
        personalProfileDao?.saveProfile(profile)
    }

    fun getAllTitipanDoa(): Flow<List<TitipanDoaEntity>> {
        return titipanDoaDao?.getAllTitipanDoa() ?: emptyFlow()
    }

    suspend fun addTitipanDoa(senderName: String, doaContent: String, targetLocation: String) {
        titipanDoaDao?.insertTitipanDoa(
            TitipanDoaEntity(
                senderName = senderName,
                doaContent = doaContent,
                targetLocation = targetLocation
            )
        )
    }

    suspend fun toggleTitipanDoaStatus(id: Long, currentPrayed: Boolean) {
        val newStatus = !currentPrayed
        val prayedAt = if (newStatus) System.currentTimeMillis() else null
        titipanDoaDao?.updatePrayedStatus(id, newStatus, prayedAt)
    }

    suspend fun deleteTitipanDoa(id: Long) {
        titipanDoaDao?.deleteTitipanDoa(id)
    }
}
