package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.PetSpecies
import com.example.data.model.SeverityLevel
import com.example.data.model.SymptomGuide
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.CategoryImageBadge
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.PetSearchBar
import com.example.ui.components.SpeciesFilterRow
import com.example.ui.components.SpeciesPill
import com.example.ui.components.StatusPill
import com.example.ui.components.severityColors
import com.example.ui.components.symptomBodySystemIcon
import com.example.ui.components.symptomImageRes
import com.example.ui.viewmodel.PetCareUiState

@Composable
fun SymptomsScreen(
    state: PetCareUiState,
    onQueryChange: (String) -> Unit,
    onSpeciesSelected: (PetSpecies) -> Unit,
    onSeveritySelected: (SeverityLevel?) -> Unit,
    onSymptomClick: (SymptomGuide) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenSymptomLog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val results = state.filteredSymptoms

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "คู่มือสังเกตอาการ",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    FilledTonalButton(
                        onClick = onOpenSymptomLog,
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier.testTag("symptoms_open_log_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.HistoryEdu,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (state.symptomLogs.isNotEmpty()) "จดไว้ (${state.symptomLogs.size})" else "จดอาการ",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
                Text(
                    text = "ค้นหาอาการผิดปกติ พร้อมระดับความเร่งด่วนและวิธีดูแลเบื้องต้น",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                PetSearchBar(
                    query = state.symptomQuery,
                    onQueryChange = onQueryChange,
                    placeholder = "ค้นหา เช่น อาเจียน คัน ชัก เบ่งฉี่...",
                    testTag = "symptom_search_input"
                )
                SpeciesFilterRow(
                    selected = state.activeSpecies,
                    onSelected = onSpeciesSelected
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SeverityLevel.entries) { severity ->
                        val selected = state.selectedSeverity == severity
                        val (bg, fg) = severityColors(severity)
                        FilterChip(
                            selected = selected,
                            onClick = { onSeveritySelected(severity) },
                            label = { Text(severity.label, style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = bg,
                                selectedLabelColor = fg
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("severity_chip_${severity.name.lowercase()}")
                        )
                    }
                }
                // Compact guidance banner
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Warning,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "พบ ${results.size} อาการ • หากอาการรุนแรงไม่แน่ใจควรรีบปรึกษาสัตวแพทย์ทันที",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        if (results.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Rounded.SearchOff,
                    title = "ไม่พบอาการที่ตรงกับคำค้นหา",
                    subtitle = "ลองเปลี่ยนคำค้นหาหรือล้างตัวกรองความเร่งด่วน",
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            }
        } else {
            items(results, key = { it.id }) { symptom ->
                SymptomListCard(
                    symptom = symptom,
                    isBookmarked = symptom.id in state.bookmarkedIds,
                    onClick = { onSymptomClick(symptom) },
                    onToggleBookmark = { onToggleBookmark(symptom.id) },
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
fun SymptomListCard(
    symptom: SymptomGuide,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (bg, fg) = severityColors(symptom.severity)
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("symptom_card_${symptom.id}")
    ) {
        Column(
            modifier = Modifier.padding(start = 16.dp, top = 14.dp, bottom = 14.dp, end = 6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CategoryImageBadge(
                    resId = symptomImageRes(symptom.id, symptom.bodySystem),
                    contentDescription = symptom.name,
                    size = 58.dp,
                    shape = RoundedCornerShape(18.dp),
                    shadowElevation = 1.dp
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusPill(
                            text = symptom.severity.label,
                            backgroundColor = bg,
                            contentColor = fg
                        )
                        SpeciesPill(species = symptom.species)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = symptomBodySystemIcon(symptom.bodySystem),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = symptom.bodySystem,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                BookmarkIconButton(
                    isBookmarked = isBookmarked,
                    onToggle = onToggleBookmark,
                    testTag = "bookmark_${symptom.id}"
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = symptom.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = symptom.summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = "อ่านรายละเอียด",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
