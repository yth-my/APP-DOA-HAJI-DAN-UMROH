package com.doahajidanumroh.kmh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Autorenew
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.doahajidanumroh.kmh.ui.DoaViewModel
import com.doahajidanumroh.kmh.ui.components.FontSizeDialog
import com.doahajidanumroh.kmh.ui.components.InfoDialog
import com.doahajidanumroh.kmh.ui.screens.*
import com.doahajidanumroh.kmh.ui.theme.Emerald800
import com.doahajidanumroh.kmh.ui.theme.GoldPrimary
import com.doahajidanumroh.kmh.ui.theme.MyApplicationTheme

private data class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val contentDescription: String,
    val testTag: String
)

class MainActivity : ComponentActivity() {

    private val viewModel: DoaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()
            MyApplicationTheme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DoaHajiApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun DoaHajiApp(viewModel: DoaViewModel) {
    val hasSeenSplash by viewModel.hasSeenSplash.collectAsStateWithLifecycle()

    if (!hasSeenSplash) {
        SplashScreen(
            onContinue = { viewModel.dismissSplash() }
        )
        return
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Tampilan awal aktif: tekan tombol kembali pada tab utama untuk kembali ke halaman sampul
    BackHandler(enabled = hasSeenSplash && currentRoute == "tab_doa") {
        viewModel.openLandingScreen()
    }

    var showFontSizeDialog by remember { mutableStateOf(false) }
    var showInfoDialog by remember { mutableStateOf(false) }

    val chapters = viewModel.chapters
    val allDoas = viewModel.getAllDoas()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val bookmarkIds by viewModel.bookmarkIds.collectAsStateWithLifecycle()
    val bookmarkedDoas by viewModel.bookmarkedDoas.collectAsStateWithLifecycle()
    val completedChecklistIds by viewModel.completedChecklistIds.collectAsStateWithLifecycle()
    val arabicFontSize by viewModel.arabicFontSize.collectAsStateWithLifecycle()
    val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()
    val showOnlySaved by viewModel.showOnlySaved.collectAsStateWithLifecycle()
    val selectedChapterId by viewModel.selectedChapterFilterId.collectAsStateWithLifecycle()
    val expandedTranslationIds by viewModel.expandedTranslationIds.collectAsStateWithLifecycle()

    val currentTasbihPreset by viewModel.currentTasbihPreset.collectAsStateWithLifecycle()
    val tasbihCount by viewModel.tasbihCount.collectAsStateWithLifecycle()
    val tasbihLaps by viewModel.tasbihLaps.collectAsStateWithLifecycle()

    val isPlayingAudio by viewModel.isPlayingAudio.collectAsStateWithLifecycle()
    val audioProgress by viewModel.audioProgress.collectAsStateWithLifecycle()
    val downloadedAudioIds by viewModel.downloadedAudioIds.collectAsStateWithLifecycle()
    val downloadingAudioProgress by viewModel.downloadingAudioProgress.collectAsStateWithLifecycle()
    val activePlayingDoaId by viewModel.activePlayingDoaId.collectAsStateWithLifecycle()

    val personalProfile by viewModel.personalProfile.collectAsStateWithLifecycle()
    val titipanDoaList by viewModel.titipanDoaList.collectAsStateWithLifecycle()

    // Urutan menu bawah: Manasik, Thawaf, Cek Porsi (tengah, tombol
    // melingkar mengambang), Doa Pilihan, Catatan.
    val bottomTabs = remember {
        listOf(
            BottomNavTab(
                route = "tab_doa",
                label = "Manasik",
                selectedIcon = Icons.AutoMirrored.Filled.MenuBook,
                unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
                contentDescription = "Doa & Tata Cara Manasik",
                testTag = "nav_tab_doa"
            ),
            BottomNavTab(
                route = "tab_tasbih",
                label = "Thawaf",
                selectedIcon = Icons.Filled.Autorenew,
                unselectedIcon = Icons.Outlined.Autorenew,
                contentDescription = "Hitung Putaran Thawaf, Sa'i & Tasbih",
                testTag = "nav_tab_tasbih"
            ),
            BottomNavTab(
                route = "tab_cek_porsi",
                label = "Cek Porsi",
                selectedIcon = Icons.Filled.Search,
                unselectedIcon = Icons.Filled.Search,
                contentDescription = "Cek Nomor Porsi Haji",
                testTag = "nav_tab_cek_porsi"
            ),
            BottomNavTab(
                route = "tab_jama",
                label = "Doa Pilihan",
                selectedIcon = Icons.Filled.Mosque,
                unselectedIcon = Icons.Outlined.Mosque,
                contentDescription = "Doa Pilihan termasuk Al-Khulashoh",
                testTag = "nav_tab_jama"
            ),
            BottomNavTab(
                route = "tab_catatan",
                label = "Catatan",
                selectedIcon = Icons.Filled.Person,
                unselectedIcon = Icons.Outlined.Person,
                contentDescription = "Catatan, Profil Jamaah & Titipan Doa",
                testTag = "nav_tab_catatan"
            )
        )
    }

    fun navigateToTab(route: String) {
        if (currentRoute != route) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    val mainBottomTabs = remember { bottomTabs.map { it.route }.toSet() }
    val showBottomBar = currentRoute in mainBottomTabs

    Scaffold(
        floatingActionButtonPosition = FabPosition.Center,
        floatingActionButton = {
            if (showBottomBar) {
                val cekPorsiSelected = currentRoute == "tab_cek_porsi"
                // Tombol tengah melingkar agak besar, mengambang menonjol
                // ke atas dari bottom bar; labelnya di bawah lingkaran.
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.offset(y = 34.dp)
                ) {
                    Surface(
                        onClick = { navigateToTab("tab_cek_porsi") },
                        shape = CircleShape,
                        color = if (cekPorsiSelected) GoldPrimary else Emerald800,
                        contentColor = Color.White,
                        shadowElevation = 8.dp,
                        border = BorderStroke(4.dp, MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .size(60.dp)
                            .testTag("nav_tab_cek_porsi")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Cek Nomor Porsi Haji",
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                    Text(
                        text = "Cek Porsi",
                        fontSize = 10.sp,
                        fontWeight = if (cekPorsiSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (cekPorsiSelected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        },
        bottomBar = {
            if (showBottomBar) {
                // Tinggi 66.dp hanya untuk isi menu; inset navigation bar sistem
                // ditambahkan di luarnya agar menu tidak terpotong saat edge-to-edge.
                val navigationBarBottomPadding =
                    WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 3.dp,
                    windowInsets = WindowInsets.navigationBars,
                    modifier = Modifier.height(66.dp + navigationBarBottomPadding)
                ) {
                    bottomTabs.forEach { tab ->
                        val isSelected = currentRoute == tab.route
                        if (tab.route == "tab_cek_porsi") {
                            // Ruang kosong di tengah untuk tombol melingkar
                            // mengambang (labelnya digambar tombol itu sendiri).
                            NavigationBarItem(
                                selected = false,
                                onClick = { navigateToTab(tab.route) },
                                icon = { Box(modifier = Modifier.size(21.dp)) },
                                label = {
                                    Text(
                                        text = "",
                                        fontSize = 10.sp,
                                        maxLines = 1
                                    )
                                },
                                alwaysShowLabel = true,
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = Color.Transparent
                                )
                            )
                            return@forEach
                        }
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { navigateToTab(tab.route) },
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tab.contentDescription,
                                    modifier = Modifier.size(21.dp)
                                )
                            },
                            label = {
                                Text(
                                    text = tab.label,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                            },
                            alwaysShowLabel = true,
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primary,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag(tab.testTag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "tab_doa",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("tab_doa") {
                HomeScreen(
                    chapters = chapters,
                    allDoas = allDoas,
                    searchQuery = searchQuery,
                    searchResults = searchResults,
                    bookmarkIds = bookmarkIds,
                    showOnlySaved = showOnlySaved,
                    selectedChapterId = selectedChapterId,
                    expandedTranslationIds = expandedTranslationIds,
                    arabicFontSize = arabicFontSize,
                    isDarkMode = isDarkMode,
                    downloadedAudioIds = downloadedAudioIds,
                    downloadingAudioProgress = downloadingAudioProgress,
                    activePlayingDoaId = activePlayingDoaId,
                    isPlayingAudio = isPlayingAudio,
                    audioProgress = audioProgress,
                    onSearchChange = { viewModel.setSearchQuery(it) },
                    onToggleShowOnlySaved = { viewModel.toggleShowOnlySaved() },
                    onSelectChapterFilter = { viewModel.setChapterFilter(it) },
                    onToggleTranslation = { viewModel.toggleTranslation(it) },
                    onDoaClick = { doaId -> navController.navigate("doa/$doaId") },
                    onBookmarkToggle = { viewModel.toggleBookmark(it) },
                    onDownloadAudio = { viewModel.startDownloadAudio(it) },
                    onDeleteAudio = { viewModel.deleteDownloadedAudio(it) },
                    onTogglePlayAudio = { viewModel.toggleAudioForDoa(it) },
                    getAudioFileSize = { viewModel.getAudioFileSize(it) },
                    getAudioDuration = { viewModel.getAudioDuration(it) },
                    onOpenFontSizeDialog = { showFontSizeDialog = true },
                    onToggleDarkMode = { viewModel.toggleDarkMode() },
                    onOpenInfoDialog = { showInfoDialog = true },
                    onChapterClick = { chapterId -> navController.navigate("chapter/$chapterId") }
                )
            }

            composable("tab_jama") {
                DoaPilihanScreen(
                    chapters = chapters,
                    onChapterClick = { chapterId -> navController.navigate("chapter/$chapterId") },
                    onJamaQasharClick = { navController.navigate("jama_qashar") }
                )
            }

            composable("jama_qashar") {
                JamaQasharScreen(
                    items = viewModel.jamaQasharList,
                    arabicFontSize = arabicFontSize
                )
            }

            composable("tab_tasbih") {
                TasbihScreen(
                    presets = viewModel.tasbihPresets,
                    currentPreset = currentTasbihPreset,
                    count = tasbihCount,
                    laps = tasbihLaps,
                    onPresetSelect = { viewModel.selectTasbihPreset(it) },
                    onIncrement = { viewModel.incrementTasbih() },
                    onReset = { viewModel.resetTasbih() },
                    onBackClick = {
                        if (navController.previousBackStackEntry != null) {
                            navController.popBackStack()
                        } else {
                            navController.navigate("tab_doa")
                        }
                    }
                )
            }

            composable("tab_cek_porsi") {
                CekPorsiScreen(nomorPorsiTersimpan = personalProfile?.passportNumber ?: "")
            }

            composable("tab_catatan") {
                CatatanKhmScreen(
                    rituals = viewModel.rituals,
                    completedIds = completedChecklistIds,
                    profile = personalProfile,
                    titipanDoas = titipanDoaList,
                    onSaveProfile = { viewModel.savePersonalProfile(it) },
                    onAddTitipanDoa = { name, doa, loc -> viewModel.addTitipanDoa(name, doa, loc) },
                    onToggleTitipanPrayed = { id, currentPrayed -> viewModel.toggleTitipanDoaStatus(id, currentPrayed) },
                    onDeleteTitipanDoa = { viewModel.deleteTitipanDoa(it) },
                    onOpenChecklist = { navController.navigate("checklist") }
                )
            }

            composable(
                route = "chapter/{chapterId}",
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { backStackEntry ->
                val chapterId = backStackEntry.arguments?.getString("chapterId") ?: ""
                val chapter = chapters.find { it.id == chapterId } ?: chapters.first()
                val doas = viewModel.getDoasForChapter(chapterId)

                ChapterDetailScreen(
                    chapter = chapter,
                    doas = doas,
                    bookmarkIds = bookmarkIds,
                    arabicFontSize = arabicFontSize,
                    downloadedAudioIds = downloadedAudioIds,
                    downloadingAudioProgress = downloadingAudioProgress,
                    activePlayingDoaId = activePlayingDoaId,
                    isPlayingAudio = isPlayingAudio,
                    audioProgress = audioProgress,
                    onDownloadAudio = { viewModel.startDownloadAudio(it) },
                    onDeleteAudio = { viewModel.deleteDownloadedAudio(it) },
                    onTogglePlayAudio = { viewModel.toggleAudioForDoa(it) },
                    getAudioFileSize = { viewModel.getAudioFileSize(it) },
                    getAudioDuration = { viewModel.getAudioDuration(it) },
                    onBackClick = { navController.popBackStack() },
                    onDoaClick = { doaId -> navController.navigate("doa/$doaId") },
                    onBookmarkToggle = { viewModel.toggleBookmark(it) }
                )
            }

            composable(
                route = "doa/{doaId}",
                arguments = listOf(navArgument("doaId") { type = NavType.StringType })
            ) { backStackEntry ->
                val doaId = backStackEntry.arguments?.getString("doaId") ?: ""
                val doa = viewModel.getDoa(doaId)

                if (doa != null) {
                    val chapterDoas = viewModel.getDoasForChapter(doa.chapterId)
                    val currentIndex = chapterDoas.indexOfFirst { it.id == doaId }
                    val hasPrevious = currentIndex > 0
                    val hasNext = currentIndex in 0 until (chapterDoas.size - 1)

                    DoaDetailScreen(
                        doa = doa,
                        isBookmarked = bookmarkIds.contains(doa.id),
                        arabicFontSize = arabicFontSize,
                        isPlayingAudio = isPlayingAudio && activePlayingDoaId == doa.id,
                        audioProgress = if (activePlayingDoaId == doa.id) audioProgress else 0f,
                        isAudioDownloaded = downloadedAudioIds.contains(doa.id),
                        isAudioDownloading = downloadingAudioProgress.containsKey(doa.id),
                        downloadProgress = downloadingAudioProgress[doa.id] ?: 0f,
                        audioFileSizeStr = viewModel.getAudioFileSize(doa.id),
                        audioDurationStr = viewModel.getAudioDuration(doa.id),
                        hasPrevious = hasPrevious,
                        hasNext = hasNext,
                        onPreviousClick = {
                            if (hasPrevious) {
                                val prevId = chapterDoas[currentIndex - 1].id
                                viewModel.stopAudio()
                                navController.navigate("doa/$prevId") {
                                    popUpTo("chapter/${doa.chapterId}")
                                }
                            }
                        },
                        onNextClick = {
                            if (hasNext) {
                                val nextId = chapterDoas[currentIndex + 1].id
                                viewModel.stopAudio()
                                navController.navigate("doa/$nextId") {
                                    popUpTo("chapter/${doa.chapterId}")
                                }
                            }
                        },
                        onBookmarkToggle = { viewModel.toggleBookmark(doa.id) },
                        onToggleAudio = { viewModel.toggleAudioForDoa(doa.id) },
                        onDownloadAudio = { viewModel.startDownloadAudio(doa.id) },
                        onDeleteAudio = { viewModel.deleteDownloadedAudio(doa.id) },
                        onOpenFontSizeDialog = { showFontSizeDialog = true },
                        onBackClick = {
                            viewModel.stopAudio()
                            navController.popBackStack()
                        }
                    )
                }
            }

            composable("checklist") {
                ChecklistScreen(
                    rituals = viewModel.rituals,
                    completedIds = completedChecklistIds,
                    onToggleCheck = { viewModel.toggleRitualChecklist(it) },
                    onNavigateChapter = { chapterId -> navController.navigate("chapter/$chapterId") },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable("favorites") {
                FavoritesScreen(
                    bookmarkedDoas = bookmarkedDoas,
                    onDoaClick = { doaId -> navController.navigate("doa/$doaId") },
                    onBookmarkToggle = { viewModel.toggleBookmark(it) },
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }

    if (showFontSizeDialog) {
        FontSizeDialog(
            currentSize = arabicFontSize,
            onSizeSelected = { viewModel.setArabicFontSize(it) },
            onDismiss = { showFontSizeDialog = false }
        )
    }

    if (showInfoDialog) {
        InfoDialog(
            onDismiss = { showInfoDialog = false }
        )
    }
}

// Keep Greeting for backward-compatibility with screenshot tests
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Doa Haji & Umroh $name", modifier = modifier)
}
