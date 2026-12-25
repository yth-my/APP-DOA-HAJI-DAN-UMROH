package com.doahajidanumroh.kmh.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.doahajidanumroh.kmh.R
import com.doahajidanumroh.kmh.data.model.Chapter
import com.doahajidanumroh.kmh.data.model.DoaItem
import com.doahajidanumroh.kmh.ui.components.ChapterTataCaraCard
import com.doahajidanumroh.kmh.ui.components.DoaCard
import com.doahajidanumroh.kmh.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    chapters: List<Chapter>,
    allDoas: List<DoaItem>,
    searchQuery: String,
    searchResults: List<DoaItem>,
    bookmarkIds: List<String>,
    showOnlySaved: Boolean,
    selectedChapterId: String?,
    expandedTranslationIds: Set<String>,
    arabicFontSize: Float,
    isDarkMode: Boolean,
    downloadedAudioIds: Set<String> = emptySet(),
    downloadingAudioProgress: Map<String, Float> = emptyMap(),
    activePlayingDoaId: String? = null,
    isPlayingAudio: Boolean = false,
    audioProgress: Float = 0f,
    onSearchChange: (String) -> Unit,
    onToggleShowOnlySaved: () -> Unit,
    onSelectChapterFilter: (String?) -> Unit,
    onToggleTranslation: (String) -> Unit,
    onDoaClick: (String) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onDownloadAudio: (String) -> Unit = {},
    onDeleteAudio: (String) -> Unit = {},
    onTogglePlayAudio: (String) -> Unit = {},
    getAudioFileSize: (String) -> String = { "1.2 MB" },
    getAudioDuration: (String) -> String = { "0:45" },
    onOpenFontSizeDialog: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onOpenInfoDialog: () -> Unit,
    onChapterClick: (String) -> Unit = {}
) {
    var showDaftarIsiDialog by remember { mutableStateOf(false) }

    // Menu Manasik khusus bab manasik haji-umroh (BAB I-XII).
    // Bab XIII-XIX (doa pilihan/Khulashoh) hanya tampil di tab Doa Pilihan.
    val manasikRoman = setOf(
        "BAB I", "BAB II", "BAB III", "BAB IV", "BAB V", "BAB VI",
        "BAB VII", "BAB VIII", "BAB IX", "BAB X", "BAB XI", "BAB XII"
    )
    val manasikChapters = remember(chapters) {
        chapters.filter { it.romanNumber.trim() in manasikRoman }
            .ifEmpty { chapters.take(12) }
    }
    val manasikChapterIds = remember(manasikChapters) { manasikChapters.map { it.id }.toSet() }

    val selectedChapter = remember(manasikChapters, selectedChapterId) {
        manasikChapters.find { it.id == selectedChapterId }
    }

    // Filter displayed doas (selalu hanya bab manasik I-XII di menu ini)
    val displayedDoas = when {
        searchQuery.isNotBlank() -> searchResults.filter { it.chapterId in manasikChapterIds }
        showOnlySaved -> allDoas.filter { bookmarkIds.contains(it.id) && it.chapterId in manasikChapterIds }
        selectedChapterId != null -> allDoas.filter { it.chapterId == selectedChapterId && it.chapterId in manasikChapterIds }
        else -> allDoas.filter { it.chapterId in manasikChapterIds }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Ikon sama dengan ikon aplikasi (launcher), latar putih
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color.White)
                                .border(1.dp, GoldPrimary, RoundedCornerShape(10.dp))
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_launcher_art),
                                contentDescription = "Ikon aplikasi Manasik Haji & Umroh",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        Column {
                            Text(
                                text = "Manasik Haji & Umroh",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "KHM Annahdiyah",
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldDark,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                },
                actions = {
                    // Font size adjuster icon (TT)
                    IconButton(
                        onClick = onOpenFontSizeDialog,
                        modifier = Modifier.testTag("action_font_size")
                    ) {
                        Icon(
                            imageVector = Icons.Default.FormatSize,
                            contentDescription = "Ukuran Huruf Arab",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Dark / Light Mode Toggle icon (Moon / Sun)
                    IconButton(
                        onClick = onToggleDarkMode,
                        modifier = Modifier.testTag("action_theme_toggle")
                    ) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = if (isDarkMode) "Tema Terang" else "Tema Gelap",
                            tint = if (isDarkMode) GoldLight else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Info icon
                    IconButton(
                        onClick = onOpenInfoDialog,
                        modifier = Modifier.testTag("action_info")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Tentang Aplikasi & KHM",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // STICKY FILTER BAR: Tetap berada di atas ketika list doa di-scroll
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    // Search Bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = {
                            Text(
                                text = "Cari doa atau tata cara (misal: tahallul, wukuf, ihram)...",
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Cari Doa",
                                tint = Emerald800
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { onSearchChange("") },
                                    modifier = Modifier.testTag("btn_clear_search")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Clear,
                                        contentDescription = "Hapus Pencarian"
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Emerald800,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 2.dp)
                            .testTag("search_doa_input")
                    )

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Chip 1: [🔖 Tersimpan (X)]
                        item {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (showOnlySaved) Emerald800 else MaterialTheme.colorScheme.surface,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .border(
                                        width = 1.dp,
                                        color = if (showOnlySaved) Emerald800 else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onToggleShowOnlySaved() }
                                    .testTag("chip_saved")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Bookmark,
                                        contentDescription = null,
                                        tint = if (showOnlySaved) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "Tersimpan (${allDoas.count { bookmarkIds.contains(it.id) && it.chapterId in manasikChapterIds }})",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (showOnlySaved) Color.White else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        // Chip 2: [📖 Daftar Isi]
                        item {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (selectedChapterId == null && !showOnlySaved && searchQuery.isBlank()) Emerald800 else MaterialTheme.colorScheme.surface,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .border(
                                        width = 1.dp,
                                        color = if (selectedChapterId == null && !showOnlySaved && searchQuery.isBlank()) Emerald800 else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { showDaftarIsiDialog = true }
                                    .testTag("chip_daftar_isi")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                        contentDescription = null,
                                        tint = if (selectedChapterId == null && !showOnlySaved && searchQuery.isBlank()) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "Daftar Isi (${manasikChapters.size} Bab)",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (selectedChapterId == null && !showOnlySaved && searchQuery.isBlank()) Color.White else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        // Chapter Chips: [BAB I. ...], [BAB VIII. Tata Cara & Doa Tahallul], etc.
                        items(manasikChapters, key = { it.id }) { chapter ->
                            val isSelected = selectedChapterId == chapter.id
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.surface,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .border(
                                        width = 1.dp,
                                        color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable {
                                        if (isSelected) onSelectChapterFilter(null)
                                        else onSelectChapterFilter(chapter.id)
                                    }
                                    .testTag("chip_chapter_${chapter.id}")
                            ) {
                                Text(
                                    text = "${chapter.romanNumber}: ${chapter.title}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }

                    // Active Filter Indicator Banner
                    if (showOnlySaved || selectedChapterId != null || searchQuery.isNotBlank()) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = when {
                                    searchQuery.isNotBlank() -> "Hasil Pencarian \"${searchQuery.trim()}\" (${displayedDoas.size})"
                                    showOnlySaved -> "Menampilkan Doa Tersimpan (${displayedDoas.size})"
                                    else -> "${selectedChapter?.romanNumber ?: ""}: ${selectedChapter?.title ?: ""}"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = Emerald800,
                                modifier = Modifier.weight(1f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            Text(
                                text = "Reset",
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldDark,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clickable {
                                        onSearchChange("")
                                        if (showOnlySaved) onToggleShowOnlySaved()
                                        onSelectChapterFilter(null)
                                    }
                                    .padding(horizontal = 8.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            // TAMPILAN AWAL: LIST MENU UTAMA MANASIK (khusus BAB I-XII)
            val isMainMenu = searchQuery.isBlank() && !showOnlySaved && selectedChapterId == null
            if (isMainMenu) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Text(
                            text = "Menu Utama",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Emerald800
                        )
                        Text(
                            text = "Pilih bab manasik haji dan umroh untuk membaca tata cara dan doanya. Doa pilihan ada di tab Doa Pilihan.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 2.dp, bottom = 4.dp)
                        )
                    }
                    items(manasikChapters, key = { it.id }) { chapter ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onChapterClick(chapter.id) }
                                .testTag("menu_chapter_${chapter.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Emerald100)
                                ) {
                                    Text(
                                        text = chapter.romanNumber.removePrefix("BAB ").trim(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Emerald800
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = chapter.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${chapter.subtitle} • ${chapter.doaCount} doa",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = Emerald800
                                )
                            }
                        }
                    }
                }
            } else {
            // DAFTAR DOA (SCROLLABLE)
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp)
            ) {
                // Tampilkan Panduan Tata Cara Bab ketika bab tertentu dipilih
                if (selectedChapter != null && searchQuery.isBlank() && !showOnlySaved) {
                    item(key = "tata_cara_${selectedChapter.id}") {
                        ChapterTataCaraCard(
                            chapter = selectedChapter,
                            initiallyExpanded = true,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                        )
                    }
                }

                // Empty state if needed
                if (displayedDoas.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = if (showOnlySaved) Icons.Default.BookmarkBorder else Icons.Default.SearchOff,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (showOnlySaved) "Belum Ada Doa Tersimpan" else "Doa Tidak Ditemukan",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (showOnlySaved) "Tekan ikon bookmark pada kartu doa untuk menyimpannya di sini."
                                else "Coba gunakan kata kunci pencarian lainnya.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            } else {
                // List of Doa Cards (as in the screenshot!)
                items(displayedDoas, key = { it.id }) { doa ->
                    DoaCard(
                        doa = doa,
                        isBookmarked = bookmarkIds.contains(doa.id),
                        isTranslationExpanded = expandedTranslationIds.contains(doa.id),
                        arabicFontSize = arabicFontSize,
                        isAudioDownloaded = downloadedAudioIds.contains(doa.id),
                        isAudioDownloading = downloadingAudioProgress.containsKey(doa.id),
                        downloadProgress = downloadingAudioProgress[doa.id] ?: 0f,
                        isPlayingAudio = isPlayingAudio && activePlayingDoaId == doa.id,
                        audioProgress = if (activePlayingDoaId == doa.id) audioProgress else 0f,
                        audioDurationStr = getAudioDuration(doa.id),
                        audioFileSizeStr = getAudioFileSize(doa.id),
                        onBookmarkClick = { onBookmarkToggle(doa.id) },
                        onToggleTranslation = { onToggleTranslation(doa.id) },
                        onDownloadAudioClick = { onDownloadAudio(doa.id) },
                        onDeleteAudioClick = { onDeleteAudio(doa.id) },
                        onTogglePlayAudio = { onTogglePlayAudio(doa.id) },
                        onClick = { onDoaClick(doa.id) },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }
        }
            }
        }

    // Daftar Isi Modal Dialog
    if (showDaftarIsiDialog) {
        Dialog(onDismissRequest = { showDaftarIsiDialog = false }) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.85f)
                    .padding(vertical = 20.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Daftar Bab & Menu",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        IconButton(onClick = { showDaftarIsiDialog = false }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Tutup")
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Option for "Tampilkan Semua Doa"
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (selectedChapterId == null && !showOnlySaved) Emerald800 else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                onSelectChapterFilter(null)
                                showDaftarIsiDialog = false
                            }
                            .padding(bottom = 8.dp)
                    ) {
                        Text(
                            text = "• Tampilkan Seluruh Bab Manasik",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedChapterId == null && !showOnlySaved) Color.White else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                        )
                    }

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        items(manasikChapters, key = { it.id }) { chapter ->
                            val isSelected = selectedChapterId == chapter.id
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) Emerald100 else MaterialTheme.colorScheme.surface,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        width = 1.dp,
                                        color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        onSelectChapterFilter(chapter.id)
                                        showDaftarIsiDialog = false
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = Emerald800,
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = chapter.romanNumber.replace("BAB ", "").trim(),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )
                                        }
                                    }

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = chapter.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "${chapter.doaCount} Doa • ${chapter.romanNumber}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
}
