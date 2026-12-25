package com.doahajidanumroh.kmh.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.doahajidanumroh.kmh.data.model.PutaranDoa
import com.doahajidanumroh.kmh.data.model.TasbihPreset
import com.doahajidanumroh.kmh.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasbihScreen(
    presets: List<TasbihPreset>,
    currentPreset: TasbihPreset,
    count: Int,
    laps: Int,
    onPresetSelect: (TasbihPreset) -> Unit,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    // State untuk putaran yang sedang aktif dilihat (bisa otomatis mengikuti count atau manual dipilih)
    val activePutaranNumber = remember(count, currentPreset.id) {
        if (currentPreset.targetCount == 7) {
            if (count == 0) 1 else count.coerceIn(1, 7)
        } else {
            1
        }
    }

    var manualSelectedPutaran by remember(currentPreset.id) { mutableStateOf<Int?>(null) }
    val displayPutaran = manualSelectedPutaran ?: activePutaranNumber

    // Ambil doa putaran sesuai displayPutaran
    val putaranDoaList = currentPreset.putaranDoas
    val currentPutaranDoa: PutaranDoa? = putaranDoaList.find { it.putaranNumber == displayPutaran }
    val specialDuaList = currentPreset.specialDuaList

    var showSpecialDuaSection by remember { mutableStateOf(false) }
    var showPutaranLatinTranslation by remember { mutableStateOf(false) }
    var showSpecialDuaLatinTranslation by remember { mutableStateOf(false) }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Penghitung & Doa Putaran",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Thawaf, Sa'i, & Dzikir Manasik",
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldLight
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("btn_back_tasbih")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            manualSelectedPutaran = null
                            onReset()
                        },
                        modifier = Modifier.testTag("btn_reset_tasbih")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Reset Hitungan",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Emerald900)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Presets Horizontal Selector
            Text(
                text = "Pilih Jenis Ibadah / Dzikir:",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                items(presets) { preset ->
                    val isSelected = preset.id == currentPreset.id
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                manualSelectedPutaran = null
                                onPresetSelect(preset)
                            }
                            .testTag("preset_${preset.id}")
                    ) {
                        Text(
                            text = preset.title,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // JIKA THAWAF ATAU SA'I (targetCount == 7): TAMPILKAN MODE PUTARAN LENGKAP DENGAN DOA
            if (currentPreset.targetCount == 7 && putaranDoaList.isNotEmpty()) {

                // Counter Card & Interactive Tap
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = if (count == 0) "Siap Memulai Putaran 1"
                                    else if (count >= 7) "Alhamdulillah 7 Putaran Selesai"
                                    else "Sedang Putaran Ke-$count",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Emerald800
                                )
                                Text(
                                    text = if (currentPreset.id == "tawaf_7") "Thawaf Mengelilingi Ka'bah" else "Sa'i antara Shafa & Marwah",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (count >= 7) GoldContainer else Emerald100
                            ) {
                                Text(
                                    text = "$count / 7 Putaran",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (count >= 7) GoldDark else Emerald900,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Big Interactive Tap Button (Circle)
                        val progress = (count.toFloat() / 7f).coerceIn(0f, 1f)

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(200.dp)
                        ) {
                            // Circular track
                            CircularProgressIndicator(
                                progress = { 1f },
                                strokeWidth = 12.dp,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.fillMaxSize()
                            )

                            // Active progress
                            CircularProgressIndicator(
                                progress = { progress },
                                strokeWidth = 12.dp,
                                color = GoldPrimary,
                                trackColor = Color.Transparent,
                                modifier = Modifier.fillMaxSize()
                            )

                            // Center Click Button
                            Surface(
                                shape = CircleShape,
                                color = Color.Transparent,
                                shadowElevation = 6.dp,
                                modifier = Modifier
                                    .size(165.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            colors = listOf(Emerald700, Emerald900)
                                        )
                                    )
                                    .clickable(
                                        indication = ripple(bounded = true, radius = 90.dp, color = GoldLight),
                                        interactionSource = remember { MutableInteractionSource() }
                                    ) {
                                        manualSelectedPutaran = null
                                        onIncrement()
                                    }
                                    .testTag("btn_tasbih_tap")
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    verticalArrangement = Arrangement.Center,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "$count",
                                        fontSize = 48.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Text(
                                        text = if (count >= 7) "SELESAI (7/7)" else "KETUK SELESAI PUTARAN",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldLight,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(horizontal = 8.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = if (count >= 7) "Putaran ke-7 telah tuntas! Lanjutkan salat sunnah di belakang Maqam Ibrahim / Tahallul."
                            else "Setiap selesai 1 putaran, ketuk tombol di atas untuk menambah hitungan & berpindah doa.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Selector Putaran Ke- 1 s.d 7
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Doa Per Putaran (1 - 7):",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (manualSelectedPutaran != null) {
                        Text(
                            text = "Ikuti Hitungan Otomatis",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Emerald800,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { manualSelectedPutaran = null }
                                .padding(4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items((1..7).toList()) { pNum ->
                        val isCurrentDisplay = displayPutaran == pNum
                        val isCompleted = count >= pNum
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isCurrentDisplay) Emerald800
                            else if (isCompleted) Emerald100
                            else MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .border(
                                    width = 1.dp,
                                    color = if (isCurrentDisplay) Emerald800 else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .clip(RoundedCornerShape(10.dp))
                                .clickable {
                                    manualSelectedPutaran = pNum
                                }
                                .testTag("chip_putaran_$pNum")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                if (isCompleted && !isCurrentDisplay) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Emerald800,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = "Putaran $pNum",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isCurrentDisplay) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isCurrentDisplay) Color.White else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Kartu Doa Putaran Aktif
                if (currentPutaranDoa != null) {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            // Badge Header
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Emerald800
                            ) {
                                Text(
                                    text = "PUTARAN KE-$displayPutaran",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Judul Putaran
                            Text(
                                text = currentPutaranDoa.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            // Posisi Keterangan di Bawah Judul Putaran
                            if (currentPutaranDoa.subDetail.isNotBlank()) {
                                Text(
                                    text = currentPutaranDoa.subDetail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = GoldDark,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Arabic Text
                            Text(
                                text = currentPutaranDoa.arabic,
                                fontFamily = LpmqFontFamily,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Emerald800,
                                textAlign = TextAlign.Right,
                                lineHeight = 38.sp,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Sembunyikan Text Latin dan Terjemah (Toggle button)
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { showPutaranLatinTranslation = !showPutaranLatinTranslation }
                                    .padding(vertical = 4.dp, horizontal = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (showPutaranLatinTranslation) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                    contentDescription = null,
                                    tint = Emerald800,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (showPutaranLatinTranslation) "Sembunyikan Latin & Terjemah" else "Tampilkan Latin & Terjemah",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Emerald800
                                )
                            }

                            AnimatedVisibility(visible = showPutaranLatinTranslation) {
                                Column(modifier = Modifier.padding(top = 8.dp)) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                    Spacer(modifier = Modifier.height(8.dp))

                                    // Transliterasi Latin
                                    Text(
                                        text = "Lafal Latin:",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Emerald900
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = currentPutaranDoa.latin,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        lineHeight = 22.sp
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    // Terjemahan
                                    Text(
                                        text = "Artinya:",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldDark
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = currentPutaranDoa.translation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // Bagian Doa-Doa Khusus Terkait (Sapu Jagad, Maqam Ibrahim, Zamzam / Bukit Shafa, Lampu Hijau)
                if (specialDuaList.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(14.dp))

                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { showSpecialDuaSection = !showSpecialDuaSection },
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        tint = GoldDark,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = if (currentPreset.id == "tawaf_7") "Doa Khusus Thawaf (Sapu Jagad, Maqam Ibrahim, dll)"
                                        else "Doa Khusus Sa'i & Tahallul (Shafa, Lampu Hijau, Cukur Rambut)",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }

                                Icon(
                                    imageVector = if (showSpecialDuaSection) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            AnimatedVisibility(visible = showSpecialDuaSection) {
                                Column(
                                    modifier = Modifier.padding(top = 12.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    specialDuaList.forEach { sDua ->
                                        Card(
                                            shape = RoundedCornerShape(12.dp),
                                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(14.dp)) {
                                                Text(
                                                    text = sDua.title,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Emerald800
                                                )
                                                Text(
                                                    text = sDua.subDetail,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = GoldDark,
                                                    modifier = Modifier.padding(vertical = 2.dp)
                                                )

                                                Spacer(modifier = Modifier.height(8.dp))

                                                Text(
                                                    text = sDua.arabic,
                                                    fontFamily = LpmqFontFamily,
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Emerald900,
                                                    textAlign = TextAlign.Right,
                                                    lineHeight = 32.sp,
                                                    modifier = Modifier.fillMaxWidth()
                                                )

                                                Spacer(modifier = Modifier.height(8.dp))

                                                // Sembunyikan Latin & Terjemah untuk Doa Khusus
                                                Row(
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(8.dp))
                                                        .clickable { showSpecialDuaLatinTranslation = !showSpecialDuaLatinTranslation }
                                                        .padding(vertical = 4.dp, horizontal = 2.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                ) {
                                                    Icon(
                                                        imageVector = if (showSpecialDuaLatinTranslation) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                                        contentDescription = null,
                                                        tint = Emerald800,
                                                        modifier = Modifier.size(14.dp)
                                                    )
                                                    Text(
                                                        text = if (showSpecialDuaLatinTranslation) "Sembunyikan Latin & Terjemah" else "Tampilkan Latin & Terjemah",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        fontWeight = FontWeight.SemiBold,
                                                        color = Emerald800
                                                    )
                                                }

                                                AnimatedVisibility(visible = showSpecialDuaLatinTranslation) {
                                                    Column(modifier = Modifier.padding(top = 6.dp)) {
                                                        Text(
                                                            text = sDua.latin,
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = MaterialTheme.colorScheme.onSurface
                                                        )

                                                        Spacer(modifier = Modifier.height(4.dp))

                                                        Text(
                                                            text = sDua.translation,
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

            } else {
                // JIKA DZIKIR BIASA (33x atau 100x): Tampilan Dzikir Standar
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = currentPreset.arabic,
                            fontFamily = LpmqFontFamily,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Emerald800,
                            textAlign = TextAlign.Center,
                            lineHeight = 38.sp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = currentPreset.latin,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = currentPreset.translation,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Main Interactive Tap Counter Circle
                val progress = (count.toFloat() / currentPreset.targetCount.toFloat()).coerceIn(0f, 1f)

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(240.dp)
                ) {
                    // Background Track Circular Progress
                    CircularProgressIndicator(
                        progress = { 1f },
                        strokeWidth = 14.dp,
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxSize()
                    )

                    // Active Progress
                    CircularProgressIndicator(
                        progress = { progress },
                        strokeWidth = 14.dp,
                        color = GoldPrimary,
                        trackColor = Color.Transparent,
                        modifier = Modifier.fillMaxSize()
                    )

                    // Big Clickable Tap Button
                    Surface(
                        shape = CircleShape,
                        color = Color.Transparent,
                        shadowElevation = 8.dp,
                        modifier = Modifier
                            .size(200.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(Emerald700, Emerald900)
                                )
                            )
                            .clickable(
                                indication = ripple(bounded = true, radius = 100.dp, color = GoldLight),
                                interactionSource = remember { MutableInteractionSource() }
                            ) { onIncrement() }
                            .testTag("btn_tasbih_tap")
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "$count",
                                fontSize = 56.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "/ ${currentPreset.targetCount}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = GoldLight
                            )
                            Text(
                                text = "KETUK UNTUK HITUNG",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Emerald100,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Lap counter status
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (laps > 0) GoldContainer else MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    Text(
                        text = if (laps > 0) "Selesai $laps Putaran Penuh" else "Putaran Pertama",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = if (laps > 0) GoldDark else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Action buttons (Reset & Target info)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                OutlinedButton(
                    onClick = {
                        manualSelectedPutaran = null
                        onReset()
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("btn_reset_bottom")
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reset ke 0")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
