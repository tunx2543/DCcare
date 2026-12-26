package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Dangerous
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.FoodSafetyLevel
import com.example.data.model.PetArticle
import com.example.data.model.SymptomGuide
import com.example.ui.components.CategoryImageBadge
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.PetSearchBar
import com.example.ui.components.StatusPill
import com.example.ui.components.foodSafetyColors
import com.example.ui.components.knowledgeCategoryImageRes
import com.example.ui.components.severityColors
import com.example.ui.components.symptomImageRes
import com.example.ui.viewmodel.PetCareUiState
import com.example.util.PetIntents

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun UnifiedSearchScreen(
    state: PetCareUiState,
    query: String,
    onQueryChange: (String) -> Unit,
    onBack: () -> Unit,
    onArticleClick: (PetArticle) -> Unit,
    onSymptomClick: (SymptomGuide) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val q = query.trim().lowercase()

    val matchedSymptoms = remember(q, state.allSymptoms) {
        if (q.isEmpty()) emptyList() else state.allSymptoms.filter {
            it.name.lowercase().contains(q) ||
                it.summary.lowercase().contains(q) ||
                it.bodySystem.lowercase().contains(q)
        }
    }
    val matchedArticles = remember(q, state.allArticles) {
        if (q.isEmpty()) emptyList() else state.allArticles.filter {
            it.title.lowercase().contains(q) ||
                it.subtitle.lowercase().contains(q) ||
                it.category.label.lowercase().contains(q)
        }
    }
    val matchedFoods = remember(q, state.allFoods) {
        if (q.isEmpty()) emptyList() else state.allFoods.filter {
            it.name.lowercase().contains(q) ||
                it.reason.lowercase().contains(q)
        }
    }

    val hotKeywords = listOf("อาเจียน", "ช็อกโกแลต", "องุ่น", "คัน", "วัคซีน", "ฟักทอง", "ฮีทสโตรก", "ดื่มน้ำ")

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
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("unified_search_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "ย้อนกลับ"
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "ค้นหาด่วน",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                PetSearchBar(
                    query = query,
                    onQueryChange = onQueryChange,
                    placeholder = "ค้นหาอาการ บทความ หรืออาหาร...",
                    testTag = "unified_search_input"
                )
            }
        }

        if (q.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "คำค้นหายอดนิยม",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        hotKeywords.forEach { kw ->
                            SuggestionChip(
                                onClick = { onQueryChange(kw) },
                                label = { Text(kw, style = MaterialTheme.typography.labelMedium) },
                                icon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Search,
                                        contentDescription = null,
                                        modifier = Modifier.size(15.dp)
                                    )
                                },
                                shape = RoundedCornerShape(50),
                                border = null,
                                colors = SuggestionChipDefaults.suggestionChipColors(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    labelColor = MaterialTheme.colorScheme.onSurface,
                                    iconContentColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("search_kw_$kw")
                            )
                        }
                    }
                }
            }
        } else if (matchedSymptoms.isEmpty() && matchedArticles.isEmpty() && matchedFoods.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Rounded.SearchOff,
                    title = "ไม่พบข้อมูลสำหรับ \"$query\"",
                    subtitle = "ลองใช้คำสั้นลง เช่น อาเจียน องุ่น หรือ ดื่มน้ำ",
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            }
        } else {
            if (matchedSymptoms.isNotEmpty()) {
                item {
                    Text(
                        text = "อาการ (${matchedSymptoms.size})",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    )
                }
                items(matchedSymptoms, key = { "s_${it.id}" }) { symptom ->
                    val (bg, fg) = severityColors(symptom.severity)
                    Surface(
                        onClick = { onSymptomClick(symptom) },
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryImageBadge(
                                resId = symptomImageRes(symptom.id, symptom.bodySystem),
                                contentDescription = symptom.name,
                                size = 50.dp,
                                shape = RoundedCornerShape(16.dp),
                                shadowElevation = 1.dp
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = symptom.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                StatusPill(text = symptom.severity.label, backgroundColor = bg, contentColor = fg)
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            if (matchedFoods.isNotEmpty()) {
                item {
                    Text(
                        text = "อาหาร (${matchedFoods.size})",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    )
                }
                items(matchedFoods, key = { "f_${it.id}" }) { food ->
                    val (bg, fg) = foodSafetyColors(food.safety)
                    val icon = when (food.safety) {
                        FoodSafetyLevel.SAFE -> Icons.Rounded.CheckCircle
                        FoodSafetyLevel.CAUTION -> Icons.Rounded.Warning
                        FoodSafetyLevel.TOXIC -> Icons.Rounded.Dangerous
                    }
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryImageBadge(
                                resId = R.drawable.img_icon_food,
                                contentDescription = food.name,
                                size = 44.dp,
                                shape = RoundedCornerShape(14.dp),
                                shadowElevation = 1.dp
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(text = food.name, style = MaterialTheme.typography.titleSmall)
                                StatusPill(text = food.safety.label, backgroundColor = bg, contentColor = fg, icon = icon)
                            }
                            IconButton(
                                onClick = {
                                    PetIntents.shareText(
                                        context,
                                        "${food.name} (${food.safety.label})",
                                        "${food.reason}\nคำแนะนำ: ${food.servingNote}"
                                    )
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Share,
                                    contentDescription = "แชร์ข้อมูลอาหาร",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(19.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (matchedArticles.isNotEmpty()) {
                item {
                    Text(
                        text = "บทความ (${matchedArticles.size})",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    )
                }
                items(matchedArticles, key = { "a_${it.id}" }) { article ->
                    Surface(
                        onClick = { onArticleClick(article) },
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryImageBadge(
                                resId = knowledgeCategoryImageRes(article.category),
                                contentDescription = article.category.label,
                                size = 44.dp,
                                shape = RoundedCornerShape(14.dp),
                                shadowElevation = 1.dp
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = article.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${article.category.label} • ${article.readTimeMinutes} นาที",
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
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}
