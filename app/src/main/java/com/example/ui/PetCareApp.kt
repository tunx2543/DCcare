package com.example.ui

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.screens.ArticleDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.KnowledgeScreen
import com.example.ui.screens.SymptomDetailScreen
import com.example.ui.screens.SymptomsScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.viewmodel.MainTab
import com.example.ui.viewmodel.PetCareUiState
import com.example.ui.viewmodel.PetCareViewModel

private data class NavDestination(
    val tab: MainTab,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val mainDestinations = listOf(
    NavDestination(
        tab = MainTab.HOME,
        label = "หน้าหลัก",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_home"
    ),
    NavDestination(
        tab = MainTab.SYMPTOMS,
        label = "อาการ",
        selectedIcon = Icons.Filled.MedicalServices,
        unselectedIcon = Icons.Outlined.MedicalServices,
        testTag = "nav_symptoms"
    ),
    NavDestination(
        tab = MainTab.KNOWLEDGE,
        label = "ความรู้",
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_knowledge"
    ),
    NavDestination(
        tab = MainTab.TOOLS,
        label = "เครื่องมือ",
        selectedIcon = Icons.Filled.GridView,
        unselectedIcon = Icons.Outlined.GridView,
        testTag = "nav_tools"
    )
)

@Composable
fun PetCareApp(viewModel: PetCareViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val isDetailOpen = state.activeArticle != null || state.activeSymptom != null || state.showUnifiedSearch

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        if (useRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {
                if (!isDetailOpen) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        mainDestinations.forEach { dest ->
                            val selected = state.selectedTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label, style = MaterialTheme.typography.labelSmall) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
                Box(modifier = Modifier.weight(1f)) {
                    PetCareContent(state = state, viewModel = viewModel)
                }
            }
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.statusBars,
                bottomBar = {
                    if (!isDetailOpen) {
                        androidx.compose.material3.Surface(
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 8.dp,
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                tonalElevation = 0.dp,
                                windowInsets = WindowInsets.navigationBars
                            ) {
                                mainDestinations.forEach { dest ->
                                    val selected = state.selectedTab == dest.tab
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { viewModel.selectTab(dest.tab) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                                contentDescription = dest.label
                                            )
                                        },
                                        label = { Text(dest.label, style = MaterialTheme.typography.labelSmall) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        ),
                                        modifier = Modifier.testTag(dest.testTag)
                                    )
                                }
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .then(
                            if (isDetailOpen) Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                            else Modifier
                        )
                ) {
                    PetCareContent(state = state, viewModel = viewModel)
                }
            }
        }
    }

    if (state.showThemePicker) {
        com.example.ui.components.ThemePickerDialog(
            selectedTheme = state.selectedTheme,
            selectedMode = state.selectedThemeMode,
            onSelectTheme = viewModel::selectTheme,
            onSelectMode = viewModel::selectThemeMode,
            onDismiss = viewModel::closeThemePicker
        )
    }
}

@Composable
private fun PetCareContent(
    state: PetCareUiState,
    viewModel: PetCareViewModel
) {
    val activeArticle = state.activeArticle
    val activeSymptom = state.activeSymptom

    Crossfade(
        targetState = Triple(activeArticle?.id ?: if (state.showUnifiedSearch) "__search__" else null, activeSymptom?.id, state.selectedTab),
        animationSpec = tween(durationMillis = 180),
        label = "screen_crossfade"
    ) { (articleId, symptomId, tab) ->
        when {
            articleId == "__search__" -> com.example.ui.screens.UnifiedSearchScreen(
                state = state,
                query = state.unifiedSearchQuery,
                onQueryChange = viewModel::updateUnifiedSearchQuery,
                onBack = viewModel::closeUnifiedSearch,
                onArticleClick = {
                    viewModel.closeUnifiedSearch()
                    viewModel.openArticle(it)
                },
                onSymptomClick = {
                    viewModel.closeUnifiedSearch()
                    viewModel.openSymptom(it)
                }
            )

            articleId != null && activeArticle != null -> ArticleDetailScreen(
                article = activeArticle,
                isBookmarked = activeArticle.id in state.bookmarkedIds,
                onBack = viewModel::closeDetail,
                onToggleBookmark = { viewModel.toggleBookmark(activeArticle.id, "article") }
            )

            symptomId != null && activeSymptom != null -> SymptomDetailScreen(
                symptom = activeSymptom,
                isBookmarked = activeSymptom.id in state.bookmarkedIds,
                onBack = viewModel::closeDetail,
                onToggleBookmark = { viewModel.toggleBookmark(activeSymptom.id, "symptom") }
            )

            tab == MainTab.HOME -> HomeScreen(
                state = state,
                onSpeciesSelected = viewModel::setSpecies,
                onOpenTab = viewModel::selectTab,
                onOpenTool = viewModel::openToolSubScreen,
                onArticleClick = viewModel::openArticle,
                onSymptomClick = viewModel::openSymptom,
                onNextTip = viewModel::nextDailyTip,
                onOpenThemePicker = viewModel::openThemePicker,
                onOpenSearch = viewModel::openUnifiedSearch
            )

            tab == MainTab.SYMPTOMS -> SymptomsScreen(
                state = state,
                onQueryChange = viewModel::updateSymptomQuery,
                onSpeciesSelected = viewModel::setSpecies,
                onSeveritySelected = viewModel::setSeverityFilter,
                onSymptomClick = viewModel::openSymptom,
                onToggleBookmark = { id -> viewModel.toggleBookmark(id, "symptom") },
                onOpenSymptomLog = { viewModel.openToolSubScreen(com.example.ui.viewmodel.ToolSubScreen.SYMPTOM_LOG) }
            )

            tab == MainTab.KNOWLEDGE -> KnowledgeScreen(
                state = state,
                onQueryChange = viewModel::updateKnowledgeQuery,
                onSpeciesSelected = viewModel::setSpecies,
                onCategorySelected = viewModel::setCategory,
                onArticleClick = viewModel::openArticle,
                onToggleBookmark = { id -> viewModel.toggleBookmark(id, "article") }
            )

            tab == MainTab.TOOLS -> ToolsScreen(
                state = state,
                onOpenSubScreen = viewModel::openToolSubScreen,
                onBackToHub = viewModel::backToToolsHub,
                onSpeciesSelected = viewModel::setSpecies,
                onFoodQueryChange = viewModel::updateFoodQuery,
                onFoodSafetySelected = viewModel::setFoodSafetyFilter,
                onVaccineSpeciesSelected = viewModel::setVaccineSpecies,
                onArticleClick = viewModel::openArticle,
                onSymptomClick = viewModel::openSymptom,
                onToggleBookmark = viewModel::toggleBookmark,
                onSavePetProfile = viewModel::savePetProfile,
                onDeletePetProfile = viewModel::deletePetProfile,
                onSaveSymptomLog = viewModel::saveSymptomLog,
                onDeleteSymptomLog = viewModel::deleteSymptomLog,
                onCalcSpeciesSelected = viewModel::setCalcSpecies,
                onCalcWeightChange = viewModel::setCalcWeight,
                onCalcLifeStageSelected = viewModel::setCalcLifeStage,
                onOpenThemePicker = viewModel::openThemePicker
            )
        }
    }
}
