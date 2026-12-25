package com.doahajidanumroh.kmh.data.repository

enum class PanduanSafarSection {
    JAMA_QASHAR
}

data class JamaQasharItem(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val arabic: String,
    val latin: String,
    val translation: String,
    val petunjuk: String,
    val section: PanduanSafarSection = PanduanSafarSection.JAMA_QASHAR,
    val steps: List<String> = emptyList()
)

object SholatJamaQasharData {
    val items: List<JamaQasharItem> = listOf(
        // ==================== BAGIAN 1: SHOLAT JAMA' & QASHAR ====================
        JamaQasharItem(
            id = "syarat_safar",
            title = "Ketentuan & Syarat Salat Musafir",
            category = "Panduan Fiqih Safar",
            description = "Keringanan (rukhshah) bagi jamaah haji dan umroh saat perjalanan jarak jauh.",
            arabic = "إِنَّ اللَّهَ يُحِبُّ أَنْ تُؤْتَى رُخَصُهُ كَمَا يَكْرَهُ أَنْ تُؤْتَى مَعْصِيَتُهُ",
            latin = "Innallāha yuhibbu an tu'tā rukhashuhū kamā yakrahu an tu'tā ma'shiyatuhū.",
            translation = "Sesungguhnya Allah menyukai keringanan-keringanan-Nya diambil sebagaimana Dia membenci kemaksiatan kepada-Nya. (HR. Ahmad)",
            petunjuk = "Salat yang boleh diqashar (diringkas menjadi 2 rakaat) hanya salat 4 rakaat: Dzuhur, Ashar, dan Isya. Maghrib (3 rakaat) dan Subuh (2 rakaat) tidak boleh diqashar.",
            section = PanduanSafarSection.JAMA_QASHAR,
            steps = listOf(
                "Perjalanan yang ditempuh bukan untuk tujuan maksiat (safar mubah/taat seperti haji & umroh).",
                "Jarak tempuh minimal 2 marhalah (±81–88 km) dan sudah melewati batas kota tempat tinggal.",
                "Masih berstatus musafir hingga kedua salat selesai dilaksanakan (belum berniat mukim menetap ≥ 4 hari di luar hari masuk & keluar).",
                "Niat jama' dan qashar wajib dihadirkan di dalam hati bersamaan saat takbiratul ihram salat pertama."
            )
        ),
        JamaQasharItem(
            id = "tata_cara_pelaksanaan_jama_qashar",
            title = "Tata Cara Pelaksanaan Jama' & Qashar",
            category = "Urutan Pelaksanaan",
            description = "Panduan langkah demi langkah menggabung dan meringkas dua waktu salat fardhu.",
            arabic = "وَلَا جُنَاحَ عَلَيْكُمْ إِنْ تَقْصُرُوا مِنَ الصَّلَاةِ",
            latin = "Wa idzā dharabtum fil-ardhi falaisa 'alaikum junāhun an taqshurū minash-shalāh.",
            translation = "Dan apabila kamu bepergian di muka bumi, maka tidaklah mengapa kamu mengqashar salat(mu). (QS. An-Nisa: 101)",
            petunjuk = "Untuk Jama' Taqdim, kedua salat harus berurutan (muwalah) tanpa diselingi aktivitas lain atau salat sunnah di antara keduanya.",
            section = PanduanSafarSection.JAMA_QASHAR,
            steps = listOf(
                "Jama' Taqdim (dikerjakan di waktu salat pertama: Dzuhur atau Maghrib): Lakukan azan & iqamah, lalu niat jama' taqdim (+ qashar jika meringkas) pada takbiratul ihram salat pertama (Dzuhur 2 rakaat atau Maghrib 3 rakaat).",
                "Setelah salam salat pertama, langsung berdiri (disunnahkan iqamah lagi) untuk salat kedua (Ashar 2 rakaat atau Isya 2 rakaat) tanpa jeda lama.",
                "Jama' Ta'khir (dikerjakan di waktu salat kedua: Ashar atau Isya): Saat masih di waktu salat pertama (Dzuhur/Maghrib), wajib berniat dalam hati untuk menunda salat ke waktu berikutnya agar tidak berdosa.",
                "Ketika masuk waktu kedua, kerjakan kedua salat berturut-turut dengan niat jama' ta'khir (+ qashar pada Dzuhur, Ashar, atau Isya)."
            )
        ),
        JamaQasharItem(
            id = "jama_taqdim_dzuhur_ashar",
            title = "Niat Jama' Taqdim Dzuhur & Ashar (Qashar 2 Rakaat)",
            category = "Waktu Dzuhur",
            description = "Dilaksanakan pada waktu Dzuhur, mendahulukan 2 rakaat Dzuhur kemudian 2 rakaat Ashar.",
            arabic = "أُصَلِّي فَرْضَ الظُّهْرِ رَكْعَتَيْنِ قَصْرًا مَجْمُوْعًا إِلَيْهِ الْعَصْرُ جَمْعَ تَقْدِيْمٍ لِلَّهِ تَعَالَى",
            latin = "Ushallī fardhadh-dhuhri rak'ataini qashran majmū'an ilaihil-'ashru jam'a taqdīmin lillāhi ta'ālā.",
            translation = "Aku berniat salat fardhu Dzuhur dua rakaat qashar digabungkan dengan Ashar dengan jama' taqdim karena Allah Ta'ala.",
            petunjuk = "Setelah salam pada salat Dzuhur, langsung berdiri untuk salat Ashar tanpa jeda lama dengan niat: 'Ushallī fardhal-'ashri rak'ataini qashran majmū'an iladh-dhuhri jam'a taqdīmin lillāhi ta'ālā'.",
            section = PanduanSafarSection.JAMA_QASHAR
        ),
        JamaQasharItem(
            id = "jama_takhir_dzuhur_ashar",
            title = "Niat Jama' Ta'khir Dzuhur & Ashar (Qashar 2 Rakaat)",
            category = "Waktu Ashar",
            description = "Dilaksanakan pada waktu Ashar setelah berniat menunda saat masih di waktu Dzuhur.",
            arabic = "أُصَلِّي فَرْضَ الظُّهْرِ رَكْعَتَيْنِ قَصْرًا مَجْمُوْعًا إِلَى الْعَصْرِ جَمْعَ تَأْخِيْرٍ لِلَّهِ تَعَالَى",
            latin = "Ushallī fardhadh-dhuhri rak'ataini qashran majmū'an ilal-'ashri jam'a ta'khīrin lillāhi ta'ālā.",
            translation = "Aku berniat salat fardhu Dzuhur dua rakaat qashar digabungkan pada waktu Ashar dengan jama' ta'khir karena Allah Ta'ala.",
            petunjuk = "Wajib berniat jama' ta'khir sebelum waktu Dzuhur habis (niat cukup dalam hati). Saat waktu Ashar tiba, boleh mendahulukan Dzuhur atau Ashar (2 rakaat Ashar: 'Ushallī fardhal-'ashri rak'ataini qashran majmū'an iladh-dhuhri jam'a ta'khīrin lillāhi ta'ālā').",
            section = PanduanSafarSection.JAMA_QASHAR
        ),
        JamaQasharItem(
            id = "jama_taqdim_maghrib_isya",
            title = "Niat Jama' Taqdim Maghrib (3 Rakaat) & Isya (Qashar 2 Rakaat)",
            category = "Waktu Maghrib",
            description = "Salat Maghrib tetap 3 rakaat (tidak boleh diqashar), lalu Isya diringkas menjadi 2 rakaat.",
            arabic = "أُصَلِّي فَرْضَ الْمَغْرِبِ ثَلَاثَ رَكَعَاتٍ مَجْمُوْعًا إِلَيْهِ الْعِشَاءُ جَمْعَ تَقْدِيْمٍ لِلَّهِ تَعَالَى",
            latin = "Ushallī fardhal-maghribi tsalātsa raka'ātin majmū'an ilaihil-'isyā'u jam'a taqdīmin lillāhi ta'ālā.",
            translation = "Aku berniat salat fardhu Maghrib tiga rakaat digabungkan dengan Isya dengan jama' taqdim karena Allah Ta'ala.",
            petunjuk = "Maghrib dan Subuh TIDAK BISA diqashar. Setelah salam Maghrib, segera salat Isya 2 rakaat: 'Ushallī fardhal-'isyā'i rak'ataini qashran majmū'an ilal-maghribi jam'a taqdīmin lillāhi ta'ālā'.",
            section = PanduanSafarSection.JAMA_QASHAR
        ),
        JamaQasharItem(
            id = "jama_takhir_maghrib_isya",
            title = "Niat Jama' Ta'khir Maghrib & Isya",
            category = "Waktu Isya",
            description = "Dilaksanakan pada waktu Isya (Maghrib 3 rakaat dan Isya 2 rakaat).",
            arabic = "أُصَلِّي فَرْضَ الْمَغْرِبِ ثَلَاثَ رَكَعَاتٍ مَجْمُوْعًا إِلَى الْعِشَاءِ جَمْعَ تَأْخِيْرٍ لِلَّهِ تَعَالَى",
            latin = "Ushallī fardhal-maghribi tsalātsa raka'ātin majmū'an ilal-'isyā'i jam'a ta'khīrin lillāhi ta'ālā.",
            translation = "Aku berniat salat fardhu Maghrib tiga rakaat digabungkan pada waktu Isya dengan jama' ta'khir karena Allah Ta'ala.",
            petunjuk = "Sangat umum dilakukan jamaah haji saat tiba di Muzdalifah pada malam 10 Dzulhijjah sesuai sunnah Rasulullah SAW. Salat Isya diniatkan qashar 2 rakaat jama' ta'khir.",
            section = PanduanSafarSection.JAMA_QASHAR
        ),
        JamaQasharItem(
            id = "salat_di_pesawat",
            title = "Tata Cara Salat di Pesawat Terbang",
            category = "Penerbangan Udara",
            description = "Panduan praktis salat di kursi kabin pesawat saat perjalanan 9–10 jam ke Tanah Suci.",
            arabic = "فَاتَّقُوا اللَّهَ مَا اسْتَطَعْتُمْ",
            latin = "Fattaqullāha mastatha'tum.",
            translation = "Maka bertakwalah kamu kepada Allah menurut kesanggupanmu. (QS. At-Taghabun: 16)",
            petunjuk = "Bila salat di pesawat dikerjakan dengan tayamum atau tidak menghadap kiblat secara sempurna karena darurat perjalanan, menurut sebagian ulama syafi'iyyah disunnahkan mengulang (i'adah) bila telah sampai dan menemukan air.",
            section = PanduanSafarSection.JAMA_QASHAR,
            steps = listOf(
                "Berwudhu dengan air secukupnya di toilet pesawat atau bertayamum dengan debu suci pada sandaran kursi/dinding kabin yang bersih dan kering.",
                "Usahakan berdiri jika kondisi kabin aman dan diizinkan awak kabin, serta menghadap arah kiblat dengan panduan layar monitor pesawat.",
                "Jika tidak memungkinkan berdiri atau pesawat berguncang, salat boleh dikerjakan sambil duduk di kursi masing-masing.",
                "Ruku' dilakukan dengan sedikit membungkukkan badan, dan sujud dilakukan dengan membungkuk lebih rendah daripada posisi ruku'."
            )
        ),


    )
}
