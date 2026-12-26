package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.PetArticle
import com.example.data.model.PetSpecies
import com.example.data.model.SymptomGuide
import com.example.ui.components.CategoryImageBadge
import com.example.ui.components.LocalDrawableImage
import com.example.ui.components.SectionHeader
import com.example.ui.components.SpeciesFilterRow
import com.example.ui.components.StatusPill
import com.example.ui.components.cutePawBackground
import com.example.ui.components.severityColors
import com.example.ui.components.symptomImageRes
import com.example.ui.viewmodel.MainTab
import com.example.ui.viewmodel.PetCareUiState
import com.example.ui.viewmodel.ToolSubScreen
import com.example.util.PetIntents

@Composable
fun HomeScreen(
    state: PetCareUiState,
    onSpeciesSelected: (PetSpecies) -> Unit,
    onOpenTab: (MainTab) -> Unit,
    onOpenTool: (ToolSubScreen) -> Unit,
    onArticleClick: (PetArticle) -> Unit,
    onSymptomClick: (SymptomGuide) -> Unit,
    onNextTip: () -> Unit,
    onOpenThemePicker: () -> Unit,
    onOpenSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val bookmarkCount = state.bookmarkedIds.size

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .cutePawBackground(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Airy modern header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Pets,
                                contentDescription = "โลโก้เพื่อนสี่ขา",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "เพื่อนสี่ขา",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "ดูแลน้องหมาน้องแมวอย่างเข้าใจ",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            onClick = onOpenThemePicker,
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 1.dp,
                            modifier = Modifier.testTag("home_theme_button")
                        ) {
                            Box(
                                modifier = Modifier.size(48.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Palette,
                                    contentDescription = "เปลี่ยนธีมหมาแมว",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(21.dp)
                                )
                            }
                        }

                        Surface(
                            onClick = { onOpenTool(ToolSubScreen.BOOKMARKS) },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 1.dp,
                            modifier = Modifier.testTag("home_bookmarks_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = if (bookmarkCount > 0) 12.dp else 14.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Bookmark,
                                    contentDescription = "ที่บันทึกไว้",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                if (bookmarkCount > 0) {
                                    Text(
                                        text = "$bookmarkCount",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // Sleek Unified Search Pill
                Surface(
                    onClick = onOpenSearch,
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_unified_search_pill")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "ค้นหาด่วน",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "ค้นหาอาการ บทความ หรืออาหาร...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Minimalist borderless Hero Card
                HeroBannerCard(onExploreClick = { onOpenTab(MainTab.KNOWLEDGE) })
            }
        }

        // Clean 4-icon horizontal shortcut bar (spacious & uncluttered!)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CircleShortcutButton(
                    label = "เช็กอาการ",
                    iconRes = R.drawable.img_icon_symptoms,
                    onClick = { onOpenTab(MainTab.SYMPTOMS) },
                    testTag = "quick_symptoms",
                    modifier = Modifier.weight(1f)
                )
                CircleShortcutButton(
                    label = "อาหาร",
                    iconRes = R.drawable.img_icon_food,
                    onClick = { onOpenTool(ToolSubScreen.FOOD_SAFETY) },
                    testTag = "quick_foods",
                    modifier = Modifier.weight(1f)
                )
                CircleShortcutButton(
                    label = "วัคซีน",
                    iconRes = R.drawable.img_icon_vaccine,
                    onClick = { onOpenTool(ToolSubScreen.VACCINES) },
                    testTag = "quick_vaccines",
                    modifier = Modifier.weight(1f)
                )
                CircleShortcutButton(
                    label = "คลินิกใกล้",
                    iconRes = R.drawable.img_icon_clinic,
                    onClick = { PetIntents.openNearbyVetMap(context) },
                    testTag = "quick_nearby_vet",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Species filter row + Featured knowledge carousel
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SpeciesFilterRow(
                    selected = state.activeSpecies,
                    onSelected = onSpeciesSelected
                )
                SectionHeader(
                    title = "บทความน่าอ่าน",
                    actionLabel = "ดูทั้งหมด",
                    onActionClick = { onOpenTab(MainTab.KNOWLEDGE) }
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(state.filteredFeaturedArticles, key = { it.id }) { article ->
                        FeaturedArticleCard(
                            article = article,
                            onClick = { onArticleClick(article) }
                        )
                    }
                }
            }
        }

        // Clean Daily Tip pill card (borderless!)
        item {
            val tip = state.currentDailyTip
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                Row(
                    modifier = Modifier.padding(start = 16.dp, top = 14.dp, bottom = 14.dp, end = 6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    CategoryImageBadge(
                        resId = R.drawable.img_icon_tip,
                        contentDescription = "เกร็ดสุขภาพวันนี้",
                        size = 48.dp,
                        shape = RoundedCornerShape(16.dp),
                        shadowElevation = 1.dp
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "เกร็ดสุขภาพวันนี้",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = tip.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = tip.body,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                        )
                    }
                    IconButton(
                        onClick = onNextTip,
                        modifier = Modifier.testTag("next_tip_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "เปลี่ยนเกร็ดความรู้",
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
            }
        }

        // Top 2 urgent signs (clean, calm, borderless, max 1 pill!)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SectionHeader(
                    title = "สัญญาณอันตรายที่ควรรู้",
                    actionLabel = "เช็กทั้งหมด",
                    onActionClick = { onOpenTab(MainTab.SYMPTOMS) }
                )
                state.urgentSymptomsPreview.take(2).forEach { symptom ->
                    val (bg, fg) = severityColors(symptom.severity)
                    Card(
                        onClick = { onSymptomClick(symptom) },
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_urgent_${symptom.id}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryImageBadge(
                                resId = symptomImageRes(symptom.id, symptom.bodySystem),
                                contentDescription = symptom.name,
                                size = 56.dp,
                                shape = RoundedCornerShape(18.dp),
                                shadowElevation = 1.dp
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                StatusPill(text = symptom.severity.label, backgroundColor = bg, contentColor = fg)
                                Text(
                                    text = symptom.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = symptom.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }
    }
}

@Composable
private fun CircleShortcutButton(
    label: String,
    @DrawableRes iconRes: Int,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            onClick = onClick,
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 2.dp,
            modifier = Modifier
                .size(64.dp)
                .testTag(testTag)
        ) {
            LocalDrawableImage(
                resId = iconRes,
                contentDescription = label,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(22.dp))
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun HeroBannerCard(
    onExploreClick: () -> Unit
) {
    val heroBg = MaterialTheme.colorScheme.background
    val heroTint = MaterialTheme.colorScheme.primaryContainer
    val heroPrimary = MaterialTheme.colorScheme.primary
    val heroOnPrimary = MaterialTheme.colorScheme.onPrimary
    val heroOnContainer = MaterialTheme.colorScheme.onPrimaryContainer
    val heroOnBg = MaterialTheme.colorScheme.onBackground

    Surface(
        onClick = onExploreClick,
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_hero_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
        ) {
            LocalDrawableImage(
                resId = R.drawable.img_hero_pets,
                contentDescription = "ภาพสุนัขและแมวน่ารัก",
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to heroBg.copy(alpha = 0.94f),
                            0.46f to heroBg.copy(alpha = 0.80f),
                            0.74f to Color.Transparent
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.58f)
                    .align(Alignment.CenterStart)
                    .padding(start = 18.dp, top = 16.dp, bottom = 16.dp, end = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(shape = RoundedCornerShape(50), color = heroTint) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = heroPrimary,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = "คู่มือคู่ใจคนรักสัตว์",
                            style = MaterialTheme.typography.labelSmall,
                            color = heroOnContainer,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Text(
                    text = "สุขภาพดีเริ่มที่\nความใส่ใจทุกวัน",
                    style = MaterialTheme.typography.headlineSmall,
                    color = heroOnBg,
                    maxLines = 2
                )
                Surface(shape = RoundedCornerShape(50), color = heroPrimary) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "เริ่มอ่านเลย",
                            style = MaterialTheme.typography.labelMedium,
                            color = heroOnPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = heroOnPrimary,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FeaturedArticleCard(
    article: PetArticle,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
        modifier = Modifier
            .width(240.dp)
            .testTag("featured_${article.id}")
    ) {
        Column {
            LocalDrawableImage(
                resId = article.imageRes,
                contentDescription = article.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
                    .padding(6.dp)
                    .clip(RoundedCornerShape(18.dp))
            )
            Column(
                modifier = Modifier.padding(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 14.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = "${article.category.label} • ${article.readTimeMinutes} นาที",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
