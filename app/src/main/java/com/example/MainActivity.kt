package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.DoaViewModel
import com.example.ui.components.FontSizeDialog
import com.example.ui.components.InfoDialog
import com.example.ui.screens.*
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.MyApplicationTheme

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

    val mainBottomTabs = setOf("tab_doa", "tab_jama", "tab_tasbih", "tab_catatan")
    val showBottomBar = currentRoute in mainBottomTabs

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        selected = currentRoute == "tab_doa",
                        onClick = {
                            if (currentRoute != "tab_doa") {
                                navController.navigate("tab_doa") {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                contentDescription = "Doa Manasik"
                            )
                        },
                        label = { Text("Doa Manasik", fontWeight = if (currentRoute == "tab_doa") FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Emerald800,
                            indicatorColor = Emerald800,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_tab_doa")
                    )

                    NavigationBarItem(
                        selected = currentRoute == "tab_jama",
                        onClick = {
                            if (currentRoute != "tab_jama") {
                                navController.navigate("tab_jama") {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = "Jama' Qashar"
                            )
                        },
                        label = { Text("Jama' Qashar", fontWeight = if (currentRoute == "tab_jama") FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Emerald800,
                            indicatorColor = Emerald800,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_tab_jama")
                    )

                    NavigationBarItem(
                        selected = currentRoute == "tab_tasbih",
                        onClick = {
                            if (currentRoute != "tab_tasbih") {
                                navController.navigate("tab_tasbih") {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Autorenew,
                                contentDescription = "Hitung Thawaf"
                            )
                        },
                        label = { Text("Hitung Thawaf", fontWeight = if (currentRoute == "tab_tasbih") FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Emerald800,
                            indicatorColor = Emerald800,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_tab_tasbih")
                    )

                    NavigationBarItem(
                        selected = currentRoute == "tab_catatan",
                        onClick = {
                            if (currentRoute != "tab_catatan") {
                                navController.navigate("tab_catatan") {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Catatan & Doa"
                            )
                        },
                        label = { Text("Catatan & Doa", fontWeight = if (currentRoute == "tab_catatan") FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Emerald800,
                            indicatorColor = Emerald800,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_tab_catatan")
                    )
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
                    onOpenInfoDialog = { showInfoDialog = true }
                )
            }

            composable("tab_jama") {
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
