package com.doahajidanumroh.kmh.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.doahajidanumroh.kmh.data.model.DoaItem
import com.doahajidanumroh.kmh.ui.components.DoaCard
import com.doahajidanumroh.kmh.ui.theme.Emerald800
import com.doahajidanumroh.kmh.ui.theme.Emerald900
import com.doahajidanumroh.kmh.ui.theme.GoldLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    bookmarkedDoas: List<DoaItem>,
    arabicFontSize: Float = 28f,
    downloadedAudioIds: Set<String> = emptySet(),
    downloadingAudioProgress: Map<String, Float> = emptyMap(),
    activePlayingDoaId: String? = null,
    isPlayingAudio: Boolean = false,
    audioProgress: Float = 0f,
    onDownloadAudio: (String) -> Unit = {},
    onDeleteAudio: (String) -> Unit = {},
    onTogglePlayAudio: (String) -> Unit = {},
    getAudioFileSize: (String) -> String = { "1.2 MB" },
    getAudioDuration: (String) -> String = { "0:45" },
    onDoaClick: (String) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onBackClick: () -> Unit
) {
    var expandedTranslationIds by remember { mutableStateOf(setOf<String>()) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Doa Disimpan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "${bookmarkedDoas.size} Doa Favorit",
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldLight
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("btn_back_favorites")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Emerald900)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        if (bookmarkedDoas.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.BookmarkBorder,
                            contentDescription = null,
                            tint = Emerald800,
                            modifier = Modifier.size(56.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Belum Ada Doa Disimpan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Tekan ikon bookmark pada doa yang sering Anda baca agar mudah diakses secara cepat saat ibadah.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(bookmarkedDoas) { doa ->
                    DoaCard(
                        doa = doa,
                        isBookmarked = true,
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
                        onToggleTranslation = {
                            expandedTranslationIds = if (expandedTranslationIds.contains(doa.id)) {
                                expandedTranslationIds - doa.id
                            } else {
                                expandedTranslationIds + doa.id
                            }
                        },
                        onDownloadAudioClick = { onDownloadAudio(doa.id) },
                        onDeleteAudioClick = { onDeleteAudio(doa.id) },
                        onTogglePlayAudio = { onTogglePlayAudio(doa.id) },
                        onClick = { onDoaClick(doa.id) }
                    )
                }
            }
        }
    }
}
