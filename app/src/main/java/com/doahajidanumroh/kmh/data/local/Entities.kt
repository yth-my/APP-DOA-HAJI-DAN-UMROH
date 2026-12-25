package com.doahajidanumroh.kmh.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey
    val doaId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "checklist")
data class ChecklistEntity(
    @PrimaryKey
    val ritualId: String,
    val isCompleted: Boolean = false,
    val completedAt: Long? = null
)

@Entity(tableName = "personal_profile")
data class PersonalProfileEntity(
    @PrimaryKey
    val id: Int = 1,
    val fullName: String = "",
    val phoneIndonesia: String = "",
    val phoneSaudi: String = "",
    val passportNumber: String = "",
    val kloterRombongan: String = "",
    val maktabNumber: String = "",
    val hotelMakkah: String = "",
    val roomMakkah: String = "",
    val hotelMadinah: String = "",
    val roomMadinah: String = "",
    val emergencyContactName: String = "",
    val emergencyContactPhone: String = "",
    val generalNotes: String = ""
)

@Entity(tableName = "titipan_doa")
data class TitipanDoaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val senderName: String,
    val doaContent: String,
    val targetLocation: String = "", // e.g. "Raudhah", "Multazam", "Arafah"
    val isPrayed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val prayedAt: Long? = null
)
