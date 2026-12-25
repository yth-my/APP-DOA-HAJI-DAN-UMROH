package com.doahajidanumroh.kmh.data.repository

data class RitualStep(
    val id: String,
    val phase: String,
    val title: String,
    val description: String,
    val isRukun: Boolean, // Rukun vs Wajib / Sunnah
    val relatedChapterId: String? = null
)

object ChecklistData {
    val rituals: List<RitualStep> = listOf(
        RitualStep(
            id = "step_1",
            phase = "Keberangkatan & Persiapan",
            title = "Salat Sunah Safar & Niat",
            description = "Melakukan salat sunah safar 2 rakaat di rumah, berpamitan, dan berdoa saat keluar rumah.",
            isRukun = false,
            relatedChapterId = "bab_2"
        ),
        RitualStep(
            id = "step_2",
            phase = "Umrah / Haji",
            title = "Ihram dari Miqat & Berniat",
            description = "Mandi sunah ihram, memakai kain ihram (bagi pria tidak berjahit), salat sunah ihram, dan berniat ihram di Miqat.",
            isRukun = true,
            relatedChapterId = "bab_3"
        ),
        RitualStep(
            id = "step_3",
            phase = "Umrah / Haji",
            title = "Mengumandangkan Talbiyah",
            description = "Memperbanyak membaca talbiyah secara lantang (bagi pria) dan lirih (wanita) hingga tiba di Masjidil Haram.",
            isRukun = false,
            relatedChapterId = "bab_4"
        ),
        RitualStep(
            id = "step_4",
            phase = "Thawaf",
            title = "Thawaf 7 Putaran Mengelilingi Ka'bah",
            description = "Dimulai dari garis Hajar Aswad berlawanan arah jarum jam sebanyak 7 kali dalam keadaan suci dari hadats.",
            isRukun = true,
            relatedChapterId = "bab_6"
        ),
        RitualStep(
            id = "step_5",
            phase = "Thawaf",
            title = "Salat Sunah di Belakang Maqam Ibrahim & Minum Zamzam",
            description = "Salat sunah tawaf 2 rakaat di belakang Maqam Ibrahim lalu berdoa di Multazam dan minum air Zamzam.",
            isRukun = false,
            relatedChapterId = "bab_6"
        ),
        RitualStep(
            id = "step_6",
            phase = "Sa'i",
            title = "Sa'i antara Shafa dan Marwah 7 Kali",
            description = "Dimulai dari Bukit Shafa dan berakhir di Bukit Marwah sebanyak 7 putaran/lintasan dengan dzikir dan doa.",
            isRukun = true,
            relatedChapterId = "bab_7"
        ),
        RitualStep(
            id = "step_7",
            phase = "Tahallul",
            title = "Tahallul (Gunting / Cukur Rambut)",
            description = "Mencukur habis atau memotong minimal 3 helai rambut (pria), atau memotong 1 ruas jari (wanita) untuk mengakhiri larangan ihram.",
            isRukun = true,
            relatedChapterId = "bab_8"
        ),
        RitualStep(
            id = "step_8",
            phase = "Puncak Haji (Armuzna)",
            title = "Wukuf di Padang Arafah (9 Dzulhijjah)",
            description = "Inti ibadah haji ('Al-Hajju 'Arafah') dari tergelincir matahari (zawal) hingga terbenam matahari, memperbanyak istighfar dan doa.",
            isRukun = true,
            relatedChapterId = "bab_9"
        ),
        RitualStep(
            id = "step_9",
            phase = "Puncak Haji (Armuzna)",
            title = "Mabit di Muzdalifah (Malam 10 Dzulhijjah)",
            description = "Singgah dan menginap minimal lewat tengah malam di Muzdalifah serta memungut kerikil untuk lontar jumrah.",
            isRukun = false,
            relatedChapterId = "bab_9"
        ),
        RitualStep(
            id = "step_10",
            phase = "Puncak Haji (Armuzna)",
            title = "Melontar Jumrah Aqabah & Tahallul Awwal",
            description = "Melontar Jumrah Aqabah dengan 7 batu kerikil pada tanggal 10 Dzulhijjah pagi/siang, lalu bercukur (Tahallul Awwal).",
            isRukun = false,
            relatedChapterId = "bab_9"
        ),
        RitualStep(
            id = "step_11",
            phase = "Puncak Haji (Armuzna)",
            title = "Thawaf Ifadhah & Sa'i Haji",
            description = "Thawaf rukun haji dan sa'i haji (bila belum sa'i pada tawaf qudum) untuk menyempurnakan Tahallul Tsani.",
            isRukun = true,
            relatedChapterId = "bab_6"
        ),
        RitualStep(
            id = "step_12",
            phase = "Mina & Tasyriq",
            title = "Mabit di Mina & Melontar Tiga Jumrah",
            description = "Menginap di tenda Mina pada malam-malam Tasyriq (11, 12, 13 Dzulhijjah) dan melontar Jumrah Ula, Wustha, dan Aqabah tiap hari.",
            isRukun = false,
            relatedChapterId = "bab_9"
        ),
        RitualStep(
            id = "step_13",
            phase = "Makkah",
            title = "Thawaf Wada' (Tawaf Perpisahan)",
            description = "Tawaf perpisahan 7 putaran sebelum meninggalkan Makkah bagi seluruh jamaah kecuali wanita yang sedang haid.",
            isRukun = false,
            relatedChapterId = "bab_10"
        ),
        RitualStep(
            id = "step_14",
            phase = "Madinah",
            title = "Ziarah ke Makam Rasulullah SAW & Salat di Raudhah",
            description = "Menyampaikan salam takzim di makam Rasulullah SAW, Abu Bakar RA, Umar RA, serta memperbanyak salat dan doa di Raudhah.",
            isRukun = false,
            relatedChapterId = "bab_11"
        )
    )
}
