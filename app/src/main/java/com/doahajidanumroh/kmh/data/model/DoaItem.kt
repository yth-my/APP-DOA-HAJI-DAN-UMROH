package com.doahajidanumroh.kmh.data.model

data class Chapter(
    val id: String,
    val romanNumber: String,
    val title: String,
    val subtitle: String,
    val iconName: String,
    val doaCount: Int,
    val category: String = "Haji & Umroh",
    val tataCara: List<String> = emptyList()
)

data class DoaItem(
    val id: String,
    val chapterId: String,
    val chapterTitle: String,
    val number: Int,
    val title: String,
    val arabic: String,
    val latin: String,
    val translation: String,
    val source: String = "Buku Doa & Dzikir Manasik Haji",
    val notes: String = "",
    val category: String = "Haji & Umroh",
    val recommendedCount: Int = 1
)

data class PutaranDoa(
    val putaranNumber: Int,
    val title: String,
    val subDetail: String = "",
    val arabic: String,
    val latin: String,
    val translation: String,
    val specialNote: String = ""
)

data class TasbihPreset(
    val id: String,
    val title: String,
    val targetCount: Int,
    val arabic: String,
    val latin: String,
    val translation: String,
    val putaranDoas: List<PutaranDoa> = emptyList(),
    val specialDuaList: List<PutaranDoa> = emptyList()
)
