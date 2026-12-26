package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Dangerous
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.PetProfileEntity
import com.example.data.local.SymptomLogEntity
import com.example.data.model.FirstAidGuide
import com.example.data.model.FoodItem
import com.example.data.model.FoodSafetyLevel
import com.example.data.model.PetArticle
import com.example.data.model.PetLifeStage
import com.example.data.model.PetSpecies
import com.example.data.model.SymptomGuide
import com.example.data.model.VaccineScheduleItem
import com.example.ui.components.CategoryImageBadge
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.PetSearchBar
import com.example.ui.components.SpeciesFilterRow
import com.example.ui.components.SpeciesPill
import com.example.ui.components.StatusPill
import com.example.ui.components.cutePawBackground
import com.example.ui.components.firstAidTopicIcon
import com.example.ui.components.foodSafetyColors
import com.example.ui.components.foodTopicIcon
import com.example.ui.components.severityColors
import com.example.ui.viewmodel.PetCareUiState
import com.example.ui.viewmodel.ToolSubScreen
import com.example.util.PetIntents

@Composable
fun ToolsScreen(
    state: PetCareUiState,
    onOpenSubScreen: (ToolSubScreen) -> Unit,
    onBackToHub: () -> Unit,
    onSpeciesSelected: (PetSpecies) -> Unit,
    onFoodQueryChange: (String) -> Unit,
    onFoodSafetySelected: (FoodSafetyLevel?) -> Unit,
    onVaccineSpeciesSelected: (PetSpecies) -> Unit,
    onArticleClick: (PetArticle) -> Unit,
    onSymptomClick: (SymptomGuide) -> Unit,
    onToggleBookmark: (String, String) -> Unit,
    onSavePetProfile: (PetProfileEntity) -> Unit,
    onDeletePetProfile: (Long) -> Unit,
    onSaveSymptomLog: (SymptomLogEntity) -> Unit,
    onDeleteSymptomLog: (SymptomLogEntity) -> Unit,
    onCalcSpeciesSelected: (PetSpecies) -> Unit,
    onCalcWeightChange: (Float) -> Unit,
    onCalcLifeStageSelected: (PetLifeStage) -> Unit,
    onOpenThemePicker: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (state.selectedToolSubScreen) {
        ToolSubScreen.HUB -> ToolsHubView(
            petCount = state.petProfiles.size,
            logCount = state.symptomLogs.size,
            bookmarkCount = state.bookmarkedArticles.size + state.bookmarkedSymptoms.size,
            foodCount = state.allFoods.size,
            firstAidCount = state.allFirstAid.size,
            refCount = state.referenceSources.size,
            activeThemeName = state.selectedTheme.displayName,
            onOpenSubScreen = onOpenSubScreen,
            onOpenThemePicker = onOpenThemePicker,
            modifier = modifier
        )

        ToolSubScreen.PET_PROFILES -> {
            BackHandler(onBack = onBackToHub)
            PetProfilesSubScreen(
                profiles = state.petProfiles,
                onBack = onBackToHub,
                onSaveProfile = onSavePetProfile,
                onDeleteProfile = onDeletePetProfile,
                modifier = modifier
            )
        }

        ToolSubScreen.SYMPTOM_LOG -> {
            BackHandler(onBack = onBackToHub)
            SymptomLogSubScreen(
                logs = state.symptomLogs,
                petProfiles = state.petProfiles,
                onBack = onBackToHub,
                onSaveLog = onSaveSymptomLog,
                onDeleteLog = onDeleteSymptomLog,
                modifier = modifier
            )
        }

        ToolSubScreen.CALCULATOR -> {
            BackHandler(onBack = onBackToHub)
            CalculatorSubScreen(
                species = state.calcSpecies,
                weightKg = state.calcWeightKg,
                lifeStage = state.calcLifeStage,
                onBack = onBackToHub,
                onSpeciesSelected = onCalcSpeciesSelected,
                onWeightChange = onCalcWeightChange,
                onLifeStageSelected = onCalcLifeStageSelected,
                modifier = modifier
            )
        }

        ToolSubScreen.FOOD_SAFETY -> {
            BackHandler(onBack = onBackToHub)
            FoodSafetySubScreen(
                state = state,
                onBack = onBackToHub,
                onSpeciesSelected = onSpeciesSelected,
                onQueryChange = onFoodQueryChange,
                onSafetySelected = onFoodSafetySelected,
                modifier = modifier
            )
        }

        ToolSubScreen.VACCINES -> {
            BackHandler(onBack = onBackToHub)
            VaccinesSubScreen(
                species = state.vaccineSpecies,
                items = state.filteredVaccines,
                onBack = onBackToHub,
                onSpeciesSelected = onVaccineSpeciesSelected,
                modifier = modifier
            )
        }

        ToolSubScreen.FIRST_AID -> {
            BackHandler(onBack = onBackToHub)
            FirstAidSubScreen(
                guides = state.allFirstAid,
                onBack = onBackToHub,
                modifier = modifier
            )
        }

        ToolSubScreen.BOOKMARKS -> {
            BackHandler(onBack = onBackToHub)
            BookmarksSubScreen(
                articles = state.bookmarkedArticles,
                symptoms = state.bookmarkedSymptoms,
                onBack = onBackToHub,
                onArticleClick = onArticleClick,
                onSymptomClick = onSymptomClick,
                onToggleBookmark = onToggleBookmark,
                modifier = modifier
            )
        }

        ToolSubScreen.REFERENCES -> {
            BackHandler(onBack = onBackToHub)
            ReferencesSubScreen(
                sources = state.referenceSources,
                onBack = onBackToHub,
                modifier = modifier
            )
        }
    }
}

@Composable
private fun ToolsHubView(
    petCount: Int,
    logCount: Int,
    bookmarkCount: Int,
    foodCount: Int,
    firstAidCount: Int,
    refCount: Int,
    activeThemeName: String,
    onOpenSubScreen: (ToolSubScreen) -> Unit,
    onOpenThemePicker: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .cutePawBackground(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "เครื่องมือและข้อมูลอื่นๆ",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "เช็กอาหารต้องห้าม ตารางวัคซีน วิธีปฐมพยาบาล และรายการที่บันทึกไว้",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            GroupedToolsSection(
                title = "ดูแลน้องประจำวัน",
                rows = listOf(
                    ToolHubRowData(
                        title = "สมุดบันทึกน้องหมาแมว",
                        subtitle = if (petCount > 0) "บันทึกแล้ว $petCount ตัว" else "จดวัคซีน น้ำหนัก เบอร์คลินิก",
                        iconRes = R.drawable.img_icon_diary,
                        onClick = { onOpenSubScreen(ToolSubScreen.PET_PROFILES) },
                        testTag = "tool_pet_profiles"
                    ),
                    ToolHubRowData(
                        title = "บันทึกอาการย้อนหลัง",
                        subtitle = if (logCount > 0) "จดไว้แล้ว $logCount รายการ" else "จดอาการพร้อมรูปถ่ายไว้ให้หมอดู",
                        iconRes = R.drawable.img_icon_log,
                        onClick = { onOpenSubScreen(ToolSubScreen.SYMPTOM_LOG) },
                        testTag = "tool_symptom_log"
                    ),
                    ToolHubRowData(
                        title = "คำนวณน้ำ & พลังงานต่อวัน",
                        subtitle = "ประเมินจากน้ำหนักและช่วงวัย",
                        iconRes = R.drawable.img_icon_calc,
                        onClick = { onOpenSubScreen(ToolSubScreen.CALCULATOR) },
                        testTag = "tool_calculator"
                    )
                )
            )
        }

        item {
            GroupedToolsSection(
                title = "คู่มือความปลอดภัย",
                rows = listOf(
                    ToolHubRowData(
                        title = "ค้นหาโรงพยาบาลสัตว์ใกล้ฉัน",
                        subtitle = "เปิดแผนที่คลินิกและ รพ.สัตว์ 24 ชม.",
                        iconRes = R.drawable.img_icon_clinic,
                        onClick = { PetIntents.openNearbyVetMap(context) },
                        testTag = "tool_nearby_vet"
                    ),
                    ToolHubRowData(
                        title = "เช็กอาหารปลอดภัย / ต้องห้าม",
                        subtitle = "$foodCount รายการอาหารที่กินได้และเป็นพิษ",
                        iconRes = R.drawable.img_icon_food,
                        onClick = { onOpenSubScreen(ToolSubScreen.FOOD_SAFETY) },
                        testTag = "tool_food_safety"
                    ),
                    ToolHubRowData(
                        title = "ตารางวัคซีนและการถ่ายพยาธิ",
                        subtitle = "แนวทางสำหรับสุนัขและแมวทุกช่วงวัย",
                        iconRes = R.drawable.img_icon_vaccine,
                        onClick = { onOpenSubScreen(ToolSubScreen.VACCINES) },
                        testTag = "tool_vaccines"
                    ),
                    ToolHubRowData(
                        title = "คู่มือปฐมพยาบาลฉุกเฉิน",
                        subtitle = "$firstAidCount แนวทางรับมือเหตุฉุกเฉิน",
                        iconRes = R.drawable.img_icon_first_aid,
                        onClick = { onOpenSubScreen(ToolSubScreen.FIRST_AID) },
                        testTag = "tool_first_aid"
                    )
                )
            )
        }

        item {
            GroupedToolsSection(
                title = "ส่วนตัวและตั้งค่า",
                rows = listOf(
                    ToolHubRowData(
                        title = "รายการที่บันทึกไว้",
                        subtitle = if (bookmarkCount > 0) "บันทึกไว้ $bookmarkCount รายการ" else "เก็บไว้อ่านออฟไลน์ได้ทันที",
                        iconRes = R.drawable.img_icon_bookmarks,
                        onClick = { onOpenSubScreen(ToolSubScreen.BOOKMARKS) },
                        testTag = "tool_bookmarks"
                    ),
                    ToolHubRowData(
                        title = "ธีมสีสไตล์น้องหมาแมว",
                        subtitle = "กำลังใช้: $activeThemeName",
                        iconRes = R.drawable.img_icon_theme,
                        onClick = onOpenThemePicker,
                        testTag = "tool_theme_picker"
                    ),
                    ToolHubRowData(
                        title = "แหล่งอ้างอิงที่เชื่อถือได้",
                        subtitle = "$refCount องค์กรสัตวแพทย์ที่ใช้อ้างอิง",
                        iconRes = R.drawable.img_icon_sources,
                        onClick = { onOpenSubScreen(ToolSubScreen.REFERENCES) },
                        testTag = "tool_references"
                    )
                )
            )
        }

        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = stringResource(R.string.disclaimer_title),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = stringResource(R.string.disclaimer_body),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

private data class ToolHubRowData(
    val title: String,
    val subtitle: String,
    @DrawableRes val iconRes: Int,
    val onClick: () -> Unit,
    val testTag: String
)

@Composable
private fun GroupedToolsSection(
    title: String,
    rows: List<ToolHubRowData>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 720.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 6.dp)
        )
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 0.5.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                rows.forEachIndexed { index, row ->
                    Surface(
                        onClick = row.onClick,
                        color = Color.Transparent,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag(row.testTag)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryImageBadge(
                                resId = row.iconRes,
                                contentDescription = row.title,
                                size = 48.dp,
                                shape = RoundedCornerShape(16.dp),
                                shadowElevation = 1.dp
                            )
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = row.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = row.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    if (index < rows.lastIndex) {
                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
                            modifier = Modifier.padding(start = 76.dp, end = 14.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SubScreenTopHeader(
    title: String,
    subtitle: String,
    onBack: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("subscreen_back_button")
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "ย้อนกลับ",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(modifier = Modifier.width(4.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FoodSafetySubScreen(
    state: PetCareUiState,
    onBack: () -> Unit,
    onSpeciesSelected: (PetSpecies) -> Unit,
    onQueryChange: (String) -> Unit,
    onSafetySelected: (FoodSafetyLevel?) -> Unit,
    modifier: Modifier = Modifier
) {
    val foods = state.filteredFoods
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SubScreenTopHeader(
                    title = "อาหารปลอดภัย / ต้องห้าม",
                    subtitle = "เช็กก่อนแบ่งอาหารให้สุนัขหรือแมวกิน",
                    onBack = onBack
                )
                PetSearchBar(
                    query = state.foodQuery,
                    onQueryChange = onQueryChange,
                    placeholder = "ค้นหา เช่น ช็อกโกแลต องุ่น ฟักทอง...",
                    testTag = "food_search_input"
                )
                SpeciesFilterRow(
                    selected = state.activeSpecies,
                    onSelected = onSpeciesSelected
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(FoodSafetyLevel.entries) { safety ->
                        val selected = state.selectedFoodSafety == safety
                        val (bg, fg) = foodSafetyColors(safety)
                        FilterChip(
                            selected = selected,
                            onClick = { onSafetySelected(safety) },
                            label = { Text(safety.label, style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = bg,
                                selectedLabelColor = fg
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.testTag("food_chip_${safety.name.lowercase()}")
                        )
                    }
                }
            }
        }

        if (foods.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Rounded.SearchOff,
                    title = "ไม่พบรายการอาหาร",
                    subtitle = "ลองค้นหาด้วยคำอื่นหรือล้างตัวกรอง",
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            }
        } else {
            items(foods, key = { it.id }) { food ->
                FoodItemCard(
                    food = food,
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            }
        }
        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun FoodItemCard(
    food: FoodItem,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val (bg, fg) = foodSafetyColors(food.safety)
    val icon = when (food.safety) {
        FoodSafetyLevel.SAFE -> Icons.Rounded.CheckCircle
        FoodSafetyLevel.CAUTION -> Icons.Rounded.Warning
        FoodSafetyLevel.TOXIC -> Icons.Rounded.Dangerous
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(start = 14.dp, top = 12.dp, bottom = 14.dp, end = 6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(bg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = foodTopicIcon(food.id),
                        contentDescription = food.safety.label,
                        tint = fg,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = food.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        StatusPill(text = food.safety.label, backgroundColor = bg, contentColor = fg, icon = icon)
                        SpeciesPill(species = food.species)
                    }
                }
                IconButton(
                    onClick = {
                        PetIntents.shareText(
                            context,
                            "${food.name} (${food.safety.label})",
                            "${food.reason}\nคำแนะนำ: ${food.servingNote}"
                        )
                    },
                    modifier = Modifier.testTag("share_food_${food.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = "แชร์ข้อมูลอาหาร",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
            Text(
                text = food.reason,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(end = 8.dp)
            )
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Text(
                    text = "คำแนะนำ: ${food.servingNote}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun VaccinesSubScreen(
    species: PetSpecies,
    items: List<VaccineScheduleItem>,
    onBack: () -> Unit,
    onSpeciesSelected: (PetSpecies) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SubScreenTopHeader(
                    title = "ตารางวัคซีนและถ่ายพยาธิ",
                    subtitle = "ลำดับช่วงอายุแนะนำสำหรับสัตว์เลี้ยงในไทย",
                    onBack = onBack
                )
                SpeciesFilterRow(
                    selected = species,
                    onSelected = onSpeciesSelected,
                    includeAll = false
                )
            }
        }

        items(items, key = { it.id }) { item ->
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.width(84.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (item.isCore) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                text = item.ageLabel,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (item.isCore) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onTertiaryContainer,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        StatusPill(
                            text = item.typeLabel,
                            backgroundColor = if (item.isCore) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (item.isCore) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = item.vaccineName,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = item.notes,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                Text(
                    text = "หมายเหตุ: ตารางวัคซีนอาจปรับตามสุขภาพและความเสี่ยงของสัตว์แต่ละตัว ควรปรึกษาสัตวแพทย์เพื่อวางแผนที่เหมาะสม",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }
        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun FirstAidSubScreen(
    guides: List<FirstAidGuide>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SubScreenTopHeader(
                    title = "คู่มือปฐมพยาบาลฉุกเฉิน",
                    subtitle = "แตะแต่ละหัวข้อเพื่อดูขั้นตอนการช่วยเหลือเบื้องต้น",
                    onBack = onBack
                )
            }
        }

        items(guides, key = { it.id }) { guide ->
            var expanded by remember { mutableStateOf(guide.id == "fa_toxin") }
            val (bg, fg) = severityColors(guide.urgency)
            Card(
                onClick = { expanded = !expanded },
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .testTag("first_aid_${guide.id}")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(RoundedCornerShape(15.dp))
                                .background(bg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = firstAidTopicIcon(guide.id),
                                contentDescription = guide.title,
                                tint = fg,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            StatusPill(
                                text = guide.urgency.label,
                                backgroundColor = bg,
                                contentColor = fg
                            )
                            Text(
                                text = guide.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = guide.summary,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (expanded) "ย่อเนื้อหา" else "ขยายดูขั้นตอน",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    AnimatedVisibility(visible = expanded) {
                        Column(
                            modifier = Modifier.padding(top = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            guide.steps.forEachIndexed { index, step ->
                                Row(verticalAlignment = Alignment.Top) {
                                    Box(
                                        modifier = Modifier
                                            .size(22.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${index + 1}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = step,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.errorContainer
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Warning,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = guide.warningNote,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun BookmarksSubScreen(
    articles: List<PetArticle>,
    symptoms: List<SymptomGuide>,
    onBack: () -> Unit,
    onArticleClick: (PetArticle) -> Unit,
    onSymptomClick: (SymptomGuide) -> Unit,
    onToggleBookmark: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                SubScreenTopHeader(
                    title = "รายการที่บันทึกไว้",
                    subtitle = "บทความและอาการสำคัญที่คุณเก็บไว้อ่านภายหลัง",
                    onBack = onBack
                )
            }
        }

        if (articles.isEmpty() && symptoms.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Rounded.Bookmark,
                    title = "ยังไม่มีรายการที่บันทึก",
                    subtitle = "แตะไอคอนคั่นหน้าในหน้าบทความหรือคู่มืออาการ เพื่อเก็บข้อมูลสำคัญไว้อ่านได้ทันที",
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            }
        } else {
            if (articles.isNotEmpty()) {
                item {
                    Text(
                        text = "บทความ (${articles.size})",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    )
                }
                items(articles, key = { it.id }) { article ->
                    ArticleListCard(
                        article = article,
                        isBookmarked = true,
                        onClick = { onArticleClick(article) },
                        onToggleBookmark = { onToggleBookmark(article.id, "article") },
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }
            if (symptoms.isNotEmpty()) {
                item {
                    Text(
                        text = "อาการที่บันทึก (${symptoms.size})",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    )
                }
                items(symptoms, key = { it.id }) { symptom ->
                    SymptomListCard(
                        symptom = symptom,
                        isBookmarked = true,
                        onClick = { onSymptomClick(symptom) },
                        onToggleBookmark = { onToggleBookmark(symptom.id, "symptom") },
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}
