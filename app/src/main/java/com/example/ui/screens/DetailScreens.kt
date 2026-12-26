package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.PetArticle
import com.example.data.model.SeverityLevel
import com.example.data.model.SymptomGuide
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.CategoryImageBadge
import com.example.ui.components.LocalDrawableImage
import com.example.ui.components.SpeciesPill
import com.example.ui.components.StatusPill
import com.example.ui.components.severityColors
import com.example.ui.components.symptomBodySystemIcon
import com.example.ui.components.symptomImageRes
import com.example.util.PetIntents

@Composable
fun ArticleDetailScreen(
    article: PetArticle,
    isBookmarked: Boolean,
    onBack: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                // Top action bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("article_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "ย้อนกลับ"
                        )
                    }
                    Text(
                        text = article.category.label,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = {
                            val summary = buildString {
                                append(article.subtitle)
                                append("\n\nเคล็ดลับสำคัญ: ${article.keyTip}")
                            }
                            PetIntents.shareText(context, article.title, summary)
                        },
                        modifier = Modifier.testTag("article_share_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = "แชร์บทความ",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    BookmarkIconButton(
                        isBookmarked = isBookmarked,
                        onToggle = onToggleBookmark,
                        testTag = "article_detail_bookmark"
                    )
                }

                // Cover image
                LocalDrawableImage(
                    resId = article.imageRes,
                    contentDescription = article.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .aspectRatio(16f / 10f)
                        .clip(RoundedCornerShape(22.dp))
                )

                Spacer(modifier = Modifier.height(16.dp))

                Column(
                    modifier = Modifier.padding(horizontal = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SpeciesPill(species = article.species)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "เวลาอ่านประมาณ ${article.readTimeMinutes} นาที",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Text(
                        text = article.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = article.subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    // Key Tip highlight
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "เคล็ดลับสำคัญ",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = article.keyTip,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }

                    // Sections
                    article.sections.forEach { section ->
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 0.5.dp
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = section.heading,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = section.body,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                section.bullets.forEach { bullet ->
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .padding(top = 9.dp)
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(MaterialTheme.colorScheme.secondary)
                                        )
                                        Text(
                                            text = bullet,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Text(
                        text = "อ้างอิงแนวทางทั่วไปจากเอกสารสาธารณะของ WSAVA / AAHA / ASPCA / กรมปศุสัตว์\n${stringResource(R.string.disclaimer_body)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SymptomDetailScreen(
    symptom: SymptomGuide,
    isBookmarked: Boolean,
    onBack: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val (sevBg, sevFg) = severityColors(symptom.severity)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("symptom_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "ย้อนกลับ"
                        )
                    }
                    Text(
                        text = symptom.bodySystem,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = {
                            val summary = buildString {
                                append("ระดับความเร่งด่วน: ${symptom.severity.label} (${symptom.severity.hint})\n")
                                append("${symptom.summary}\n\n")
                                append("สิ่งที่ควรทำเบื้องต้น:\n")
                                symptom.homeCareSteps.forEach { append("• $it\n") }
                                append("\nสิ่งที่ห้ามทำ:\n")
                                symptom.avoidActions.forEach { append("• $it\n") }
                            }
                            PetIntents.shareText(context, "อาการ: ${symptom.name}", summary)
                        },
                        modifier = Modifier.testTag("symptom_share_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = "แชร์ข้อมูลอาการ",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    BookmarkIconButton(
                        isBookmarked = isBookmarked,
                        onToggle = onToggleBookmark,
                        testTag = "symptom_detail_bookmark"
                    )
                }

                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Severity banner
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = sevBg
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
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
                                Text(
                                    text = "ระดับความเร่งด่วน: ${symptom.severity.label}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = sevFg,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = symptom.severity.hint,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = sevFg
                                )
                            }
                        }
                    }

                    if (symptom.severity != SeverityLevel.MONITOR) {
                        Button(
                            onClick = { PetIntents.openNearbyVetMap(context) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (symptom.severity == SeverityLevel.EMERGENCY) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("symptom_find_vet_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "ค้นหาโรงพยาบาลสัตว์ใกล้ฉัน (24 ชม.)",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SpeciesPill(species = symptom.species)
                        StatusPill(
                            text = symptom.bodySystem,
                            backgroundColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            icon = symptomBodySystemIcon(symptom.bodySystem)
                        )
                    }

                    Text(
                        text = symptom.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = symptom.summary,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    SymptomSectionCard(
                        title = "สาเหตุที่พบบ่อย",
                        items = symptom.commonCauses,
                        icon = Icons.Rounded.HelpOutline,
                        accentColor = MaterialTheme.colorScheme.primary
                    )
                    SymptomSectionCard(
                        title = "สิ่งที่ควรทำเบื้องต้น",
                        items = symptom.homeCareSteps,
                        icon = Icons.Rounded.CheckCircle,
                        accentColor = MaterialTheme.colorScheme.primary
                    )
                    SymptomSectionCard(
                        title = "สัญญาณอันตราย (รีบพบสัตวแพทย์ทันที)",
                        items = symptom.redFlags,
                        icon = Icons.Rounded.Warning,
                        accentColor = MaterialTheme.colorScheme.error,
                        surfaceTint = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
                    )
                    SymptomSectionCard(
                        title = "สิ่งที่ห้ามทำ",
                        items = symptom.avoidActions,
                        icon = Icons.Rounded.Block,
                        accentColor = MaterialTheme.colorScheme.secondary
                    )

                    Text(
                        text = stringResource(R.string.disclaimer_body),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SymptomSectionCard(
    title: String,
    items: List<String>,
    icon: ImageVector,
    accentColor: Color,
    surfaceTint: Color = MaterialTheme.colorScheme.surface
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = surfaceTint,
        shadowElevation = 0.5.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = accentColor
                )
            }
            items.forEach { line ->
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 9.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(accentColor)
                    )
                    Text(
                        text = line,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
