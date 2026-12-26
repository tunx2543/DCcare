package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppThemeMode
import com.example.data.local.BookmarkRepository
import com.example.data.local.PetAppTheme
import com.example.data.local.PetCareDatabase
import com.example.data.local.PetProfileEntity
import com.example.data.local.PetProfileRepository
import com.example.data.local.SymptomLogEntity
import com.example.data.local.SymptomLogRepository
import com.example.data.local.ThemePreferences
import com.example.data.model.DailyTip
import com.example.data.model.FirstAidGuide
import com.example.data.model.FoodItem
import com.example.data.model.FoodSafetyLevel
import com.example.data.model.KnowledgeCategory
import com.example.data.model.PetArticle
import com.example.data.model.PetLifeStage
import com.example.data.model.PetSpecies
import com.example.data.model.ReferenceSource
import com.example.data.model.SeverityLevel
import com.example.data.model.SymptomGuide
import com.example.data.model.VaccineScheduleItem
import com.example.data.repository.ExtraGuidesData
import com.example.data.repository.PetContentData
import com.example.data.repository.SymptomContentData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class MainTab {
    HOME,
    SYMPTOMS,
    KNOWLEDGE,
    TOOLS
}

enum class ToolSubScreen {
    HUB,
    PET_PROFILES,
    SYMPTOM_LOG,
    CALCULATOR,
    FOOD_SAFETY,
    VACCINES,
    FIRST_AID,
    BOOKMARKS,
    REFERENCES
}

data class PetCareUiState(
    val selectedTab: MainTab = MainTab.HOME,
    val selectedToolSubScreen: ToolSubScreen = ToolSubScreen.HUB,
    val activeSpecies: PetSpecies = PetSpecies.ALL,
    val selectedCategory: KnowledgeCategory = KnowledgeCategory.ALL,
    val selectedSeverity: SeverityLevel? = null,
    val selectedFoodSafety: FoodSafetyLevel? = null,
    val vaccineSpecies: PetSpecies = PetSpecies.DOG,
    val symptomQuery: String = "",
    val knowledgeQuery: String = "",
    val foodQuery: String = "",
    val activeArticle: PetArticle? = null,
    val activeSymptom: SymptomGuide? = null,
    val bookmarkedIds: Set<String> = emptySet(),
    val petProfiles: List<PetProfileEntity> = emptyList(),
    val symptomLogs: List<SymptomLogEntity> = emptyList(),
    val selectedTheme: PetAppTheme = PetAppTheme.PAW_PEACH,
    val selectedThemeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val showThemePicker: Boolean = false,
    val showUnifiedSearch: Boolean = false,
    val unifiedSearchQuery: String = "",
    val calcSpecies: PetSpecies = PetSpecies.DOG,
    val calcWeightKg: Float = 5.0f,
    val calcLifeStage: PetLifeStage = PetLifeStage.ADULT_INDOOR,
    val dailyTipIndex: Int = 0,
    val allArticles: List<PetArticle> = PetContentData.articles,
    val allSymptoms: List<SymptomGuide> = SymptomContentData.symptoms,
    val allFoods: List<FoodItem> = ExtraGuidesData.foods,
    val allVaccines: List<VaccineScheduleItem> = ExtraGuidesData.vaccines,
    val allFirstAid: List<FirstAidGuide> = ExtraGuidesData.firstAidGuides,
    val dailyTips: List<DailyTip> = ExtraGuidesData.dailyTips,
    val referenceSources: List<ReferenceSource> = ExtraGuidesData.referenceSources
) {
    val currentDailyTip: DailyTip
        get() = dailyTips[dailyTipIndex % dailyTips.size]

    val filteredFeaturedArticles: List<PetArticle>
        get() = allArticles.filter { it.isFeatured && activeSpecies.matches(it.species) }
            .ifEmpty { allArticles.filter { activeSpecies.matches(it.species) }.take(3) }

    val urgentSymptomsPreview: List<SymptomGuide>
        get() = allSymptoms.filter {
            it.severity == SeverityLevel.EMERGENCY && activeSpecies.matches(it.species)
        }.take(3)

    val filteredSymptoms: List<SymptomGuide>
        get() = allSymptoms.filter { symptom ->
            val matchSpecies = activeSpecies.matches(symptom.species)
            val matchSeverity = selectedSeverity == null || symptom.severity == selectedSeverity
            val q = symptomQuery.trim().lowercase()
            val matchQuery = q.isEmpty() ||
                symptom.name.lowercase().contains(q) ||
                symptom.summary.lowercase().contains(q) ||
                symptom.bodySystem.lowercase().contains(q) ||
                symptom.commonCauses.any { it.lowercase().contains(q) }
            matchSpecies && matchSeverity && matchQuery
        }

    val filteredArticles: List<PetArticle>
        get() = allArticles.filter { article ->
            val matchSpecies = activeSpecies.matches(article.species)
            val matchCat = selectedCategory == KnowledgeCategory.ALL || article.category == selectedCategory
            val q = knowledgeQuery.trim().lowercase()
            val matchQuery = q.isEmpty() ||
                article.title.lowercase().contains(q) ||
                article.subtitle.lowercase().contains(q) ||
                article.category.label.lowercase().contains(q)
            matchSpecies && matchCat && matchQuery
        }

    val filteredFoods: List<FoodItem>
        get() = allFoods.filter { food ->
            val matchSpecies = activeSpecies.matches(food.species)
            val matchSafety = selectedFoodSafety == null || food.safety == selectedFoodSafety
            val q = foodQuery.trim().lowercase()
            val matchQuery = q.isEmpty() ||
                food.name.lowercase().contains(q) ||
                food.reason.lowercase().contains(q)
            matchSpecies && matchSafety && matchQuery
        }

    val filteredVaccines: List<VaccineScheduleItem>
        get() = allVaccines.filter { it.species == vaccineSpecies }

    val bookmarkedArticles: List<PetArticle>
        get() = allArticles.filter { it.id in bookmarkedIds }

    val bookmarkedSymptoms: List<SymptomGuide>
        get() = allSymptoms.filter { it.id in bookmarkedIds }
}

class PetCareViewModel(application: Application) : AndroidViewModel(application) {
    private val db = PetCareDatabase.getInstance(application)
    private val bookmarkRepository = BookmarkRepository(db.bookmarkDao())
    private val petProfileRepository = PetProfileRepository(db.petProfileDao())
    private val symptomLogRepository = SymptomLogRepository(db.symptomLogDao())
    private val themePreferences = ThemePreferences(application)

    private val localState = MutableStateFlow(PetCareUiState())

    val uiState: StateFlow<PetCareUiState> = combine(
        combine(
            localState,
            bookmarkRepository.bookmarkedIds,
            petProfileRepository.profiles,
            symptomLogRepository.logs
        ) { state, bookmarks, profiles, logs ->
            state.copy(
                bookmarkedIds = bookmarks.toSet(),
                petProfiles = profiles,
                symptomLogs = logs
            )
        },
        themePreferences.selectedTheme,
        themePreferences.selectedMode
    ) { state, theme, mode ->
        state.copy(
            selectedTheme = theme,
            selectedThemeMode = mode
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PetCareUiState()
    )

    fun selectTab(tab: MainTab) {
        localState.value = localState.value.copy(
            selectedTab = tab,
            activeArticle = null,
            activeSymptom = null,
            selectedToolSubScreen = if (tab == MainTab.TOOLS) ToolSubScreen.HUB else localState.value.selectedToolSubScreen
        )
    }

    fun openToolSubScreen(subScreen: ToolSubScreen) {
        localState.value = localState.value.copy(
            selectedTab = MainTab.TOOLS,
            selectedToolSubScreen = subScreen,
            activeArticle = null,
            activeSymptom = null
        )
    }

    fun backToToolsHub() {
        localState.value = localState.value.copy(selectedToolSubScreen = ToolSubScreen.HUB)
    }

    fun setSpecies(species: PetSpecies) {
        localState.value = localState.value.copy(
            activeSpecies = species,
            vaccineSpecies = if (species == PetSpecies.ALL) localState.value.vaccineSpecies else species
        )
    }

    fun setCategory(category: KnowledgeCategory) {
        localState.value = localState.value.copy(selectedCategory = category)
    }

    fun setSeverityFilter(severity: SeverityLevel?) {
        val current = localState.value.selectedSeverity
        localState.value = localState.value.copy(
            selectedSeverity = if (current == severity) null else severity
        )
    }

    fun setFoodSafetyFilter(safety: FoodSafetyLevel?) {
        val current = localState.value.selectedFoodSafety
        localState.value = localState.value.copy(
            selectedFoodSafety = if (current == safety) null else safety
        )
    }

    fun setVaccineSpecies(species: PetSpecies) {
        localState.value = localState.value.copy(vaccineSpecies = species)
    }

    fun updateSymptomQuery(query: String) {
        localState.value = localState.value.copy(symptomQuery = query)
    }

    fun updateKnowledgeQuery(query: String) {
        localState.value = localState.value.copy(knowledgeQuery = query)
    }

    fun updateFoodQuery(query: String) {
        localState.value = localState.value.copy(foodQuery = query)
    }

    fun openArticle(article: PetArticle) {
        localState.value = localState.value.copy(activeArticle = article, activeSymptom = null)
    }

    fun openSymptom(symptom: SymptomGuide) {
        localState.value = localState.value.copy(activeSymptom = symptom, activeArticle = null)
    }

    fun closeDetail() {
        localState.value = localState.value.copy(activeArticle = null, activeSymptom = null)
    }

    fun nextDailyTip() {
        localState.value = localState.value.copy(
            dailyTipIndex = (localState.value.dailyTipIndex + 1) % ExtraGuidesData.dailyTips.size
        )
    }

    fun toggleBookmark(itemId: String, itemType: String) {
        viewModelScope.launch {
            bookmarkRepository.toggleBookmark(itemId, itemType)
        }
    }

    fun setCalcSpecies(species: PetSpecies) {
        localState.value = localState.value.copy(calcSpecies = species)
    }

    fun setCalcWeight(weightKg: Float) {
        localState.value = localState.value.copy(calcWeightKg = weightKg.coerceIn(0.5f, 60f))
    }

    fun setCalcLifeStage(stage: PetLifeStage) {
        localState.value = localState.value.copy(calcLifeStage = stage)
    }

    fun savePetProfile(profile: PetProfileEntity) {
        viewModelScope.launch {
            petProfileRepository.saveProfile(profile)
        }
    }

    fun deletePetProfile(id: Long) {
        viewModelScope.launch {
            petProfileRepository.deleteProfile(id)
        }
    }

    fun saveSymptomLog(log: SymptomLogEntity) {
        viewModelScope.launch {
            symptomLogRepository.saveLog(log)
        }
    }

    fun deleteSymptomLog(log: SymptomLogEntity) {
        viewModelScope.launch {
            symptomLogRepository.deleteLog(log.id)
            if (log.photoPath.isNotBlank()) {
                runCatching { java.io.File(log.photoPath).delete() }
            }
        }
    }

    fun openThemePicker() {
        localState.value = localState.value.copy(showThemePicker = true)
    }

    fun closeThemePicker() {
        localState.value = localState.value.copy(showThemePicker = false)
    }

    fun selectTheme(theme: PetAppTheme) {
        viewModelScope.launch {
            themePreferences.setTheme(theme)
        }
    }

    fun selectThemeMode(mode: AppThemeMode) {
        viewModelScope.launch {
            themePreferences.setMode(mode)
        }
    }

    fun openUnifiedSearch() {
        localState.value = localState.value.copy(showUnifiedSearch = true)
    }

    fun closeUnifiedSearch() {
        localState.value = localState.value.copy(showUnifiedSearch = false)
    }

    fun updateUnifiedSearchQuery(query: String) {
        localState.value = localState.value.copy(unifiedSearchQuery = query)
    }
}
