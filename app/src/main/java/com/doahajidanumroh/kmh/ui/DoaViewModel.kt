package com.doahajidanumroh.kmh.ui

import android.app.Application
import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.doahajidanumroh.kmh.data.local.AppDatabase
import com.doahajidanumroh.kmh.data.local.PersonalProfileEntity
import com.doahajidanumroh.kmh.data.local.TitipanDoaEntity
import com.doahajidanumroh.kmh.data.model.Chapter
import com.doahajidanumroh.kmh.data.model.DoaItem
import com.doahajidanumroh.kmh.data.model.TasbihPreset
import com.doahajidanumroh.kmh.data.repository.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DoaViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = DoaRepository(
        bookmarkDao = db.bookmarkDao(),
        checklistDao = db.checklistDao(),
        personalProfileDao = db.personalProfileDao(),
        titipanDoaDao = db.titipanDoaDao()
    )

    val chapters: List<Chapter> = repository.getChapters()
    val rituals: List<RitualStep> = ChecklistData.rituals
    val tasbihPresets: List<TasbihPreset> = TasbihData.presets
    val jamaQasharList: List<JamaQasharItem> = SholatJamaQasharData.items

    // Personal Profile & Titipan Doa State
    val personalProfile: StateFlow<PersonalProfileEntity?> = repository.getPersonalProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val titipanDoaList: StateFlow<List<TitipanDoaEntity>> = repository.getAllTitipanDoa()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Splash screen state
    private val _hasSeenSplash = MutableStateFlow(false)
    val hasSeenSplash: StateFlow<Boolean> = _hasSeenSplash.asStateFlow()

    // Light / Dark Theme mode
    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    // Search
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<DoaItem>>(emptyList())
    val searchResults: StateFlow<List<DoaItem>> = _searchResults.asStateFlow()

    // Filter Chips: show only bookmarked
    private val _showOnlySaved = MutableStateFlow(false)
    val showOnlySaved: StateFlow<Boolean> = _showOnlySaved.asStateFlow()

    // Filter Chips: active chapter filter (null = all)
    private val _selectedChapterFilterId = MutableStateFlow<String?>(null)
    val selectedChapterFilterId: StateFlow<String?> = _selectedChapterFilterId.asStateFlow()

    // Expanded translations set (by doaId)
    private val _expandedTranslationIds = MutableStateFlow<Set<String>>(emptySet())
    val expandedTranslationIds: StateFlow<Set<String>> = _expandedTranslationIds.asStateFlow()

    // Bookmarks
    val bookmarkIds: StateFlow<List<String>> = repository.getBookmarkIds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarkedDoas: StateFlow<List<DoaItem>> = repository.getBookmarkedDoas()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Checklist completed IDs
    val completedChecklistIds: StateFlow<Set<String>> = repository.getChecklistEntities()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        .let { flow ->
            val setFlow = MutableStateFlow<Set<String>>(emptySet())
            viewModelScope.launch {
                flow.collect { entities ->
                    setFlow.value = entities.filter { it.isCompleted }.map { it.ritualId }.toSet()
                }
            }
            setFlow.asStateFlow()
        }

    // Font size factor for Arabic text: 28f default (LPMQ)
    private val _arabicFontSize = MutableStateFlow(28f)
    val arabicFontSize: StateFlow<Float> = _arabicFontSize.asStateFlow()

    // Tasbih State
    private val _currentTasbihPreset = MutableStateFlow(tasbihPresets.first())
    val currentTasbihPreset: StateFlow<TasbihPreset> = _currentTasbihPreset.asStateFlow()

    private val _tasbihCount = MutableStateFlow(0)
    val tasbihCount: StateFlow<Int> = _tasbihCount.asStateFlow()

    private val _tasbihLaps = MutableStateFlow(0)
    val tasbihLaps: StateFlow<Int> = _tasbihLaps.asStateFlow()

    // Audio Download & Playback State
    private val audioPrefs = application.getSharedPreferences("doa_audio_downloads", Context.MODE_PRIVATE)
    private val _downloadedAudioIds = MutableStateFlow<Set<String>>(
        audioPrefs.getStringSet("downloaded_ids", emptySet())?.toSet() ?: emptySet()
    )
    val downloadedAudioIds: StateFlow<Set<String>> = _downloadedAudioIds.asStateFlow()

    // Active downloading progress: doaId -> progress (0f..1f)
    private val _downloadingAudioProgress = MutableStateFlow<Map<String, Float>>(emptyMap())
    val downloadingAudioProgress: StateFlow<Map<String, Float>> = _downloadingAudioProgress.asStateFlow()

    // Currently playing Doa ID
    private val _activePlayingDoaId = MutableStateFlow<String?>(null)
    val activePlayingDoaId: StateFlow<String?> = _activePlayingDoaId.asStateFlow()

    private val _isPlayingAudio = MutableStateFlow(false)
    val isPlayingAudio: StateFlow<Boolean> = _isPlayingAudio.asStateFlow()

    private val _audioProgress = MutableStateFlow(0f)
    val audioProgress: StateFlow<Float> = _audioProgress.asStateFlow()

    private var audioJob: Job? = null

    fun dismissSplash() {
        _hasSeenSplash.value = true
    }

    fun openLandingScreen() {
        _hasSeenSplash.value = false
    }

    fun toggleDarkMode() {
        _isDarkMode.value = !_isDarkMode.value
    }

    fun toggleShowOnlySaved() {
        _showOnlySaved.value = !_showOnlySaved.value
        if (_showOnlySaved.value) {
            _selectedChapterFilterId.value = null
            _searchQuery.value = ""
            _searchResults.value = emptyList()
        }
    }

    fun setChapterFilter(chapterId: String?) {
        _selectedChapterFilterId.value = chapterId
        if (chapterId != null) {
            _showOnlySaved.value = false
            _searchQuery.value = ""
            _searchResults.value = emptyList()
        }
    }

    fun toggleTranslation(doaId: String) {
        val current = _expandedTranslationIds.value.toMutableSet()
        if (current.contains(doaId)) {
            current.remove(doaId)
        } else {
            current.add(doaId)
        }
        _expandedTranslationIds.value = current
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        _searchResults.value = if (query.isNotBlank()) {
            repository.searchDoas(query)
        } else {
            emptyList()
        }
    }

    fun setArabicFontSize(size: Float) {
        _arabicFontSize.value = size
    }

    fun toggleBookmark(doaId: String) {
        viewModelScope.launch {
            val isFav = bookmarkIds.value.contains(doaId)
            repository.toggleBookmark(doaId, isFav)
        }
    }

    fun toggleRitualChecklist(ritualId: String) {
        viewModelScope.launch {
            val isDone = completedChecklistIds.value.contains(ritualId)
            repository.toggleChecklist(ritualId, !isDone)
            triggerHapticFeedback(50)
        }
    }

    fun selectTasbihPreset(preset: TasbihPreset) {
        _currentTasbihPreset.value = preset
        _tasbihCount.value = 0
        _tasbihLaps.value = 0
    }

    fun incrementTasbih() {
        val target = _currentTasbihPreset.value.targetCount
        val next = _tasbihCount.value + 1
        if (next >= target) {
            _tasbihCount.value = 0
            _tasbihLaps.value += 1
            triggerHapticFeedback(120)
        } else {
            _tasbihCount.value = next
            triggerHapticFeedback(40)
        }
    }

    fun resetTasbih() {
        _tasbihCount.value = 0
        _tasbihLaps.value = 0
        triggerHapticFeedback(60)
    }

    // Download Audio Methods
    fun startDownloadAudio(doaId: String) {
        if (_downloadedAudioIds.value.contains(doaId) || _downloadingAudioProgress.value.containsKey(doaId)) return
        viewModelScope.launch {
            val totalSteps = 10
            for (step in 1..totalSteps) {
                delay(120)
                _downloadingAudioProgress.value = _downloadingAudioProgress.value + (doaId to (step / totalSteps.toFloat()))
            }
            val updated = _downloadedAudioIds.value + doaId
            _downloadedAudioIds.value = updated
            audioPrefs.edit().putStringSet("downloaded_ids", updated).apply()
            _downloadingAudioProgress.value = _downloadingAudioProgress.value - doaId
            triggerHapticFeedback(50)
        }
    }

    fun deleteDownloadedAudio(doaId: String) {
        if (_activePlayingDoaId.value == doaId) {
            stopAudio()
        }
        val updated = _downloadedAudioIds.value - doaId
        _downloadedAudioIds.value = updated
        audioPrefs.edit().putStringSet("downloaded_ids", updated).apply()
        triggerHapticFeedback(30)
    }

    fun toggleAudioForDoa(doaId: String) {
        if (_activePlayingDoaId.value == doaId && _isPlayingAudio.value) {
            // Pause current
            audioJob?.cancel()
            _isPlayingAudio.value = false
        } else {
            val isNewDoa = _activePlayingDoaId.value != doaId
            _activePlayingDoaId.value = doaId
            _isPlayingAudio.value = true
            if (isNewDoa) {
                _audioProgress.value = 0f
            }
            triggerHapticFeedback(30)
            audioJob?.cancel()
            audioJob = viewModelScope.launch {
                while (_audioProgress.value < 1f && _isPlayingAudio.value && _activePlayingDoaId.value == doaId) {
                    delay(250)
                    val next = (_audioProgress.value + 0.02f).coerceAtMost(1f)
                    _audioProgress.value = next
                }
                if (_audioProgress.value >= 1f && _activePlayingDoaId.value == doaId) {
                    _isPlayingAudio.value = false
                    _audioProgress.value = 0f
                }
            }
        }
    }

    fun seekAudioProgress(progress: Float) {
        _audioProgress.value = progress.coerceIn(0f, 1f)
    }

    fun getAudioFileSize(doaId: String): String {
        val hash = kotlin.math.abs(doaId.hashCode())
        val mb = 0.9f + (hash % 15) * 0.11f
        return String.format(java.util.Locale.US, "%.1f MB", mb)
    }

    fun getAudioDuration(doaId: String): String {
        val hash = kotlin.math.abs(doaId.hashCode())
        val sec = 30 + (hash % 45)
        val m = sec / 60
        val s = sec % 60
        return String.format(java.util.Locale.US, "%d:%02d", m, s)
    }

    fun toggleAudioSimulation() {
        val currentId = _activePlayingDoaId.value ?: "d2_1"
        toggleAudioForDoa(currentId)
    }

    fun stopAudio() {
        audioJob?.cancel()
        _isPlayingAudio.value = false
        _audioProgress.value = 0f
        _activePlayingDoaId.value = null
    }

    private fun triggerHapticFeedback(durationMs: Long) {
        try {
            val context = getApplication<Application>().applicationContext
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                val vibrator = vibratorManager?.defaultVibrator
                vibrator?.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                vibrator?.vibrate(durationMs)
            }
        } catch (_: Exception) {
            // Ignore if vibration is not supported
        }
    }

    fun getAllDoas(): List<DoaItem> {
        return DoaDataSource.doas
    }

    fun getDoasForChapter(chapterId: String): List<DoaItem> {
        return repository.getDoasByChapter(chapterId)
    }

    fun getDoa(doaId: String): DoaItem? {
        return repository.getDoaById(doaId)
    }

    fun savePersonalProfile(profile: PersonalProfileEntity) {
        viewModelScope.launch {
            repository.savePersonalProfile(profile)
        }
    }

    fun addTitipanDoa(senderName: String, doaContent: String, targetLocation: String) {
        viewModelScope.launch {
            repository.addTitipanDoa(senderName, doaContent, targetLocation)
        }
    }

    fun toggleTitipanDoaStatus(id: Long, currentPrayed: Boolean) {
        viewModelScope.launch {
            repository.toggleTitipanDoaStatus(id, currentPrayed)
        }
    }

    fun deleteTitipanDoa(id: Long) {
        viewModelScope.launch {
            repository.deleteTitipanDoa(id)
        }
    }
}
