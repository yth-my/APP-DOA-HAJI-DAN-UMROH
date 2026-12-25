package com.doahajidanumroh.kmh.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.doahajidanumroh.kmh.data.model.Chapter
import com.doahajidanumroh.kmh.data.model.DoaItem
import com.doahajidanumroh.kmh.ui.components.ChapterTataCaraCard
import com.doahajidanumroh.kmh.ui.components.DoaCard
import com.doahajidanumroh.kmh.ui.theme.Emerald800
import com.doahajidanumroh.kmh.ui.theme.Emerald900
import com.doahajidanumroh.kmh.ui.theme.GoldLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterDetailScreen(
    chapter: Chapter,
    doas: List<DoaItem>,
    bookmarkIds: List<String>,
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
    onBackClick: () -> Unit,
    onDoaClick: (String) -> Unit,
    onBookmarkToggle: (String) -> Unit
) {
    var expandedTranslationIds by remember { mutableStateOf(setOf<String>()) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = chapter.romanNumber,
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldLight,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = chapter.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("btn_back_chapter")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Emerald900
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Header Info Card
            item {
                Surface(
                    color = Emerald800,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
                    ) {
                        Text(
                            text = chapter.subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "Jumlah: ${doas.size} Doa & Dzikir",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
                ChapterTataCaraCard(
                    chapter = chapter,
                    initiallyExpanded = true,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            items(doas) { doa ->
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
                    onClick = { onDoaClick(doa.id) },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }
        }
    }
}
