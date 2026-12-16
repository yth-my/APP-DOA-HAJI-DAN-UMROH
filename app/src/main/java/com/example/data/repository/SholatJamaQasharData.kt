package com.example.data.repository

data class JamaQasharItem(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val arabic: String,
    val latin: String,
    val translation: String,
    val petunjuk: String
)

object SholatJamaQasharData {
    val items: List<JamaQasharItem> = listOf(
        JamaQasharItem(
            id = "syarat_safar",
            title = "Ketentuan & Syarat Salat Musafir",
            category = "Panduan Fiqih Safar",
            description = "Keringanan (rukhshah) bagi jamaah haji dan umroh saat perjalanan jarak jauh.",
            arabic = "إِنَّ اللَّهَ يُحِبُّ أَنْ تُؤْتَى رُخَصُهُ كَمَا يَكْرَهُ أَنْ تُؤْتَى مَعْصِيَتُهُ",
            latin = "Innallāha yuhibbu an tu'tā rukhashuhū kamā yakrahu an tu'tā ma'shiyatuhū.",
            translation = "Sesungguhnya Allah menyukai keringanan-keringanan-Nya diambil sebagaimana Dia membenci kemaksiatan kepada-Nya. (HR. Ahmad)",
            petunjuk = "Syarat utama: 1) Perjalanan bukan untuk maksiat, 2) Jarak tempuh minimal 2 marhalah (±81-88 km), 3) Berstatus musafir hingga salat selesai, 4) Niat jama' dilakukan saat takbiratul ihram salat pertama."
        ),
        JamaQasharItem(
            id = "jama_taqdim_dzuhur_ashar",
            title = "Niat Jama' Taqdim Dzuhur & Ashar (Qashar 2 Rakaat)",
            category = "Waktu Dzuhur",
            description = "Dilaksanakan pada waktu Dzuhur, mendahulukan 2 rakaat Dzuhur kemudian 2 rakaat Ashar.",
            arabic = "أُصَلِّي فَرْضَ الظُّهْرِ رَكْعَتَيْنِ قَصْرًا مَجْمُوْعًا إِلَيْهِ الْعَصْرُ جَمْعَ تَقْدِيْمٍ لِلَّهِ تَعَالَى",
            latin = "Ushallī fardhadh-dhuhri rak'ataini qashran majmū'an ilaihil-'ashru jam'a taqdīmin lillāhi ta'ālā.",
            translation = "Aku berniat salat fardhu Dzuhur dua rakaat qashar digabungkan dengan Ashar dengan jama' taqdim karena Allah Ta'ala.",
            petunjuk = "Setelah salam pada salat Dzuhur, langsung berdiri untuk salat Ashar tanpa jeda lama: 'Ushallī fardhal-'ashri rak'ataini qashran majmū'an iladh-dhuhri jam'a taqdīmin lillāhi ta'ālā'."
        ),
        JamaQasharItem(
            id = "jama_takhir_dzuhur_ashar",
            title = "Niat Jama' Ta'khir Dzuhur & Ashar (Qashar 2 Rakaat)",
            category = "Waktu Ashar",
            description = "Dilaksanakan pada waktu Ashar setelah berniat menunda saat masih di waktu Dzuhur.",
            arabic = "أُصَلِّي فَرْضَ الظُّهْرِ رَكْعَتَيْنِ قَصْرًا مَجْمُوْعًا إِلَى الْعَصْرِ جَمْعَ تَأْخِيْرٍ لِلَّهِ تَعَالَى",
            latin = "Ushallī fardhadh-dhuhri rak'ataini qashran majmū'an ilal-'ashri jam'a ta'khīrin lillāhi ta'ālā.",
            translation = "Aku berniat salat fardhu Dzuhur dua rakaat qashar digabungkan pada waktu Ashar dengan jama' ta'khir karena Allah Ta'ala.",
            petunjuk = "Wajib berniat jama' ta'khir sebelum waktu Dzuhur habis (niat cukup dalam hati). Saat waktu Ashar tiba, boleh mendahulukan Dzuhur atau Ashar."
        ),
        JamaQasharItem(
            id = "jama_taqdim_maghrib_isya",
            title = "Niat Jama' Taqdim Maghrib (3 Rakaat) & Isya (Qashar 2 Rakaat)",
            category = "Waktu Maghrib",
            description = "Salat Maghrib tetap 3 rakaat (tidak boleh diqashar), lalu Isya diringkas menjadi 2 rakaat.",
            arabic = "أُصَلِّي فَرْضَ الْمَغْرِبِ ثَلَاثَ رَكَعَاتٍ مَجْمُوْعًا إِلَيْهِ الْعِشَاءُ جَمْعَ تَقْدِيْمٍ لِلَّهِ تَعَالَى",
            latin = "Ushallī fardhal-maghribi tsalātsa raka'ātin majmū'an ilaihil-'isyā'u jam'a taqdīmin lillāhi ta'ālā.",
            translation = "Aku berniat salat fardhu Maghrib tiga rakaat digabungkan dengan Isya dengan jama' taqdim karena Allah Ta'ala.",
            petunjuk = "Maghrib dan Subuh TIDAK BISA diqashar. Setelah salam Maghrib, segera salat Isya 2 rakaat: 'Ushallī fardhal-'isyā'i rak'ataini qashran majmū'an ilal-maghribi jam'a taqdīmin lillāhi ta'ālā'."
        ),
        JamaQasharItem(
            id = "jama_takhir_maghrib_isya",
            title = "Niat Jama' Ta'khir Maghrib & Isya",
            category = "Waktu Isya",
            description = "Dilaksanakan pada waktu Isya (Maghrib 3 rakaat dan Isya 2 rakaat).",
            arabic = "أُصَلِّي فَرْضَ الْمَغْرِبِ ثَلَاثَ رَكَعَاتٍ مَجْمُوْعًا إِلَى الْعِشَاءِ جَمْعَ تَأْخِيْرٍ لِلَّهِ تَعَالَى",
            latin = "Ushallī fardhal-maghribi tsalātsa raka'ātin majmū'an ilal-'isyā'i jam'a ta'khīrin lillāhi ta'ālā.",
            translation = "Aku berniat salat fardhu Maghrib tiga rakaat digabungkan pada waktu Isya dengan jama' ta'khir karena Allah Ta'ala.",
            petunjuk = "Sangat umum dilakukan jamaah haji saat tiba di Muzdalifah pada malam 10 Dzulhijjah sesuai sunnah Rasulullah SAW."
        ),
        JamaQasharItem(
            id = "salat_di_pesawat",
            title = "Tata Cara Salat di Pesawat Terbang",
            category = "Penerbangan Udara",
            description = "Panduan praktis salat di kursi kabin pesawat saat perjalanan 9-10 jam ke Tanah Suci.",
            arabic = "فَاتَّقُوا اللَّهَ مَا اسْتَطَعْتُمْ",
            latin = "Fattaqullāha mastatha'tum.",
            translation = "Maka bertakwalah kamu kepada Allah menurut kesanggupanmu. (QS. At-Taghabun: 16)",
            petunjuk = "1) Berwudhu dengan air di toilet pesawat atau tayamum dengan debu bersih pada dinding/jendela, 2) Berusaha menghadap kiblat saat takbiratul ihram (bila memungkinkan melihat layar monitor pesawat), 3) Ruku' dan sujud dilakukan dengan membungkukkan badan, di mana sujud lebih rendah dari ruku'."
        )
    )
}
