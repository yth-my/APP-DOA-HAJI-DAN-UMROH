package com.doahajidanumroh.kmh.data.repository

enum class PanduanSafarSection {
    JAMA_QASHAR,
    TAYAMUM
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

        // ==================== BAGIAN 2: TATA CARA TAYAMUM LENGKAP ====================
        JamaQasharItem(
            id = "tayamum_syarat",
            title = "Ketentuan, Dalil & Syarat Sah Tayamum",
            category = "Ketentuan Tayamum",
            description = "Keringanan bersuci pengganti wudhu atau mandi wajib menggunakan debu yang suci.",
            arabic = "فَلَمْ تَجِدُوا مَاءً فَتَيَمَّمُوا صَعِيدًا طَيِّبًا فَامْسَحُوا بِوُجُوهِكُمْ وَأَيْدِيكُمْ مِنْهُ",
            latin = "Falam tajidū mā'an fatayammamū sha'īdan thayyiban famsahū biwujūhikum wa aidīkum minh.",
            translation = "Lalu kamu tidak memperoleh air, maka bertayamumlah dengan tanah yang baik (suci); sapulah mukamu dan tanganmu dengan tanah itu. (QS. Al-Ma'idah: 6)",
            petunjuk = "Satu kali tayamum hanya sah digunakan untuk satu kali salat fardhu dan boleh dipakai untuk beberapa kali salat sunnah (menurut Mazhab Syafi'i).",
            section = PanduanSafarSection.TAYAMUM,
            steps = listOf(
                "Sebab diperbolehkan: tidak ada air setelah berusaha mencari, sakit yang dikhawatirkan memburuk jika terkena air, atau kondisi safar seperti di kabin pesawat/kereta ketika air tidak tersedia.",
                "Waktu masuk: tayamum baru sah dilakukan setelah masuk waktu salat fardhu yang hendak dikerjakan.",
                "Debu suci (sha'id thayyib): menggunakan debu/tanah suci yang kering, tidak bercampur najis/tepung/kapur, dan belum pernah dipakai tayamum sebelumnya (bukan musta'mal).",
                "Menghilangkan najis: badan, pakaian, dan tempat salat harus sudah bersih dari najis sebelum bertayamum."
            )
        ),
        JamaQasharItem(
            id = "tayamum_niat",
            title = "Langkah 1: Persiapan, Niat & Tepukan Pertama",
            category = "Langkah 1 • Niat",
            description = "Membaca basmalah, menepuk debu suci pertama kali, dan berniat di dalam hati saat mengusap wajah.",
            arabic = "نَوَيْتُ التَّيَمُّمَ لِاسْتِبَاحَةِ الصَّلَاةِ فَرْضًا لِلَّهِ تَعَالَى",
            latin = "Nawaitut-tayammuma listibāhatish-shalāti fardhan lillāhi ta'ālā.",
            translation = "Aku berniat tayamum agar diperbolehkan mengerjakan salat fardhu karena Allah Ta'ala.",
            petunjuk = "Niat tayamum wajib dihadirkan di dalam hati bersamaan sejak menepuk dan memindahkan debu hingga awal mengusap wajah. Jika bertayamum untuk salat sunnah saja, lafal 'fardhan' tidak perlu dibaca.",
            section = PanduanSafarSection.TAYAMUM,
            steps = listOf(
                "Menghadap kiblat (bila memungkinkan) dan membaca Basmalah: 'Bismillāhir-rahmānir-rahīm'.",
                "Melepas cincin, jam tangan, gelang, atau penghalang di tangan dan wajah sebelum mulai.",
                "Letakkan dan tepukkan kedua telapak tangan secara lembut ke permukaan berdebu suci dengan jari-jari sedikit direnggangkan (tepukan pertama).",
                "Angkat kedua telapak tangan, lalu tiup perlahan atau ketukkan ringan sisi telapak tangan agar debu tidak terlalu tebal menempel di wajah."
            )
        ),
        JamaQasharItem(
            id = "tayamum_wajah",
            title = "Langkah 2: Mengusap Seluruh Wajah",
            category = "Langkah 2 • Usap Wajah",
            description = "Meratakan debu dari tepukan pertama ke seluruh permukaan wajah dalam satu kali usapan.",
            arabic = "فَامْسَحُوا بِوُجُوهِكُمْ",
            latin = "Famsahū biwujūhikum.",
            translation = "Maka usaplah wajahmu (dengan debu suci). (QS. Al-Ma'idah: 6)",
            petunjuk = "Tidak perlu mengulang-ulang bagian wajah yang sudah terlewat usapan. Bagi jamaah pria yang berjenggot tebal, cukup mengusap bagian luar yang tampak tanpa menyela-nyela hingga ke kulit.",
            section = PanduanSafarSection.TAYAMUM,
            steps = listOf(
                "Tempelkan kedua telapak tangan yang telah berdebu ke bagian atas dahi (batas tumbuhnya rambut kepala) sambil menghadirkan niat tayamum di dalam hati.",
                "Usapkan kedua telapak tangan ke bawah secara merata hingga dagu dan rahang bawah.",
                "Ratakan pula ke sisi kanan dan kiri wajah hingga batas pangkal telinga kanan dan kiri.",
                "Pastikan bagian pangkal hidung, sekitar mata, dan sudut bibir turut tersapu debu secara merata."
            )
        ),
        JamaQasharItem(
            id = "tayamum_tangan",
            title = "Langkah 3: Tepukan Kedua & Mengusap Tangan Hingga Siku",
            category = "Langkah 3 • Usap Tangan",
            description = "Menepuk debu suci di titik yang baru, lalu mengusap tangan kanan dan tangan kiri sampai siku.",
            arabic = "وَأَيْدِيكُمْ إِلَى الْمَرَافِقِ",
            latin = "Wa aidīkum ilal-marāfiq.",
            translation = "Dan usaplah kedua tanganmu sampai ke siku. (QS. Al-Ma'idah: 6)",
            petunjuk = "Pastikan memakai titik permukaan berdebu yang berbeda dari tepukan pertama agar debu tetap suci menyucikan (bukan debu bekas/musta'mal).",
            section = PanduanSafarSection.TAYAMUM,
            steps = listOf(
                "Tepukkan kembali kedua telapak tangan ke tempat berdebu suci yang belum tersentuh pada tepukan pertama, lalu tiup ringan debu yang berlebih.",
                "Tempelkan ujung jari-jari tangan kiri (kecuali ibu jari) di bawah ujung punggung jari-jari tangan kanan, lalu tarik mengusap punggung tangan kanan sampai ke siku.",
                "Putar telapak tangan kiri ke bagian dalam (lengan bawah bagian dalam) tangan kanan, lalu tarik mengusap dari siku kembali hingga pergelangan tangan kanan.",
                "Usapkan bagian dalam ibu jari kiri ke punggung ibu jari kanan hingga rata.",
                "Ulangi cara yang sama menggunakan telapak tangan kanan untuk mengusap tangan kiri hingga siku.",
                "Akhiri dengan mengusap dan meratakan sela-sela jari kedua tangan (tasybik) agar tidak ada bagian tangan yang terlewat."
            )
        ),
        JamaQasharItem(
            id = "tayamum_doa_batal",
            title = "Doa Setelah Tayamum & Hal yang Membatalkan",
            category = "Penutup & Pembatal",
            description = "Doa sunnah sesudah tayamum serta hal-hal yang membatalkan keabsahan tayamum.",
            arabic = "أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ، اللَّهُمَّ اجْعَلْنِي مِنَ التَّوَّابِينَ وَاجْعَلْنِي مِنَ الْمُتَطَهِّرِينَ",
            latin = "Asyhadu allā ilāha illallāhu wahdahū lā syarīka lahū wa asyhadu anna Muhammadan 'abduhū wa rasūluh. Allāhummaj'alnī minat-tawwābīna waj'alnī minal-mutathahhirīn.",
            translation = "Aku bersaksi tiada Tuhan selain Allah Yang Maha Esa tiada sekutu bagi-Nya, dan aku bersaksi bahwa Nabi Muhammad adalah hamba dan utusan-Nya. Ya Allah, jadikanlah aku termasuk golongan orang-orang yang bertaubat dan bersuci.",
            petunjuk = "Semua rukun tayamum (niat, mengusap wajah, mengusap kedua tangan hingga siku) wajib dilakukan secara TERTIB dan berurutan.",
            section = PanduanSafarSection.TAYAMUM,
            steps = listOf(
                "Pembatal 1: Semua hal yang membatalkan wudhu (keluar sesuatu dari qubul/dubur seperti buang angin, tidur nyenyak, hilang akal, menyentuh kemaluan dengan telapak tangan, atau bersentuhan kulit lawan jenis non-mahram tanpa penghalang).",
                "Pembatal 2: Melihat atau menemukan air yang cukup untuk berwudhu sebelum salat dimulai (jika air ditemukan di tengah salat, boleh melanjutkan atau membatalkan lalu berwudhu sesuai kondisi).",
                "Pembatal 3: Hilangnya uzur yang membolehkan tayamum (misal sembuh dari luka/sakit atau tiba di tempat yang tersedia air sebelum takbiratul ihram).",
                "Pembatal 4: Keluar dari agama Islam (murtad)."
            )
        ),
        JamaQasharItem(
            id = "tayamum_pesawat",
            title = "Ringkasan Praktik Tayamum di Kabin Pesawat",
            category = "Praktik Safar",
            description = "Urutan cepat bersuci tayamum dan langsung salat Jama' & Qashar selama di pesawat terbang.",
            arabic = "يُرِيدُ اللَّهُ بِكُمُ الْيُسْرَ وَلَا يُرِيدُ بِكُمُ الْعُسْرَ",
            latin = "Yurīdullāhu bikumul-yusra wa lā yurīdu bikumul-'usr.",
            translation = "Allah menghendaki kemudahan bagimu, dan tidak menghendaki kesukaran bagimu. (QS. Al-Baqarah: 185)",
            petunjuk = "Jangan gunakan tisu basah atau benda yang tidak mengandung debu kering untuk tayamum. Carilah permukaan kering yang bersih dan mengandung debu halus.",
            section = PanduanSafarSection.TAYAMUM,
            steps = listOf(
                "Pastikan waktu salat sudah masuk (dapat melihat jadwal/peta penerbangan pada layar monitor kabin pesawat).",
                "Tepukkan kedua telapak tangan ke sandaran kursi depan atau dinding jendela kabin yang kering dan bersih, lalu tiup ringan.",
                "Niat tayamum di dalam hati dan usapkan debu ke seluruh wajah satu kali.",
                "Tepukkan kedua tangan pada titik lain di kursi/dinding kabin yang belum disentuh, lalu usap tangan kanan dan kiri hingga siku.",
                "Langsung tunaikan salat Jama' & Qashar dalam posisi duduk menghadap arah kiblat sesuai kemampuan."
            )
        )
    )
}
