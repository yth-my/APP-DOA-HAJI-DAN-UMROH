package com.doahajidanumroh.kmh.data.repository

import com.doahajidanumroh.kmh.data.model.PutaranDoa
import com.doahajidanumroh.kmh.data.model.TasbihPreset

object TasbihData {
    val presets: List<TasbihPreset> = listOf(
        TasbihPreset(
            id = "tawaf_7",
            title = "Putaran Thawaf (7 Putaran)",
            targetCount = 7,
            arabic = "بِسْمِ اللَّهِ وَاللَّهُ أَكْبَرُ، اللَّهُمَّ إِيمَانًا بِكَ وَتَصْدِيقًا بِكِتَابِكَ وَوَفَاءً بِعَهْدِكَ وَاتِّبَاعًا لِسُنَّةِ نَبِيِّكَ مُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ",
            latin = "Bismillāhi wallāhu akbar. Allāhumma īmānan bika wa tashdīqan bikitābika wa wafā'an bi'ahdika wattibā'an lisunnati nabiyyika Muhammadin shallallāhu 'alaihi wa sallam.",
            translation = "Dengan nama Allah dan Allah Maha Besar. Ya Allah, demi keimanan kepada-Mu, pembenaran terhadap kitab suci-Mu, penunaian janji dengan-Mu, dan kepatuhan mengikuti sunnah Nabi-Mu Muhammad SAW.",
            putaranDoas = listOf(
                PutaranDoa(
                    putaranNumber = 1,
                    title = "Doa Thawaf Putaran Ke-1",
                    subDetail = "Mulai dari garis Hajar Aswad menuju Rukun Yamani",
                    arabic = "سُبْحَانَ اللَّهِ وَالْحَمْدُ لِلَّهِ وَلَا إِلَهَ إِلَّا اللَّهُ وَاللَّهُ أَكْبَرُ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ الْعَلِيِّ الْعَظِيمِ. وَالصَّلَاةُ وَالسَّلَامُ عَلَى رَسُولِ اللَّهِ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ. اللَّهُمَّ إِيمَانًا بِكَ وَتَصْدِيقًا بِكِتَابِكَ، وَوَفَاءً بِعَهْدِكَ، وَاتِّبَاعًا لِسُنَّةِ نَبِيِّكَ مُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ. اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ وَالْمُعَافَاةَ الدَّائِمَةَ فِي الدِّينِ وَالدُّنْيَا وَالْآخِرَةِ، وَالْفَوْزَ بِالْجَنَّةِ وَالنَّجَاةَ مِنَ النَّارِ.",
                    latin = "Subhānallāhi wal-hamdu lillāhi wa lā ilāha illallāhu wallāhu akbar, wa lā haula wa lā quwwata illā billāhil-'aliyyil-'azhīm. Wash-shalātu was-salāmu 'alā rasūlillāh shallallāhu 'alaihi wa sallam. Allāhumma īmānan bika wa tashdīqan bikitābika, wa wafā'an bi'ahdika, wattibā'an lisunnati nabiyyika Muhammadin shallallāhu 'alaihi wa sallam. Allāhumma innī as'alukal-'afwa wal-'āfiyata wal-mu'āfātad-dā'imata fid-dīni wad-dunyā wal-ākhirah, wal-fauza bil-jannati wan-najāta minan-nār.",
                    translation = "Maha Suci Allah, segala puji bagi Allah, tiada Tuhan selain Allah, dan Allah Maha Besar. Tiada daya upaya dan kekuatan melainkan dengan pertolongan Allah Yang Maha Tinggi lagi Maha Agung. Selawat dan salam semoga tercurah atas Rasulullah SAW. Ya Allah, karena iman kepada-Mu, membenarkan kitab-Mu, setia memenuhi janji-Mu, dan mengikuti sunnah Nabi-Mu Muhammad SAW. Ya Allah, sesungguhnya aku memohon kepada-Mu ampunan, kesehatan jasmani, serta keselamatan yang kekal dalam agama, dunia, dan akhirat, juga memperoleh kemenangan surga dan selamat dari siksa api neraka."
                ),
                PutaranDoa(
                    putaranNumber = 2,
                    title = "Doa Thawaf Putaran Ke-2",
                    subDetail = "Melintasi rukun 'Iraqi & Syami menuju Rukun Yamani",
                    arabic = "اللَّهُمَّ إِنَّ هَذَا الْبَيْتَ بَيْتُكَ، وَالْحَرَمَ حَرَمُكَ، وَالْأَمْنَ أَمْنُكَ، وَالْعَبْدَ عَبْدُكَ، وَأَنَا عَبْدُكَ وَابْنُ عَبْدِكَ، وَهَذَا مَقَامُ الْعَائِذِ بِكَ مِنَ النَّارِ، فَحَرِّمْ لُحُومَنَا وَبَشَرَتَنَا عَلَى النَّارِ. اللَّهُمَّ حَبِّبْ إِلَيْنَا الْإِيمَانَ وَزَيِّنْهُ فِي قُلُوبِنَا، وَكَرِّهْ إِلَيْنَا الْكُفْرَ وَالْفُسُوقَ وَالْعِصْيَانَ وَاجْعَلْنَا مِنَ الرَّاشِدِينَ. اللَّهُمَّ قِنِي عَذَابَكَ يَوْمَ تَبْعَثُ عِبَادَكَ، اللَّهُمَّ ارْزُقْنِي الْجَنَّةَ بِغَيْرِ حِسَابٍ.",
                    latin = "Allāhumma inna hādzal-baita baituka, wal-harama haramuka, wal-amna amnuka, wal-'abda 'abduka, wa anā 'abduka wabnu 'abdika, wa hādzā maqāmul-'ā'idzi bika minan-nār, faharrim luhūmanā wa basyaratana 'alan-nār. Allāhumma habbib ilainal-īmāna wa zayyinhu fī qulūbinā, wa karrih ilainal-kufra wal-fusūqa wal-'ishyāna waj'alnā minar-rāsyidīn. Allāhumma qinī 'adzābaka yauma tab'atsu 'ibādak, Allāhummarzuqnil-jannata bighairi hisāb.",
                    translation = "Ya Allah, sesungguhnya Baitullah ini adalah rumah-Mu, tanah haram ini adalah tanah haram-Mu, keamanan ini adalah keamanan-Mu, dan segenap hamba adalah hamba-Mu. Aku adalah hamba-Mu dan anak dari hamba-Mu, dan tempat ini adalah tempat berlindungnya orang yang memohon perlindungan kepada-Mu dari azab neraka, maka haramkanlah daging kami dan kulit kami dari sentuhan api neraka. Ya Allah, tanamkanlah kecintaan beriman dalam kalbu kami dan hiasilah hati kami, serta bencilah kami terhadap kekafiran, kefasikan, dan kedurhakaan, jadikanlah kami hamba yang lurus terbimbing. Ya Allah, lindungilah aku dari azab-Mu pada hari hamba-hamba-Mu dibangkitkan, anugerahilah aku surga tanpa hisab."
                ),
                PutaranDoa(
                    putaranNumber = 3,
                    title = "Doa Thawaf Putaran Ke-3",
                    subDetail = "Tepat menghadap Hijir Ismail",
                    arabic = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الشَّكِّ وَالشِّرْكِ وَالشِّقَاقِ وَالنِّفَاقِ وَسُوءِ الْأَخْلَاقِ، وَسُوءِ الْمُنْقَلَبِ فِي الْمَالِ وَالْأَهْلِ وَالْوَلَدِ. اللَّهُمَّ إِنِّي أَسْأَلُكَ رِضَاكَ وَالْجَنَّةَ، وَأَعُوذُ بِكَ مِنْ سَخَطِكَ وَالنَّارِ. اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ فِتْنَةِ الْقَبْرِ، وَأَعُوذُ بِكَ مِنْ فِتْنَةِ الْمَحْيَا وَالْمَمَاتِ.",
                    latin = "Allāhumma innī a'ūdzu bika minasy-syakki wasy-syirki wasy-syiqāqi wan-nifāqi wa sū'il-akhlāq, wa sū'il-munqalabi fil-māli wal-ahli wal-walad. Allāhumma innī as'aluka ridhāka wal-jannah, wa a'ūdzu bika min sakhathika wan-nār. Allāhumma innī a'ūdzu bika min fitnatil-qabri, wa a'ūdzu bika min fitnatil-mahyā wal-mamāt.",
                    translation = "Ya Allah, sesungguhnya aku berlindung kepada-Mu dari keragu-raguan, syirik, perpecahan, kemunafikan, akhlak yang buruk, serta buruknya kepulangan pada harta, keluarga, dan keturunan. Ya Allah, sesungguhnya aku memohon keridaan-Mu dan surga-Mu, dan aku berlindung kepada-Mu dari murka-Mu dan siksa neraka. Ya Allah, aku berlindung kepada-Mu dari fitnah kubur, serta fitnah kehidupan dan kematian."
                ),
                PutaranDoa(
                    putaranNumber = 4,
                    title = "Doa Thawaf Putaran Ke-4",
                    subDetail = "Melintasi sisi utara Ka'bah",
                    arabic = "اللَّهُمَّ اجْعَلْهُ حَجًّا مَبْرُورًا، وَسَعْيًا مَشْكُورًا، وَذَنْبًا مَغْفُورًا، وَعَمَلًا صَالِحًا مَقْبُولًا، وَتِجَارَةً لَنْ تَبُورَ. يَا عَالِمَ مَا فِي الصُّدُورِ، أَخْرِجْنِي يَا اللَّهُ مِنَ الظُّلُمَاتِ إِلَى النُّورِ. اللَّهُمَّ إِنِّي أَسْأَلُكَ مُوجِبَاتِ رَحْمَتِكَ، وَعَزَائِمَ مَغْفِرَتِكَ، وَالسَّلَامَةَ مِنْ كُلِّ إِثْمٍ، وَالْغَنِيمَةَ مِنْ كُلِّ بِرٍّ، وَالْفَوْزَ بِالْجَنَّةِ، وَالنَّجَاةَ مِنَ النَّارِ.",
                    latin = "Allāhummaj'alhu hajjan mabrūrā, wa sa'yan masykūrā, wa dzanban maghfūrā, wa 'amalan shālihan maqbūlā, wa tijāratan lan tabūr. Yā 'ālima mā fish-shudūr, akhrijnī yā Allāhu minazh-zhulumāti ilan-nūr. Allāhumma innī as'aluka mūjibāti rahmatik, wa 'azā'ima maghfiratik, was-salāmata min kulli itsm, wal-ghanīmata min kulli birr, wal-fauza bil-jannah, wan-najāta minan-nār.",
                    translation = "Ya Allah, jadikanlah ibadah ini haji/umrah yang mabrur, sa'i yang disyukuri, dosa yang diampuni, amal saleh yang diterima, dan perniagaan yang tiada pernah merugi. Wahai Dzat Yang Maha Mengetahui apa yang tersimpan dalam dada, keluarkanlah aku ya Allah dari kegelapan menuju cahaya yang benderang. Ya Allah, aku memohon hal-hal yang mendatangkan rahmat-Mu, kepastian ampunan-Mu, keselamatan dari setiap dosa, keberuntungan dari setiap kebajikan, kejayaan masuk surga, dan keselamatan dari siksa neraka."
                ),
                PutaranDoa(
                    putaranNumber = 5,
                    title = "Doa Thawaf Putaran Ke-5",
                    subDetail = "Memasuki putaran kelima dengan penuh kekhusyukan",
                    arabic = "اللَّهُمَّ أَظِلَّنِي تَحْتَ ظِلِّ عَرْشِكَ يَوْمَ لَا ظِلَّ إِلَّا ظِلُّكَ، وَلَا بَاقِيَ إِلَّا وَجْهُكَ، وَاسْقِنِي مِنْ حَوْضِ نَبِيِّكَ مُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ شَرْبَةً هَنِيئَةً مَرِيئَةً لَا أَظْمَأُ بَعْدَهَا أَبَدًا. اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ خَيْرِ مَا سَأَلَكَ مِنْهُ نَبِيُّكَ مُحَمَّدٌ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ، وَأَعُوذُ بِكَ مِنْ شَرِّ مَا اسْتَعَاذَكَ مِنْهُ نَبِيُّكَ مُحَمَّدٌ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ.",
                    latin = "Allāhumma azhillanī tahta zhilli 'arsyika yauma lā zhilla illā zhilluk, wa lā bāqiya illā wajhuk, wasqinī min haudhi nabiyyika Muhammadin shallallāhu 'alaihi wa sallam syarbatan hanī'atan marī'atan lā azhma'u ba'dahā abadā. Allāhumma innī as'aluka min khairi mā sa'alaka minhu nabiyyuka Muhammadun shallallāhu 'alaihi wa sallam, wa a'ūdzu bika min syarri masta'ādzaka minhu nabiyyuka Muhammadun shallallāhu 'alaihi wa sallam.",
                    translation = "Ya Allah, naungilah aku di bawah naungan 'Arsy-Mu pada hari tiada naungan selain naungan-Mu, dan tiada yang kekal abadi melainkan wajah-Mu. Dan berilah aku minum dari telaga Nabi-Mu Muhammad SAW dengan seteguk minuman yang segar dan nikmat, yang sesudahnya aku tidak akan haus selama-lamanya. Ya Allah, sesungguhnya aku memohon kepada-Mu kebaikan sebagaimana yang dimohonkan oleh Nabi-Mu Muhammad SAW, dan aku berlindung kepada-Mu dari keburukan sebagaimana yang dimohonkan perlindungan oleh Nabi-Mu Muhammad SAW."
                ),
                PutaranDoa(
                    putaranNumber = 6,
                    title = "Doa Thawaf Putaran Ke-6",
                    subDetail = "Menuju penyelesaian thawaf",
                    arabic = "اللَّهُمَّ إِنَّ لَكَ عَلَيَّ حُقُوقًا كَثِيرَةً فِيمَا بَيْنِي وَبَيْنَكَ، وَحُقُوقًا كَثِيرَةً فِيمَا بَيْنِي وَبَيْنَ خَلْقِكَ. اللَّهُمَّ مَا كَانَ لَكَ مِنْهَا فَاغْفِرْهُ لِي، وَمَا كَانَ لِخَلْقِكَ فَتَحَمَّلْهُ عَنِّي، وَأَغْنِنِي بِحَلَالِكَ عَنْ حَرَامِكَ، وَبِطَاعَتِكَ عَنْ مَعْصِيَتِكَ، وَبِفَضْلِكَ عَمَّنْ سِوَاكَ، يَا وَاسِعَ الْمَغْفِرَةِ. اللَّهُمَّ إِنَّ بَيْتَكَ عَظِيمٌ، وَوَجْهَكَ كَرِيمٌ، وَأَنْتَ يَا اللَّهُ حَلِيمٌ كَرِيمٌ عَظِيمٌ تُحِبُّ الْعَفْوَ فَاعْفُ عَنِّي.",
                    latin = "Allāhumma inna laka 'alayya huqūqan katsīratan fīmā bainī wa bainak, wa huqūqan katsīratan fīmā bainī wa baina khalqik. Allāhumma mā kāna laka minhā faghfirhu lī, wa mā kāna likhalqika fatahammalhu 'annī, wa aghninī bihalālika 'an harāmik, wa bithā'atika 'an ma'shiyatik, wa bifadhlika 'amman siwāk, yā wāsi'al-maghfirah. Allāhumma inna baitaka 'azhīm, wa wajhaka karīm, wa anta yā Allāhu halīmun karīmun 'azhīmun tuhibbul-'afwa fa'fu 'annī.",
                    translation = "Ya Allah, sesungguhnya Engkau memiliki banyak hak atas diriku dalam urusan antara aku dengan-Mu, dan ada banyak kewajiban antara aku dengan makhluk-makhluk-Mu. Ya Allah, kewajiban apa pun yang menjadi hak-Mu maka ampunilah dosaku padanya, dan apa pun yang menjadi hak para makhluk-Mu maka tanggungkanlah dariku. Cukupkanlah aku dengan rezeki yang halal dari apa yang Engkau haramkan, limpahkanlah ketaatan dari kemaksiatan, dan kayakanlah aku dengan karunia-Mu daripada selain-Mu, wahai Dzat Yang Maha Luas Ampunan-Nya. Ya Allah, rumah-Mu sungguh agung, Dzat-Mu Maha Mulia, dan Engkau Penyantun, Maha Mulia lagi Maha Agung yang menyukai pemaafan, maka maafkanlah diriku."
                ),
                PutaranDoa(
                    putaranNumber = 7,
                    title = "Doa Thawaf Putaran Ke-7",
                    subDetail = "Putaran penutup thawaf menuju garis akhir Hajar Aswad",
                    arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ إِيمَانًا كَامِلًا، وَيَقِينًا صَادِقًا، وَرِزْقًا وَاسِعًا، وَقَلْبًا خَاشِعًا، وَلِسَانًا ذَاكِرًا، وَحَلَالًا طَيِّبًا، وَتَوْبَةً نَصُوحًا، وَتَوْبَةً قَبْلَ الْمَوْتِ، وَرَاحَةً عِنْدَ الْمَوْتِ، وَمَغْفِرَةً وَرَحْمَةً بَعْدَ الْمَوْتِ، وَالْعَفْوَ عِنْدَ الْحِسَابِ، وَالْفَوْزَ بِالْجَنَّةِ، وَالنَّجَاةَ مِنَ النَّارِ، بِرَحْمَتِكَ يَا عَزِيزُ يَا غَفَّارُ. رَبِّ زِدْنِي عِلْمًا وَأَلْحِقْنِي بِالصَّالِحِينَ.",
                    latin = "Allāhumma innī as'aluka īmānan kāmilā, wa yaqīnan shādiqā, wa rizqan wāsi'ā, wa qalban khāsyi'ā, wa lisānan dzākirā, wa halālan thayyibā, wa taubatan nashūhā, wa taubatan qablal-maut, wa rāhatan 'indal-maut, wa maghfiratan wa rahmatan ba'dal-maut, wal-'afwa 'indal-hisāb, wal-fauza bil-jannah, wan-najāta minan-nār, birahmatika yā 'azīzu yā ghaffār. Rabbi zidnī 'ilmā, wa alhiqnī bish-shālihīn.",
                    translation = "Ya Allah, aku memohon kepada-Mu keimanan yang sempurna, keyakinan yang sungguh-sungguh benar, kelapangan rezeki yang halal lagi baik, hati yang khusyuk, lisan yang senantiasa berdzikir, pertaubatan yang semurni-murninya (nasuha), taubat sebelum mati, ketenangan saat sakaratul maut, ampunan dan rahmat sesudah mati, pemaafan pada hari perhitungan amal, kemenangan surga, dan keselamatan dari azab neraka, dengan rahmat-Mu wahai Dzat Yang Maha Perkasa lagi Maha Pengampun. Wahai Tuhanku, tambahkanlah ilmu kepadaku dan masukkanlah aku ke dalam golongan orang-orang yang saleh."
                )
            ),
            specialDuaList = listOf(
                PutaranDoa(
                    putaranNumber = 0,
                    title = "Doa Antara Rukun Yamani & Hajar Aswad (Doa Sapu Jagad)",
                    subDetail = "Dibaca setiap putaran saat berada di antara Rukun Yamani dan Hajar Aswad",
                    arabic = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ، وَأَدْخِلْنَا الْجَنَّةَ مَعَ الْأَبْرَارِ، يَا عَزِيزُ يَا غَفَّارُ يَا رَبَّ الْعَالَمِينَ.",
                    latin = "Rabbanā ātinā fid-dunyā hasanah, wa fil-ākhirati hasanah, wa qinā 'adzāban-nār, wa adkhilnal-jannata ma'al-abrār, yā 'azīzu yā ghaffāru yā rabbal-'ālamīn.",
                    translation = "Ya Tuhan kami, berikanlah kami kebaikan di dunia dan kebaikan di akhirat, serta peliharalah kami dari siksa api neraka. Dan masukkanlah kami ke dalam surga bersama orang-orang yang berbakti, wahai Dzat Yang Maha Perkasa, Maha Pengampun, Tuhan semesta alam."
                ),
                PutaranDoa(
                    putaranNumber = 0,
                    title = "Doa Salat Sunnah di Belakang Maqam Ibrahim",
                    subDetail = "Dibaca sesudah salat 2 rakaat di belakang Maqam Ibrahim",
                    arabic = "اللَّهُمَّ إِنَّكَ تَعْلَمُ سِرِّي وَعَلَانِيَتِي فَاقْبَلْ مَعْذِرَتِي، وَتَعْلَمُ حَاجَتِي فَأَعْطِنِي سُؤْلِي، وَتَعْلَمُ مَا فِي نَفْسِي فَاغْفِرْ لِي ذُنُوبِي. اللَّهُمَّ إِنِّي أَسْأَلُكَ إِيمَانًا يُبَاشِرُ قَلْبِي، وَيَقِينًا صَادِقًا حَتَّى أَعْلَمَ أَنَّهُ لَنْ يُصِيبَنِي إِلَّا مَا كَتَبْتَ لِي، وَرِضًا بِمَا قَسَمْتَ لِي يَا أَرْحَمَ الرَّاحِمِينَ.",
                    latin = "Allāhumma innaka ta'lamu sirrī wa 'alāniyatī faqbal ma'dziratī, wa ta'lamu hājatī fa'thinī su'lī, wa ta'lamu mā fī nafsī faghfir lī dzunūbī. Allāhumma innī as'aluka īmānan yubāsyiru qalbī, wa yaqīnan shādiqan hattā a'lama annahū lan yushībanī illā mā katabta lī, wa ridhan bimā qasamta lī yā arhamar-rāhimīn.",
                    translation = "Ya Allah, sesungguhnya Engkau mengetahui rahasia dan lahiriahku, maka terimalah pengakuanku. Engkau mengetahui segala hajat kebutuhanku, maka penuhilah permintaanku. Engkau mengetahui apa yang ada di dalam jiwaku, maka ampunilah segenap dosaku. Ya Allah, aku memohon keimanan yang meresap ke dalam lubuk hatiku, keyakinan sejati hingga aku menyadari tiada yang menimpaku melainkan apa yang telah Engkau tetapkan untukku, serta keridaan atas apa yang Engkau bagikan kepadaku wahai Yang Maha Pengasih dari segala yang berbelas kasih."
                ),
                PutaranDoa(
                    putaranNumber = 0,
                    title = "Doa Meminum Air Zamzam",
                    subDetail = "Dibaca sambil berdiri menghadap kiblat saat minum zamzam",
                    arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا وَاسِعًا، وَشِفَاءً مِنْ كُلِّ دَاءٍ وَسَقَمٍ، بِرَحْمَتِكَ يَا أَرْحَمَ الرَّاحِمِينَ.",
                    latin = "Allāhumma innī as'aluka 'ilman nāfi'ā, wa rizqan wāsi'ā, wa syifā'an min kulli dā'in wa saqam, birahmatika yā arhamar-rāhimīn.",
                    translation = "Ya Allah, sesungguhnya aku memohon kepada-Mu ilmu yang bermanfaat, rezeki yang lapang, dan kesembuhan dari segala penyakit maupun rasa sakit, dengan rahmat-Mu wahai Tuhan Yang Maha Pengasih."
                )
            )
        ),
        TasbihPreset(
            id = "sai_7",
            title = "Putaran Sa'i (7 Putaran)",
            targetCount = 7,
            arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ. رَبِّ اغْفِرْ وَارْحَمْ وَتَجَاوَزْ عَمَّا تَعْلَمُ، إِنَّكَ أَنْتَ الْأَعَزُّ الْأَكْرَمُ",
            latin = "Allāhu Akbar, Allāhu Akbar, Allāhu Akbar, wa lillāhil-hamd. Rabbighfir warham wa tajāwaz 'ammā ta'lam, innaka antal-a'azzul-akram.",
            translation = "Allah Maha Besar, segala puji bagi Allah. Wahai Tuhanku, ampunilah, sayangilah, dan maafkanlah apa yang Engkau ketahui, sesungguhnya Engkau Maha Perkasa lagi Maha Mulia.",
            putaranDoas = listOf(
                PutaranDoa(
                    putaranNumber = 1,
                    title = "Doa Sa'i Putaran Ke-1",
                    subDetail = "Dari Bukit Shafa menuju Bukit Marwah",
                    arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، كَبِيرًا وَالْحَمْدُ لِلَّهِ كَثِيرًا. اللَّهُمَّ حَبِّبْ إِلَيْنَا الْإِيمَانَ وَزَيِّنْهُ فِي قُلُوبِنَا، وَكَرِّهْ إِلَيْنَا الْكُفْرَ وَالْفُسُوقَ وَالْعِصْيَانَ، وَاجْعَلْنَا مِنَ الرَّاشِدِينَ. اللَّهُمَّ إِنِّي أَسْأَلُكَ الْفَوْزَ بِالْجَنَّةِ وَالنَّجَاةَ مِنَ النَّارِ.",
                    latin = "Allāhu Akbar, Allāhu Akbar, Allāhu Akbar, kabīran wal-hamdu lillāhi katsīrā. Allāhumma habbib ilainal-īmāna wa zayyinhu fī qulūbinā, wa karrih ilainal-kufra wal-fusūqa wal-'ishyān, waj'alnā minar-rāsyidīn. Allāhumma innī as'alukal-fauza bil-jannati wan-najāta minan-nār.",
                    translation = "Allah Maha Besar, Allah Maha Besar, Allah Maha Besar seraya bertakbir setinggi-tingginya, dan segala puji bagi Allah sebanyak-banyaknya. Ya Allah, tanamkanlah kecintaan kepada iman dalam kalbu kami dan hiasilah hati kami, jadikanlah kami benci kepada kekafiran, kefasikan, dan kedurhakaan, dan jadikanlah kami termasuk golongan orang yang lurus terbimbing. Ya Allah, aku memohon keberuntungan surga dan keselamatan dari api neraka."
                ),
                PutaranDoa(
                    putaranNumber = 2,
                    title = "Doa Sa'i Putaran Ke-2",
                    subDetail = "Dari Bukit Marwah kembali menuju Bukit Shafa",
                    arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ. اللَّهُمَّ رَبَّنَا تَقَبَّلْ مِنَّا وَعَافِنَا وَاعْفُ عَنَّا، وَعَلَى طَاعَتِكَ وَشُكْرِكَ أَعِنَّا، وَعَلَى غَيْرِكَ لَا تَكِلْنَا، وَعَلَى الْإِيمَانِ وَالْإِسْلَامِ الْكَامِلِ جَمِيعًا تَوَفَّنَا، وَأَنْتَ رَاضٍ عَنَّا. اللَّهُمَّ ارْحَمْنَا بِتَرْكِ الْمَعَاصِي أَبَدًا مَا أَبْقَيْتَنَا.",
                    latin = "Allāhu Akbar, Allāhu Akbar, Allāhu Akbar, wa lillāhil-hamd. Allāhumma rabbanā taqabbal minnā wa 'āfinā wa'fu 'annā, wa 'alā thā'atika wa syukrika a'innā, wa 'alā ghairika lā takilnā, wa 'alal-īmāni wal-islāmil-kāmili jamī'an tawaffanā, wa anta rādhin 'annā. Allāhummar-hamnā bitarkil-ma'āshī abadan mā abqaitanā.",
                    translation = "Allah Maha Besar, Allah Maha Besar, Allah Maha Besar, dan segala puji bagi Allah. Ya Allah Tuhan kami, terimalah ibadah kami, berilah kami keafiatan dan maafkanlah kami, bantulah kami untuk selalu taat dan bersyukur kepada-Mu, janganlah Engkau serahkan kami kepada selain-Mu, dan wafatkanlah kami sekalian dalam keimanan serta Islam yang sempurna sedangkan Engkau rida kepada kami. Ya Allah sayangilah kami untuk menjauhi kemaksiatan selama Engkau hidupkan kami."
                ),
                PutaranDoa(
                    putaranNumber = 3,
                    title = "Doa Sa'i Putaran Ke-3",
                    subDetail = "Dari Bukit Shafa menuju Bukit Marwah",
                    arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ. رَبِّ اغْفِرْ وَارْحَمْ وَتَجَاوَزْ عَمَّا تَعْلَمُ، إِنَّكَ أَنْتَ الْأَعَزُّ الْأَكْرَمُ. اللَّهُمَّ إِنِّي أَسْأَلُكَ الْهُدَى وَالتُّقَى وَالْعَفَافَ وَالْغِنَى، وَأَعِنِّي عَلَى ذِكْرِكَ وَشُكْرِكَ وَحُسْنِ عِبَادَتِكَ، وَتَقَبَّلْ مِنِّي خَيْرَ مَا عَمِلْتُ.",
                    latin = "Allāhu Akbar, Allāhu Akbar, Allāhu Akbar, wa lillāhil-hamd. Rabbighfir warham wa tajāwaz 'ammā ta'lam, innaka antal-a'azzul-akram. Allāhumma innī as'alukal-hudā wat-tuqā wal-'afāfa wal-ghinā, wa a'innī 'alā dzikrika wa syukrika wa husni 'ibādatik, wa taqabbal minnī khaira mā 'amiltu.",
                    translation = "Allah Maha Besar, Allah Maha Besar, Allah Maha Besar, segala puji bagi Allah. Wahai Tuhanku, ampunilah, sayangilah, dan maafkanlah apa yang Engkau ketahui, sesungguhnya Engkau Maha Perkasa lagi Maha Mulia. Ya Allah, aku memohon kepada-Mu petunjuk, ketakwaan, kesucian diri, dan kecukupan, tolonglah aku dalam berdzikir, bersyukur, serta beribadah dengan baik kepada-Mu, dan terimalah dariku amal terbaik yang telah kukerjakan."
                ),
                PutaranDoa(
                    putaranNumber = 4,
                    title = "Doa Sa'i Putaran Ke-4",
                    subDetail = "Dari Bukit Marwah kembali menuju Bukit Shafa",
                    arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ. اللَّهُمَّ اجْعَلْهُ حَجًّا مَبْرُورًا، وَسَعْيًا مَشْكُورًا، وَذَنْبًا مَغْفُورًا، وَعَمَلًا صَالِحًا مَقْبُولًا، وَتِجَارَةً لَنْ تَبُورَ. يَا مُقَلِّبَ الْقُلُوبِ ثَبِّتْ قَلْبِي عَلَى دِينِكَ، اللَّهُمَّ إِنِّي أَسْأَلُكَ مُوجِبَاتِ رَحْمَتِكَ، وَعَزَائِمَ مَغْفِرَتِكَ، وَالسَّلَامَةَ مِنْ كُلِّ إِثْمٍ، وَالْغَنِيمَةَ مِنْ كُلِّ بِرٍّ.",
                    latin = "Allāhumma aj'alhu hajjan mabrūrā, wa sa'yan masykūrā, wa dzanban maghfūrā, wa 'amalan shālihan maqbūlā, wa tijāratan lan tabūr. Yā muqallibal-qulūbi tsabbit qalbī 'alā dīnik, Allāhumma innī as'aluka mūjibāti rahmatik, wa 'azā'ima maghfiratik, was-salāmata min kulli itsm, wal-ghanīmata min kulli birr.",
                    translation = "Allah Maha Besar, Allah Maha Besar, Allah Maha Besar, segala puji bagi Allah. Ya Allah, jadikanlah ibadah ini haji/umrah yang mabrur, sa'i yang disyukuri, dosa yang diampuni, amal saleh yang diterima, dan perniagaan yang tak akan merugi. Wahai Dzat Yang Membolak-balikkan hati teguhkanlah hatiku di atas agama-Mu. Ya Allah, aku memohon segala penyebab rahmat-Mu dan kepastian pengampunan-Mu, keselamatan dari tiap dosa, dan keuntungan dari tiap kebajikan."
                ),
                PutaranDoa(
                    putaranNumber = 5,
                    title = "Doa Sa'i Putaran Ke-5",
                    subDetail = "Dari Bukit Shafa menuju Bukit Marwah",
                    arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ. اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنَ الْخَيْرِ كُلِّهِ عَاجِلِهِ وَآجِلِهِ، مَا عَلِمْتُ مِنْهُ وَمَا لَمْ أَعْلَمْ، وَأَعُوذُ بِكَ مِنَ الشَّرِّ كُلِّهِ عَاجِلِهِ وَآجِلِهِ، مَا عَلِمْتُ مِنْهُ وَمَا لَمْ أَعْلَمْ. اللَّهُمَّ اغْفِرْ لَنَا ذُنُوبَنَا وَإِسْرَافَنَا فِي أَمْرِنَا، وَثَبِّتْ أَقْدَامَنَا وَانْصُرْنَا عَلَى الْقَوْمِ الْكَافِرِينَ.",
                    latin = "Allāhumma innī as'aluka minal-khairi kullihī 'ājilihī wa ājilih, mā 'alimtu minhu wa mā lam a'lam, wa a'ūdzu bika minasy-syarri kullihī 'ājilihī wa ājilih, mā 'alimtu minhu wa mā lam a'lam. Allāhummagh-fir lanā dzunūbanā wa isrāfanā fī amrinā, wa tsabbit aqdāmanā wanshurnā 'alal-qaumil-kāfirīn.",
                    translation = "Allah Maha Besar, Allah Maha Besar, Allah Maha Besar, segala puji bagi Allah. Ya Allah, aku memohon kepada-Mu kebaikan seluruhnya baik yang segera (dunia) maupun tertunda (akhirat), yang kuketahui dan yang belum kuketahui. Dan aku berlindung kepada-Mu dari segala keburukan yang segera maupun tertunda. Ya Allah, ampunilah dosa-dosa kami dan kelalaian kami, kokohkanlah langkah kami dan tolonglah kami dalam kebenaran."
                ),
                PutaranDoa(
                    putaranNumber = 6,
                    title = "Doa Sa'i Putaran Ke-6",
                    subDetail = "Dari Bukit Marwah kembali menuju Bukit Shafa",
                    arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ. اللَّهُمَّ إِنِّي أَسْأَلُكَ فِعْلَ الْخَيْرَاتِ، وَتَرْكَ الْمُنْكَرَاتِ، وَحُبَّ الْمَسَاكِينِ، وَأَنْ تَغْفِرَ لِي وَتَرْحَمَنِي، وَإِذَا أَرَدْتَ بِقَوْمٍ فِتْنَةً فَاقْبِضْنِي إِلَيْكَ غَيْرَ مَفْتُونٍ. اللَّهُمَّ أَعْتِقْ رِقَابَنَا مِنَ النَّارِ، وَأَدْخِلْنَا الْجَنَّةَ بِسَلَامٍ.",
                    latin = "Allāhumma innī as'aluka fi'lal-khairāt, wa tarkal-munkarāt, wa hubbal-masākīn, wa an taghfira lī wa tarhamanī, wa idzā aradta biqaumin fitnatan faqbídhnī ilaika ghaira maftūn. Allāhumma a'tiq riqābanā minan-nār, wa adkhilnal-jannata bisalām.",
                    translation = "Allah Maha Besar, Allah Maha Besar, Allah Maha Besar, segala puji bagi Allah. Ya Allah, aku memohon perbuatan-perbuatan kebajikan, meninggalkan kemungkaran, mencintai orang-orang miskin, dan agar Engkau mengampuni serta menyayangiku. Jika Engkau menghendaki fitnah bagi suatu kaum, maka wafatkanlah aku kepada-Mu tanpa tertimpa fitnah. Ya Allah, bebaskanlah tengkuk kami dari siksa api neraka, dan masukkanlah kami ke dalam surga dengan penuh keselamatan."
                ),
                PutaranDoa(
                    putaranNumber = 7,
                    title = "Doa Sa'i Putaran Ke-7",
                    subDetail = "Putaran penutup Sa'i tiba di Bukit Marwah untuk Tahallul",
                    arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ كَبِيرًا، وَالْحَمْدُ لِلَّهِ كَثِيرًا. رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ. رَبَّنَا تَقَبَّلْ مِنَّا إِنَّكَ أَنْتَ السَّمِيعُ الْعَلِيمُ، وَتُبْ عَلَيْنَا إِنَّكَ أَنْتَ التَّوَّابُ الرَّحِيمُ. اللَّهُمَّ يَسِّرْ لَنَا الْيُسْرَى وَجَنِّبْنَا الْعُسْرَى، وَاغْفِرْ لَنَا فِي الْآخِرَةِ وَالْأُولَى.",
                    latin = "Allāhu Akbar, Allāhu Akbar, Allāhu Akbar kabīrā, wal-hamdu lillāhi katsīrā. Rabbanā ātinā fid-dunyā hasanah, wa fil-ākhirati hasanah, wa qinā 'adzāban-nār. Rabbanā taqabbal minnā innaka antas-samī'ul-'alīm, wa tub 'alainā innaka antat-tawwābur-rahīm. Allāhumma yassir lanal-yusrā wa jannibnal-'usrā, waghfir lanā fil-ākhirati wal-ūlā.",
                    translation = "Allah Maha Besar, Allah Maha Besar, Allah Maha Besar seraya bertakbir setinggi-tingginya, dan segala puji bagi Allah sebanyak-banyaknya. Ya Tuhan kami, berikanlah kami kebaikan di dunia dan kebaikan di akhirat, dan lindungilah kami dari siksa api neraka. Ya Tuhan kami, terimalah amal ibadah dari kami sungguh Engkau Maha Mendengar lagi Maha Mengetahui, dan ampunilah taubat kami sesungguhnya Engkau Maha Penerima Taubat lagi Maha Penyayang. Ya Allah mudahkanlah bagi kami segala kemudahan dan jauhkanlah kami dari kesukaran."
                )
            ),
            specialDuaList = listOf(
                PutaranDoa(
                    putaranNumber = 0,
                    title = "Doa di Atas Bukit Shafa Menghadap Ka'bah",
                    subDetail = "Dibaca 3x di awal sa'i di atas Bukit Shafa sebelum mulai berjalan",
                    arabic = "أَبْدَأُ بِمَا بَدَأَ اللَّهُ بِهِ وَرَسُولُهُ. إِنَّ الصَّفَا وَالْمَرْوَةَ مِنْ شَعَائِرِ اللَّهِ. اللَّهُ أَكْبَرُ، اللَّهُ أَكْبَرُ، اللَّهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ. لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ يُحْيِي وَيُمِيتُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ. لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ، أَنْجَزَ وَعْدَهُ، وَنَصَرَ عَبْدَهُ، وَهَزَمَ الْأَحْزَابَ وَحْدَهُ.",
                    latin = "Abda'u bimā bada'allāhu bihī wa rasūluh. Innash-shafā wal-marwata min sya'ā'irillāh. Allāhu Akbar, Allāhu Akbar, Allāhu Akbar, wa lillāhil-hamd. Lā ilāha illallāhu wahdahū lā syarīka lah, lahul-mulku wa lahul-hamdu yuhyī wa yumītu wa huwa 'alā kulli syai'in qadīr. Lā ilāha illallāhu wahdah, anjaza wa'dah, wa nashara 'abdah, wa hazamal-ahzāba wahdah.",
                    translation = "Aku memulai dengan apa yang dimulai oleh Allah dan Rasul-Nya. Sesungguhnya Shafa dan Marwah adalah sebagian dari syiar Allah (QS. Al-Baqarah: 158). Allah Maha Besar, Allah Maha Besar, Allah Maha Besar, dan bagi Allah segala puji. Tiada Tuhan selain Allah Yang Maha Esa, tiada sekutu bagi-Nya. Bagi-Nya segala kerajaan dan pujian, Yang menghidupkan dan mematikan, dan Dia Maha Kuasa atas segala sesuatu. Tiada Tuhan selain Allah semata, yang menepati janji-Nya, memenangkan hamba-Nya, dan mengalahkan golongan musuh sendirian."
                ),
                PutaranDoa(
                    putaranNumber = 0,
                    title = "Doa Antara Dua Pilar Lampu Hijau (Lari Kecil)",
                    subDetail = "Dibaca saat melintasi pilar berlampu hijau di Mas'a",
                    arabic = "رَبِّ اغْفِرْ وَارْحَمْ، وَاعْفُ وَتَكَرَّمْ، وَتَجَاوَزْ عَمَّا تَعْلَمُ، إِنَّكَ تَعْلَمُ مَا لَا نَعْلَمُ، إِنَّكَ أَنْتَ اللَّهُ الْأَعَزُّ الْأَكْرَمُ.",
                    latin = "Rabbighfir warham, wa'fu wa takarram, wa tajāwaz 'ammā ta'lam, innaka ta'lamu mā lā na'lam, innaka antallāhul-a'azzul-akram.",
                    translation = "Wahai Tuhanku, ampunilah, sayangilah, maafkanlah, muliakanlah, dan hapuskanlah apa-apa kesalahan yang Engkau ketahui. Sesungguhnya Engkau mengetahui apa yang tidak kami ketahui, sesungguhnya Engkau adalah Allah Yang Maha Perkasa lagi Maha Mulia."
                ),
                PutaranDoa(
                    putaranNumber = 0,
                    title = "Doa Selesai Sa'i di Bukit Marwah",
                    subDetail = "Dibaca setelah menyelesaikan putaran ke-7 di Bukit Marwah sebelum bercukur (Tahallul)",
                    arabic = "اللَّهُمَّ رَبَّنَا تَقَبَّلْ مِنَّا، وَعَافِنَا وَاعْفُ عَنَّا، وَعَلَى طَاعَتِكَ وَشُكْرِكَ أَعِنَّا، وَلَا تَكِلْنَا إِلَى أَنْفُسِنَا طَرْفَةَ عَيْنٍ. اللَّهُمَّ اخْتِمْ بِالصَّالِحَاتِ أَعْمَالَنَا، وَبَلِّغْنَا مِمَّا يُرْضِيكَ آمَالَنَا، وَتَوَفَّنَا مُسْلِمِينَ مُؤْمِنِينَ، يَا أَرْحَمَ الرَّاحِمِينَ.",
                    latin = "Allāhumma rabbanā taqabbal minnā, wa 'āfinā wa'fu 'annā, wa 'alā thā'atika wa syukrika a'innā, wa lā takilnā ilā anfusinā tharfata 'ain. Allāhumma-khtim bish-shālihāti a'mālanā, wa ballighnā mimmā yurdhīka āmālanā, wa tawaffanā muslimīna mu'minīn, yā arhamar-rāhimīn.",
                    translation = "Ya Allah Tuhan kami, terimalah amal dari kami, sehatkanlah kami, maafkanlah kesalahan kami, tolonglah kami untuk senantiasa taat dan bersyukur kepada-Mu, dan janganlah Engkau serahkan urusan kami kepada diri kami sendiri walau sekejap mata. Ya Allah sudahi segala amal kami dengan kebaikan saleh, sampaikanlah cita-cita kami yang Engkau ridai, dan wafatkanlah kami dalam keadaan berserah diri lagi beriman wahai Yang Maha Penyayang."
                ),
                PutaranDoa(
                    putaranNumber = 0,
                    title = "Doa Tahallul (Menggunting / Mencukur Rambut)",
                    subDetail = "Dibaca di Bukit Marwah saat menggunting minimal 3 helai rambut (pria lebih utama gundul, wanita 1 ruas jari ± 2 cm)",
                    arabic = "اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، اللهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ. اللَّهُمَّ هَذِهِ نَاصِيَتِي فَتَقَبَّلْ مِنِّي وَاغْفِرْ لِي ذُنُوبِي. اللَّهُمَّ اغْفِرْ لِلْمُحَلِّقِينَ وَالْمُقَصِّرِينَ يَا وَاسِعَ الْمَغْفِرَةِ. الْحَمْدُ لِلَّهِ الَّذِي قَضَى عَنَّا مَنَاسِكَنَا.",
                    latin = "Allāhu Akbar, Allāhu Akbar, Allāhu Akbar, wa lillāhil-hamd. Allāhumma hādzihī nāshiyatī fataqabbal minnī waghfir lī dzunūbī. Allāhummagh-fir lil-muhalliqīna wal-muqash-shirīna yā wāsi'al-maghfirah. Alhamdu lillāhil-ladzī qadhā 'annā manāsikanā.",
                    translation = "Allah Maha Besar, Allah Maha Besar, Allah Maha Besar, segala puji bagi Allah. Ya Allah, inilah ubun-ubun rambutku, maka terimalah dariku dan ampunilah dosa-dosaku. Ya Allah, ampunilah orang-orang yang mencukur gundul rambutnya dan orang-orang yang memendekkan rambutnya, wahai Dzat Yang Maha Luas Ampunan-Nya. Segala puji bagi Allah yang telah menyelesaikan manasik kami."
                )
            )
        ),
        TasbihPreset(
            id = "talbiyah_repeat",
            title = "Kalimat Talbiyah",
            targetCount = 33,
            arabic = "لَبَّيْكَ اللَّهُمَّ لَبَّيْكَ، لَبَّيْكَ لَا شَرِيكَ لَكَ لَبَّيْكَ، إِنَّ الْحَمْدَ وَالنِّعْمَةَ لَكَ وَالْمُلْكَ، لَا شَرِيكَ لَكَ",
            latin = "Labbaikallāhumma labbaīk, labbaīka lā syarīka laka labbaīk, innal-hamda wan-ni'mata laka wal-mulk, lā syarīka lak.",
            translation = "Aku datang memenuhi panggilan-Mu ya Allah, tiada sekutu bagi-Mu. Segala puji, kenikmatan, dan kekuasaan adalah kepunyaan-Mu."
        ),
        TasbihPreset(
            id = "jumrah_7",
            title = "Melontar Kerikil Jumrah (7x)",
            targetCount = 7,
            arabic = "بِسْمِ اللَّهِ، وَاللَّهُ أَكْبَرُ، رَغْمًا لِلشَّيْطَانِ وَرِضًا لِلرَّحْمَنِ",
            latin = "Bismillāhi wallāhu akbar, raghman lisysyathān wa ridhan lir-rahmān.",
            translation = "Dengan nama Allah dan Allah Maha Besar, mengutuk setan dan mengharap ridha Allah Yang Maha Pengasih."
        ),
        TasbihPreset(
            id = "dzikir_arafah",
            title = "Dzikir Utama Hari Arafah",
            targetCount = 100,
            arabic = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            latin = "Lā ilāha illallāhu wahdahū lā syarīka lah, lahul-mulku wa lahul-hamdu, wa huwa 'alā kulli syai'in qadīr.",
            translation = "Tiada Tuhan selain Allah semata, tiada sekutu bagi-Nya. Milik-Nya segenap kerajaan dan pujian, dan Dia Maha Kuasa atas segala sesuatu."
        ),
        TasbihPreset(
            id = "tasbih_umum",
            title = "Tasbih, Tahmid, & Takbir",
            targetCount = 33,
            arabic = "سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَاللَّهُ أَكْبَرُ",
            latin = "Subhānallāh, wal-hamdu lillāh, wallāhu akbar.",
            translation = "Maha Suci Allah, segala puji bagi Allah, dan Allah Maha Besar."
        )
    )
}
