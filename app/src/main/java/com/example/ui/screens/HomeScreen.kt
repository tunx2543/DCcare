package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.NoFood
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Vaccines
import androidx.compose.material.icons.rounded.Warning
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.PetArticle
import com.example.data.model.PetSpecies
import com.example.data.model.SymptomGuide
import com.example.ui.components.LocalDrawableImage
import com.example.ui.components.SectionHeader
import com.example.ui.components.SpeciesFilterRow
import com.example.ui.components.SpeciesPill
import com.example.ui.components.StatusPill
import com.example.ui.components.cutePawBackground
import com.example.ui.components.severityColors
import com.example.ui.theme.LavenderPastelDark
import com.example.ui.theme.LavenderPastelLight
import com.example.ui.theme.OnLavenderPastelDark
import com.example.ui.theme.OnLavenderPastelLight
import com.example.ui.theme.OnSkyPastelDark
import com.example.ui.theme.OnSkyPastelLight
import com.example.ui.theme.SkyPastelDark
import com.example.ui.theme.SkyPastelLight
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
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val dark = isSystemInDarkTheme()
    val lavenderBg = if (dark) LavenderPastelDark else LavenderPastelLight
    val lavenderFg = if (dark) OnLavenderPastelDark else OnLavenderPastelLight
    val skyBg = if (dark) SkyPastelDark else SkyPastelLight
    val skyFg = if (dark) OnSkyPastelDark else OnSkyPastelLight
    val bookmarkCount = state.bookmarkedIds.size

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .cutePawBackground(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Cute brand header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                        ) {
                            Box(
                                modifier = Modifier.size(48.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Pets,
                                    contentDescription = "โลโก้เพื่อนสี่ขา",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }
                        Column {
                            Text(
                                text = "เพื่อนสี่ขา",
                                style = MaterialTheme.typography.displaySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "ดูแลน้องหมาน้องแมวด้วยรักทุกวัน",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            onClick = onOpenThemePicker,
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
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
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.testTag("home_bookmarks_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Bookmark,
                                    contentDescription = "บทความที่บันทึกไว้",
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

                // Dreamy pastel hero banner
                HeroBannerCard(
                    onExploreClick = { onOpenTab(MainTab.KNOWLEDGE) }
                )

                // Pill species selector
                SpeciesFilterRow(
                    selected = state.activeSpecies,
                    onSelected = onSpeciesSelected
                )
            }
        }

        // Adorable pastel quick-action grid
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SectionHeader(title = "เมนูลัดดูแลน้อง")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CuteQuickActionTile(
                        title = "เช็กอาการ",
                        subtitle = "แยกความเร่งด่วน",
                        icon = Icons.Rounded.MedicalServices,
                        tileBg = MaterialTheme.colorScheme.errorContainer,
                        accentColor = MaterialTheme.colorScheme.error,
                        onClick = { onOpenTab(MainTab.SYMPTOMS) },
                        testTag = "quick_symptoms",
                        modifier = Modifier.weight(1f)
                    )
                    CuteQuickActionTile(
                        title = "อาหารต้องห้าม",
                        subtitle = "กินได้ vs อันตราย",
                        icon = Icons.Rounded.NoFood,
                        tileBg = MaterialTheme.colorScheme.primaryContainer,
                        accentColor = MaterialTheme.colorScheme.primary,
                        onClick = { onOpenTool(ToolSubScreen.FOOD_SAFETY) },
                        testTag = "quick_foods",
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CuteQuickActionTile(
                        title = "ตารางวัคซีน",
                        subtitle = "วัยเด็กถึงประจำปี",
                        icon = Icons.Rounded.Vaccines,
                        tileBg = MaterialTheme.colorScheme.secondaryContainer,
                        accentColor = MaterialTheme.colorScheme.secondary,
                        onClick = { onOpenTool(ToolSubScreen.VACCINES) },
                        testTag = "quick_vaccines",
                        modifier = Modifier.weight(1f)
                    )
                    CuteQuickActionTile(
                        title = "ปฐมพยาบาล",
                        subtitle = "ช่วยเบื้องต้นฉุกเฉิน",
                        icon = Icons.Rounded.HealthAndSafety,
                        tileBg = MaterialTheme.colorScheme.tertiaryContainer,
                        accentColor = MaterialTheme.colorScheme.tertiary,
                        onClick = { onOpenTool(ToolSubScreen.FIRST_AID) },
                        testTag = "quick_first_aid",
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CuteQuickActionTile(
                        title = "สมุดบันทึกน้อง",
                        subtitle = if (state.petProfiles.isNotEmpty()) "${state.petProfiles.size} ตัวในเครื่อง" else "จดวัคซีน/น้ำหนัก",
                        icon = Icons.Rounded.Pets,
                        tileBg = lavenderBg,
                        accentColor = lavenderFg,
                        onClick = { onOpenTool(ToolSubScreen.PET_PROFILES) },
                        testTag = "quick_pet_profiles",
                        modifier = Modifier.weight(1f)
                    )
                    CuteQuickActionTile(
                        title = "คลินิกใกล้ฉัน",
                        subtitle = "รพ.สัตว์ 24 ชม.",
                        icon = Icons.Rounded.LocationOn,
                        tileBg = skyBg,
                        accentColor = skyFg,
                        onClick = { PetIntents.openNearbyVetMap(context) },
                        testTag = "quick_nearby_vet",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Cute buttercup daily tip card
        item {
            val tip = state.currentDailyTip
            Surface(
                shape = RoundedCornerShape(26.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.62f),
                border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.22f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                Row(
                    modifier = Modifier.padding(start = 16.dp, top = 14.dp, bottom = 14.dp, end = 6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surface),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "เกร็ดน่ารักดูแลสุขภาพวันนี้",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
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
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        // Featured knowledge carousel
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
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

        // Urgent symptoms preview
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
                state.urgentSymptomsPreview.forEach { symptom ->
                    val (bg, fg) = severityColors(symptom.severity)
                    Card(
                        onClick = { onSymptomClick(symptom) },
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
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
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(bg),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Warning,
                                    contentDescription = null,
                                    tint = fg,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    StatusPill(
                                        text = symptom.severity.label,
                                        backgroundColor = bg,
                                        contentColor = fg
                                    )
                                    SpeciesPill(species = symptom.species)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = symptom.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = symptom.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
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
private fun HeroBannerCard(
    onExploreClick: () -> Unit
) {
    Surface(
        onClick = onExploreClick,
        shape = RoundedCornerShape(30.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 3.dp,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant),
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
            // Theme-matched warm scrim for crisp Thai readability across all 4 dog/cat themes
            val heroBg = MaterialTheme.colorScheme.background
            val heroTint = MaterialTheme.colorScheme.primaryContainer
            val heroPrimary = MaterialTheme.colorScheme.primary
            val heroOnPrimary = MaterialTheme.colorScheme.onPrimary
            val heroOnContainer = MaterialTheme.colorScheme.onPrimaryContainer
            val heroOnBg = MaterialTheme.colorScheme.onBackground

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to heroBg.copy(alpha = 0.95f),
                            0.46f to heroBg.copy(alpha = 0.84f),
                            0.74f to Color.Transparent
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.60f)
                    .align(Alignment.CenterStart)
                    .padding(start = 18.dp, top = 16.dp, bottom = 16.dp, end = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = heroTint
                ) {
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
                Surface(
                    shape = RoundedCornerShape(50),
                    color = heroPrimary
                ) {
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
private fun CuteQuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tileBg: Color,
    accentColor: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = tileBg,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.16f)),
        modifier = modifier.testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.90f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accentColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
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
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .width(248.dp)
            .testTag("featured_${article.id}")
    ) {
        Column {
            LocalDrawableImage(
                resId = article.imageRes,
                contentDescription = article.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(138.dp)
                    .padding(6.dp)
                    .clip(RoundedCornerShape(20.dp))
            )
            Column(
                modifier = Modifier.padding(start = 14.dp, end = 14.dp, top = 6.dp, bottom = 14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    SpeciesPill(species = article.species)
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = "${article.readTimeMinutes} นาที",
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
