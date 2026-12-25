package com.doahajidanumroh.kmh.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.doahajidanumroh.kmh.R
import com.doahajidanumroh.kmh.data.local.PersonalProfileEntity
import com.doahajidanumroh.kmh.data.local.TitipanDoaEntity
import com.doahajidanumroh.kmh.data.repository.RitualStep
import com.doahajidanumroh.kmh.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatatanKhmScreen(
    rituals: List<RitualStep>,
    completedIds: Set<String>,
    profile: PersonalProfileEntity?,
    titipanDoas: List<TitipanDoaEntity>,
    onSaveProfile: (PersonalProfileEntity) -> Unit,
    onAddTitipanDoa: (senderName: String, doaContent: String, targetLocation: String) -> Unit,
    onToggleTitipanPrayed: (id: Long, currentPrayed: Boolean) -> Unit,
    onDeleteTitipanDoa: (id: Long) -> Unit,
    onOpenChecklist: () -> Unit
) {
    var selectedSectionIndex by remember { mutableIntStateOf(0) }
    // 0: Data Pribadi & Kontak Jamaah
    // 1: Doa Titipan Keluarga & Kerabat
    // 2: Info KHM Annahdiyah & Panduan

    var showEditProfileDialog by remember { mutableStateOf(false) }
    var showAddTitipanDialog by remember { mutableStateOf(false) }
    var showCekPorsiDialog by remember { mutableStateOf(false) }
    var nomorPorsi by remember { mutableStateOf("") }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Catatan & Profil Jamaah",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Data Pribadi, Doa Titipan, & KHM Subang",
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldLight
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Emerald900)
            )
        },
        floatingActionButton = {
            if (selectedSectionIndex == 1) {
                ExtendedFloatingActionButton(
                    onClick = { showAddTitipanDialog = true },
                    containerColor = Emerald800,
                    contentColor = Color.White,
                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                    text = { Text("Tambah Titipan Doa") },
                    modifier = Modifier.testTag("fab_add_titipan")
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Segmented Top Navigation Tabs
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                TabRow(
                    selectedTabIndex = selectedSectionIndex,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = Emerald800
                ) {
                    Tab(
                        selected = selectedSectionIndex == 0,
                        onClick = { selectedSectionIndex = 0 },
                        text = {
                            Text(
                                text = "Data Pribadi",
                                fontWeight = if (selectedSectionIndex == 0) FontWeight.Bold else FontWeight.Normal,
                                maxLines = 1
                            )
                        },
                        icon = { Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(18.dp)) }
                    )
                    Tab(
                        selected = selectedSectionIndex == 1,
                        onClick = { selectedSectionIndex = 1 },
                        text = {
                            Text(
                                text = "Doa Titipan (${titipanDoas.size})",
                                fontWeight = if (selectedSectionIndex == 1) FontWeight.Bold else FontWeight.Normal,
                                maxLines = 1
                            )
                        },
                        icon = { Icon(Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(18.dp)) }
                    )
                    Tab(
                        selected = selectedSectionIndex == 2,
                        onClick = { selectedSectionIndex = 2 },
                        text = {
                            Text(
                                text = "Info KHM",
                                fontWeight = if (selectedSectionIndex == 2) FontWeight.Bold else FontWeight.Normal,
                                maxLines = 1
                            )
                        },
                        icon = { Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(18.dp)) }
                    )
                }
            }

            // Tab Content
            when (selectedSectionIndex) {
                0 -> {
                    // TAB 0: DATA PRIBADI & KONTAK JAMAAH
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        item {
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(18.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier
                                                    .size(44.dp)
                                                    .clip(CircleShape)
                                                    .background(Emerald100)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Person,
                                                    contentDescription = null,
                                                    tint = Emerald800,
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            }
                                            Column {
                                                val dispName = profile?.fullName?.ifBlank { "Nama Belum Diisi" } ?: "Identitas Jamaah"
                                                Text(
                                                    text = dispName,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = "Tersimpan aman di penyimpanan lokal HP",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }

                                        IconButton(
                                            onClick = { showEditProfileDialog = true },
                                            modifier = Modifier.testTag("btn_edit_profile")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Edit,
                                                contentDescription = "Ubah Data",
                                                tint = Emerald800
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(16.dp))
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                    Spacer(modifier = Modifier.height(12.dp))

                                    // Field-field data
                                    ProfileInfoRow(
                                        label = "Nomor Handphone / WhatsApp (Indonesia)",
                                        value = profile?.phoneIndonesia?.ifBlank { "-" } ?: "-",
                                        icon = Icons.Default.Phone
                                    )

                                    ProfileInfoRow(
                                        label = "Nomor Handphone Saudi (Roaming / Lokal)",
                                        value = profile?.phoneSaudi?.ifBlank { "-" } ?: "-",
                                        icon = Icons.Default.Phone
                                    )

                                    ProfileInfoRow(
                                        label = "Nomor Porsi Haji / Paspor",
                                        value = profile?.passportNumber?.ifBlank { "-" } ?: "-",
                                        icon = Icons.Default.CreditCard
                                    )

                                    ProfileInfoRow(
                                        label = "Kloter / Regu / Rombongan",
                                        value = profile?.kloterRombongan?.ifBlank { "-" } ?: "-",
                                        icon = Icons.Default.Person
                                    )

                                    ProfileInfoRow(
                                        label = "Hotel Makkah",
                                        value = profile?.hotelMakkah?.ifBlank { "-" } ?: "-",
                                        icon = Icons.Default.Place
                                    )

                                    ProfileInfoRow(
                                        label = "Hotel Madinah",
                                        value = profile?.hotelMadinah?.ifBlank { "-" } ?: "-",
                                        icon = Icons.Default.Place
                                    )

                                    val emergencyStr = listOfNotNull(
                                        profile?.emergencyContactName?.ifBlank { null },
                                        profile?.emergencyContactPhone?.ifBlank { null }
                                    ).joinToString(" - ")
                                    ProfileInfoRow(
                                        label = "Kontak Darurat Pembimbing / Keluarga",
                                        value = emergencyStr.ifBlank { "-" },
                                        icon = Icons.Default.Warning
                                    )

                                    if (!profile?.generalNotes.isNullOrBlank()) {
                                        ProfileInfoRow(
                                            label = "Catatan Khusus Kesehatan / Alergi",
                                            value = profile?.generalNotes ?: "-",
                                            icon = Icons.Default.Edit
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(14.dp))

                                    Button(
                                        onClick = { showEditProfileDialog = true },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Emerald800),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("btn_save_profile_trigger")
                                    ) {
                                        Icon(Icons.Default.EditNote, contentDescription = null)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Edit / Lengkapi Catatan Identitas")
                                    }
                                }
                            }
                        }

                        // Cek Nomor Porsi Haji (layanan resmi, perlu internet)
                        item {
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(18.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(44.dp)
                                                .clip(CircleShape)
                                                .background(Emerald100)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Search,
                                                contentDescription = null,
                                                tint = Emerald800,
                                                modifier = Modifier.size(24.dp)
                                            )
                                        }
                                        Column {
                                            Text(
                                                text = "Cek Nomor Porsi Haji",
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "Estimasi keberangkatan resmi Kemenhaj • perlu internet",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                    OutlinedTextField(
                                        value = nomorPorsi,
                                        onValueChange = { input ->
                                            nomorPorsi = input.filter { it.isDigit() }.take(10)
                                        },
                                        label = { Text("Nomor Porsi Haji (10 digit)") },
                                        placeholder = { Text("Contoh: 1300xxxxxx") },
                                        singleLine = true,
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        supportingText = {
                                            Text(
                                                if (nomorPorsi.isEmpty()) "Tertera di SPPH dan bukti setoran awal BPIH"
                                                else "${nomorPorsi.length}/10 digit"
                                            )
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("input_nomor_porsi")
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Button(
                                        onClick = { showCekPorsiDialog = true },
                                        enabled = nomorPorsi.length == 10,
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Emerald800),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("btn_cek_porsi")
                                    ) {
                                        Icon(Icons.Default.Search, contentDescription = null)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Cek Estimasi Keberangkatan")
                                    }
                                    Text(
                                        text = "Halaman resmi haji.go.id ditampilkan di dalam aplikasi. Hasilnya menampilkan nama, kabupaten/kota, provinsi, dan perkiraan tahun keberangkatan. Estimasi dapat berubah mengikuti kuota dan regulasi.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        lineHeight = 18.sp,
                                        modifier = Modifier.padding(top = 10.dp)
                                    )
                                }
                            }
                        }

                        // Tips keamanan identitas
                        item {
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Emerald50.copy(alpha = 0.5f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = Emerald800
                                    )
                                    Text(
                                        text = "Selalu kenakan gelang identitas resmi jamaah. Catatan nomor handphone dan hotel di aplikasi ini dapat membantu Anda maupun sesama jamaah saat membutuhkan kontak darurat di Tanah Suci.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Emerald900,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }

                1 -> {
                    // TAB 1: DOA TITIPAN KELUARGA & KERABAT
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = GoldContainer.copy(alpha = 0.6f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Favorite,
                                        contentDescription = null,
                                        tint = GoldDark
                                    )
                                    Column {
                                        Text(
                                            text = "Titipan Doa Kerabat & Sahabat",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = GoldDark
                                        )
                                        Text(
                                            text = "Catat permohonan doa titipan dari keluarga dan sahabat untuk dibacakan di Multazam, Hijir Ismail, Raudhah, atau Arafah.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }

                        if (titipanDoas.isEmpty()) {
                            item {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 40.dp)
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Add,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.outline,
                                            modifier = Modifier.size(54.dp)
                                        )
                                        Text(
                                            text = "Belum Ada Catatan Titipan Doa",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Text(
                                            text = "Ketuk tombol 'Tambah Titipan Doa' di bawah untuk mencatat doa dari kerabat.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.outline,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.padding(horizontal = 32.dp)
                                        )
                                    }
                                }
                            }
                        } else {
                            items(titipanDoas, key = { it.id }) { doa ->
                                Card(
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (doa.isPrayed) Emerald50 else MaterialTheme.colorScheme.surface
                                    ),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Surface(
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = if (doa.isPrayed) Emerald800 else GoldPrimary
                                                ) {
                                                    Text(
                                                        text = doa.targetLocation.ifBlank { "Tanah Suci" },
                                                        style = MaterialTheme.typography.labelSmall,
                                                        fontWeight = FontWeight.Bold,
                                                        color = Color.White,
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                    )
                                                }

                                                Text(
                                                    text = "Dari: ${doa.senderName}",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }

                                            IconButton(
                                                onClick = { onDeleteTitipanDoa(doa.id) },
                                                modifier = Modifier.size(32.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.DeleteOutline,
                                                    contentDescription = "Hapus",
                                                    tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Text(
                                            text = "\"${doa.doaContent}\"",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            lineHeight = 22.sp
                                        )

                                        Spacer(modifier = Modifier.height(12.dp))
                                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                                        Spacer(modifier = Modifier.height(8.dp))

                                        // Checkbox Status Sudah Didoakan
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { onToggleTitipanPrayed(doa.id, doa.isPrayed) },
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Checkbox(
                                                    checked = doa.isPrayed,
                                                    onCheckedChange = { onToggleTitipanPrayed(doa.id, doa.isPrayed) },
                                                    colors = CheckboxDefaults.colors(checkedColor = Emerald800)
                                                )
                                                Text(
                                                    text = if (doa.isPrayed) "Sudah Didoakan di Tanah Suci" else "Tandai Sudah Didoakan",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = if (doa.isPrayed) FontWeight.Bold else FontWeight.Normal,
                                                    color = if (doa.isPrayed) Emerald800 else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(60.dp))
                        }
                    }
                }

                2 -> {
                    // TAB 2: PROFIL KHM ANNAHDIYAH & CHECKLIST
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Profile Penyusun Card
                        item {
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        width = 1.dp,
                                        color = GoldPrimary.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(20.dp)
                                    )
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(76.dp)
                                            .clip(RoundedCornerShape(18.dp))
                                            .background(Emerald800)
                                            .border(2.dp, GoldPrimary, RoundedCornerShape(18.dp))
                                    ) {
                                        Image(
                                            painter = painterResource(id = R.drawable.img_kabah_icon),
                                            contentDescription = "Logo KHM",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(14.dp))

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = GoldContainer
                                    ) {
                                        Text(
                                            text = "DI SUSUN OLEH",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = GoldDark,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "KHM ANNAHDIYAH",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Emerald800
                                    )

                                    Text(
                                        text = "Tanjungsari Timur Cikaum - Subang",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )

                                    Spacer(modifier = Modifier.height(10.dp))

                                    Text(
                                        text = "Buku Doa dan Dzikir Haji dan Umroh ini disusun berpedoman pada Buku Manasik Haji dan Umroh dan tradisi amaliah Ahlussunnah wal Jama'ah An-Nahdliyah untuk mempermudah jamaah dalam melaksanakan ibadah di Tanah Suci secara khusyuk dan tertib.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }

                        // Manasik Progress Summary Card
                        item {
                            val completedCount = rituals.count { completedIds.contains(it.id) }
                            val totalCount = rituals.size
                            val progress = if (totalCount > 0) completedCount.toFloat() / totalCount.toFloat() else 0f

                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { onOpenChecklist() }
                                    .testTag("card_checklist_summary")
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = null,
                                                tint = Emerald800
                                            )
                                            Text(
                                                text = "Pelacak Rukun & Wajib Haji",
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Text(
                                            text = "$completedCount / $totalCount",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = GoldDark
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(10.dp))

                                    LinearProgressIndicator(
                                        progress = { progress },
                                        color = Emerald800,
                                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(8.dp)
                                            .clip(RoundedCornerShape(4.dp))
                                    )

                                    Spacer(modifier = Modifier.height(10.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Buka Checklist Lengkap",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Emerald800
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = null,
                                            tint = Emerald800,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Tips Praktis Ibadah Jamaah
                        item {
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Petunjuk Penting Jamaah:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "1. Font Arab Standar LPMQ: Seluruh lafal doa menggunakan font resmi standar LPMQ.\n\n2. Menu Hitung Thawaf & Sa'i: Gunakan tab 'Hitung Thawaf' untuk memandu doa tiap putaran 1 hingga 7 secara teratur.\n\n3. Catatan Nomor Handphone & Doa: Pastikan mencatat nomor kontak pembimbing dan titipan doa sebelum memasuki Masjidil Haram dan Arafah.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // DIALOG EDIT PROFILE
    // Cek Nomor Porsi Haji: halaman resmi Kemenhaj ditampilkan DI DALAM aplikasi (WebView).
    // Perlu internet; captcha tetap diselesaikan pengguna di halaman resmi itu.
    if (showCekPorsiDialog) {
        val context = LocalContext.current
        val clipboard = LocalClipboardManager.current
        var isLoading by remember { mutableStateOf(true) }
        var loadError by remember { mutableStateOf<String?>(null) }
        var webViewRef by remember { mutableStateOf<android.webkit.WebView?>(null) }
        val urlPorsi = "https://haji.go.id/estimasi-keberangkatan"

        // Nomor porsi disalin otomatis, tinggal tempel di halaman resmi
        LaunchedEffect(nomorPorsi) {
            clipboard.setText(AnnotatedString(nomorPorsi))
        }

        BackHandler {
            val wv = webViewRef
            if (wv != null && wv.canGoBack()) wv.goBack()
            else showCekPorsiDialog = false
        }

        Dialog(
            onDismissRequest = { showCekPorsiDialog = false },
            properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Header: tombol kembali/tutup yang jelas + cadangan buka di browser
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Emerald900)
                            .padding(horizontal = 4.dp, vertical = 6.dp)
                    ) {
                        IconButton(
                            onClick = { showCekPorsiDialog = false },
                            modifier = Modifier.testTag("btn_tutup_cek_porsi")
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Kembali",
                                tint = Color.White
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Cek Nomor Porsi Haji",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1
                            )
                            Text(
                                text = "Halaman resmi Kemenhaj • haji.go.id",
                                style = MaterialTheme.typography.bodySmall,
                                color = GoldLight,
                                maxLines = 1
                            )
                        }
                        IconButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(nomorPorsi))
                                context.startActivity(
                                    Intent(Intent.ACTION_VIEW, Uri.parse(urlPorsi))
                                )
                            },
                            modifier = Modifier.testTag("btn_buka_browser_porsi")
                        ) {
                            Icon(
                                imageVector = Icons.Default.OpenInBrowser,
                                contentDescription = "Buka di Browser",
                                tint = Color.White
                            )
                        }
                    }

                    // Info jujur + langkah singkat
                    Text(
                        text = "Ini halaman resmi Kementerian Haji dan Umrah yang ditampilkan di dalam aplikasi (perlu internet). Nomor porsi $nomorPorsi sudah disalin — tempel di kolom nomor porsi, selesaikan captcha, lalu ketuk Cek Estimasi. Hasil menampilkan nama, kabupaten/kota, provinsi, dan perkiraan tahun keberangkatan; estimasi dapat berubah mengikuti kuota dan regulasi.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    )

                    if (isLoading) {
                        LinearProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("loading_cek_porsi"),
                            color = Emerald800
                        )
                    }

                    if (loadError != null) {
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "Halaman resmi gagal dimuat di dalam aplikasi. Periksa koneksi internet Anda, lalu coba lagi — atau buka lewat browser.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    lineHeight = 18.sp
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = {
                                            loadError = null
                                            isLoading = true
                                            webViewRef?.loadUrl(urlPorsi)
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Emerald800),
                                        modifier = Modifier.testTag("btn_coba_lagi_porsi")
                                    ) { Text("Coba Lagi") }
                                    OutlinedButton(
                                        onClick = {
                                            clipboard.setText(AnnotatedString(nomorPorsi))
                                            context.startActivity(
                                                Intent(Intent.ACTION_VIEW, Uri.parse(urlPorsi))
                                            )
                                        },
                                        modifier = Modifier.testTag("btn_cadangan_browser_porsi")
                                    ) { Text("Buka di Browser") }
                                }
                            }
                        }
                    }

                    androidx.compose.ui.viewinterop.AndroidView(
                        factory = { ctx ->
                            android.webkit.WebView(ctx).apply {
                                webViewRef = this
                                settings.javaScriptEnabled = true
                                settings.domStorageEnabled = true
                                settings.loadWithOverviewMode = true
                                settings.useWideViewPort = true
                                webViewClient = object : android.webkit.WebViewClient() {
                                    override fun onPageStarted(
                                        view: android.webkit.WebView?,
                                        url: String?,
                                        favicon: android.graphics.Bitmap?
                                    ) {
                                        isLoading = true
                                    }

                                    override fun onPageFinished(
                                        view: android.webkit.WebView?,
                                        url: String?
                                    ) {
                                        isLoading = false
                                    }

                                    override fun onReceivedError(
                                        view: android.webkit.WebView?,
                                        request: android.webkit.WebResourceRequest?,
                                        error: android.webkit.WebResourceError?
                                    ) {
                                        if (request?.isForMainFrame == true) {
                                            isLoading = false
                                            loadError = error?.description?.toString() ?: "Gagal memuat"
                                        }
                                    }

                                    override fun shouldOverrideUrlLoading(
                                        view: android.webkit.WebView?,
                                        request: android.webkit.WebResourceRequest?
                                    ): Boolean {
                                        val target = request?.url ?: return false
                                        val host = target.host ?: ""
                                        // Tetap di dalam aplikasi untuk situs resmi haji.go.id
                                        return if (host == "haji.go.id" || host.endsWith(".haji.go.id")) {
                                            false
                                        } else {
                                            try {
                                                ctx.startActivity(
                                                    Intent(Intent.ACTION_VIEW, target)
                                                )
                                            } catch (_: Exception) {
                                            }
                                            true
                                        }
                                    }
                                }
                                loadUrl(urlPorsi)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .testTag("webview_cek_porsi")
                    )
                }
            }
        }
    }

    if (showEditProfileDialog) {
        var fullName by remember { mutableStateOf(profile?.fullName ?: "") }
        var phoneIndonesia by remember { mutableStateOf(profile?.phoneIndonesia ?: "") }
        var phoneSaudi by remember { mutableStateOf(profile?.phoneSaudi ?: "") }
        var passportNumber by remember { mutableStateOf(profile?.passportNumber ?: "") }
        var kloterRombongan by remember { mutableStateOf(profile?.kloterRombongan ?: "") }
        var hotelMakkah by remember { mutableStateOf(profile?.hotelMakkah ?: "") }
        var hotelMadinah by remember { mutableStateOf(profile?.hotelMadinah ?: "") }
        var emergencyContactName by remember { mutableStateOf(profile?.emergencyContactName ?: "") }
        var emergencyContactPhone by remember { mutableStateOf(profile?.emergencyContactPhone ?: "") }
        var generalNotes by remember { mutableStateOf(profile?.generalNotes ?: "") }

        Dialog(onDismissRequest = { showEditProfileDialog = false }) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Catatan Identitas Jamaah",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Emerald800
                        )
                        IconButton(onClick = { showEditProfileDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Tutup")
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    LazyColumn(
                        modifier = Modifier.weight(1f, fill = false),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        item {
                            OutlinedTextField(
                                value = fullName,
                                onValueChange = { fullName = it },
                                label = { Text("Nama Lengkap Jamaah") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = phoneIndonesia,
                                onValueChange = { phoneIndonesia = it },
                                label = { Text("No. HP / WhatsApp Indonesia") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = phoneSaudi,
                                onValueChange = { phoneSaudi = it },
                                label = { Text("No. HP Saudi / Roaming (Opsional)") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = passportNumber,
                                onValueChange = { passportNumber = it },
                                label = { Text("No. Porsi Haji / Paspor") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = kloterRombongan,
                                onValueChange = { kloterRombongan = it },
                                label = { Text("Kloter / Regu / Rombongan KHM") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = hotelMakkah,
                                onValueChange = { hotelMakkah = it },
                                label = { Text("Hotel Makkah") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = hotelMadinah,
                                onValueChange = { hotelMadinah = it },
                                label = { Text("Hotel Madinah") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = emergencyContactName,
                                onValueChange = { emergencyContactName = it },
                                label = { Text("Nama Kontak Darurat / Pembimbing") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = emergencyContactPhone,
                                onValueChange = { emergencyContactPhone = it },
                                label = { Text("No. HP Kontak Darurat") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = generalNotes,
                                onValueChange = { generalNotes = it },
                                label = { Text("Catatan Khusus (Kesehatan / Alergi)") },
                                minLines = 2,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { showEditProfileDialog = false }) {
                            Text("Batal")
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                onSaveProfile(
                                    PersonalProfileEntity(
                                        id = 1,
                                        fullName = fullName.trim(),
                                        phoneIndonesia = phoneIndonesia.trim(),
                                        phoneSaudi = phoneSaudi.trim(),
                                        passportNumber = passportNumber.trim(),
                                        kloterRombongan = kloterRombongan.trim(),
                                        hotelMakkah = hotelMakkah.trim(),
                                        hotelMadinah = hotelMadinah.trim(),
                                        emergencyContactName = emergencyContactName.trim(),
                                        emergencyContactPhone = emergencyContactPhone.trim(),
                                        generalNotes = generalNotes.trim()
                                    )
                                )
                                showEditProfileDialog = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Emerald800)
                        ) {
                            Text("Simpan Data")
                        }
                    }
                }
            }
        }
    }

    // DIALOG TAMBAH DOA TITIPAN
    if (showAddTitipanDialog) {
        var senderName by remember { mutableStateOf("") }
        var prayerText by remember { mutableStateOf("") }
        var targetLocation by remember { mutableStateOf("Multazam") }
        val locationOptions = listOf("Multazam", "Hijir Ismail", "Raudhah", "Arafah", "Bebas / Tawaf")

        Dialog(onDismissRequest = { showAddTitipanDialog = false }) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Tambah Titipan Doa",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Emerald800
                        )
                        IconButton(onClick = { showAddTitipanDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Tutup")
                        }
                    }

                    OutlinedTextField(
                        value = senderName,
                        onValueChange = { senderName = it },
                        label = { Text("Nama Kerabat / Pengirim Titipan") },
                        placeholder = { Text("Contoh: Ibu Fatimah, Kakak Ahmad") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = prayerText,
                        onValueChange = { prayerText = it },
                        label = { Text("Isi Doa Titipan") },
                        placeholder = { Text("Contoh: Mohon didoakan agar rezeki berkah, haji mabrur...") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Lokasi Pilihan Doa:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        locationOptions.take(3).forEach { loc ->
                            val isSelected = targetLocation == loc
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { targetLocation = loc }
                            ) {
                                Text(
                                    text = loc,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        locationOptions.drop(3).forEach { loc ->
                            val isSelected = targetLocation == loc
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { targetLocation = loc }
                            ) {
                                Text(
                                    text = loc,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(onClick = { showAddTitipanDialog = false }) {
                            Text("Batal")
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                if (senderName.isNotBlank() && prayerText.isNotBlank()) {
                                    onAddTitipanDoa(senderName.trim(), prayerText.trim(), targetLocation)
                                    showAddTitipanDialog = false
                                }
                            },
                            enabled = senderName.isNotBlank() && prayerText.isNotBlank(),
                            colors = ButtonDefaults.buttonColors(containerColor = Emerald800)
                        ) {
                            Text("Simpan Titipan Doa")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileInfoRow(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Emerald800,
            modifier = Modifier
                .size(20.dp)
                .padding(top = 2.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
