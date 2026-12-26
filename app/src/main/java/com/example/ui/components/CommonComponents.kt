package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.model.FoodSafetyLevel
import com.example.data.model.PetSpecies
import com.example.data.model.SeverityLevel
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusCautionBg
import com.example.ui.theme.StatusCautionBgDark
import com.example.ui.theme.StatusCautionDark
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusDangerBg
import com.example.ui.theme.StatusDangerBgDark
import com.example.ui.theme.StatusDangerDark
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.StatusSafeBg
import com.example.ui.theme.StatusSafeBgDark
import com.example.ui.theme.StatusSafeDark
import kotlin.math.cos
import kotlin.math.sin

/**
 * Adds a delicate, playful repeating pastel paw-print & polka-dot wallpaper
 * behind any screen without overpowering readable foreground content.
 */
fun Modifier.cutePawBackground(): Modifier = composed {
    val bgColor = MaterialTheme.colorScheme.background
    val pawColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.038f)
    val dotColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.052f)
    val warmDotColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.048f)

    this
        .background(bgColor)
        .drawBehind {
            val stepX = 128.dp.toPx()
            val stepY = 148.dp.toPx()
            val pawSize = 11.dp.toPx()
            val rows = (size.height / stepY).toInt() + 2
            val cols = (size.width / stepX).toInt() + 2

            for (r in 0..rows) {
                for (c in 0..cols) {
                    val offsetX = if (r % 2 == 1) stepX * 0.5f else 0f
                    val cx = c * stepX + offsetX
                    val cy = r * stepY + 26.dp.toPx()
                    val tilt = if ((r + c) % 2 == 0) -0.26f else 0.26f
                    drawMiniPaw(center = Offset(cx, cy), scale = pawSize, angleRad = tilt, color = pawColor)

                    // Tiny pastel confetti dots between paws
                    drawCircle(
                        color = if ((r + c) % 2 == 0) dotColor else warmDotColor,
                        radius = 3.2.dp.toPx(),
                        center = Offset(cx + stepX * 0.48f, cy + stepY * 0.34f)
                    )
                    drawCircle(
                        color = pawColor,
                        radius = 2.dp.toPx(),
                        center = Offset(cx - stepX * 0.28f, cy + stepY * 0.45f)
                    )
                }
            }
        }
}

private fun DrawScope.drawMiniPaw(
    center: Offset,
    scale: Float,
    angleRad: Float,
    color: Color
) {
    val cosA = cos(angleRad)
    val sinA = sin(angleRad)
    fun rot(dx: Float, dy: Float): Offset = Offset(
        x = center.x + (dx * cosA - dy * sinA),
        y = center.y + (dx * sinA + dy * cosA)
    )

    // Main pad
    drawCircle(color = color, radius = scale * 0.62f, center = rot(0f, scale * 0.32f))
    // Four cute toe beans
    val toes = listOf(
        Offset(-scale * 0.72f, -scale * 0.20f),
        Offset(-scale * 0.28f, -scale * 0.68f),
        Offset(scale * 0.28f, -scale * 0.68f),
        Offset(scale * 0.72f, -scale * 0.20f)
    )
    toes.forEach { t ->
        drawCircle(color = color, radius = scale * 0.30f, center = rot(t.x, t.y))
    }
}

@Composable
fun LocalDrawableImage(
    @DrawableRes resId: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(resId)
    } else {
        null
    }

    AsyncImage(
        model = resId,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier
    )
}

@Composable
fun SpeciesFilterRow(
    selected: PetSpecies,
    onSelected: (PetSpecies) -> Unit,
    modifier: Modifier = Modifier,
    includeAll: Boolean = true
) {
    val options = if (includeAll) {
        listOf(PetSpecies.ALL, PetSpecies.DOG, PetSpecies.CAT)
    } else {
        listOf(PetSpecies.DOG, PetSpecies.CAT)
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        options.forEach { species ->
            val isSelected = selected == species
            val chipBg = when (species) {
                PetSpecies.DOG -> MaterialTheme.colorScheme.secondaryContainer
                PetSpecies.CAT -> MaterialTheme.colorScheme.tertiaryContainer
                PetSpecies.ALL -> MaterialTheme.colorScheme.primaryContainer
            }
            val chipFg = when (species) {
                PetSpecies.DOG -> MaterialTheme.colorScheme.onSecondaryContainer
                PetSpecies.CAT -> MaterialTheme.colorScheme.onTertiaryContainer
                PetSpecies.ALL -> MaterialTheme.colorScheme.onPrimaryContainer
            }
            FilterChip(
                selected = isSelected,
                onClick = { onSelected(species) },
                label = {
                    Text(
                        text = species.label,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        maxLines = 1
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Pets,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    iconColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                    selectedContainerColor = chipBg,
                    selectedLabelColor = chipFg,
                    selectedLeadingIconColor = chipFg
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = isSelected,
                    borderColor = MaterialTheme.colorScheme.outlineVariant,
                    selectedBorderColor = chipFg.copy(alpha = 0.28f),
                    selectedBorderWidth = 1.2.dp
                ),
                shape = RoundedCornerShape(50),
                modifier = Modifier.testTag("species_chip_${species.name.lowercase()}")
            )
        }
    }
}

@Composable
fun PetSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    placeholder: String,
    testTag: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = {
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        leadingIcon = {
            Box(
                modifier = Modifier
                    .padding(start = 6.dp)
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = "ค้นหา",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
            }
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(
                    onClick = { onQueryChange("") },
                    modifier = Modifier.testTag("${testTag}_clear")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "ล้างคำค้นหา",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(28.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag(testTag)
    )
}

@Composable
fun severityColors(severity: SeverityLevel): Pair<Color, Color> {
    val dark = isSystemInDarkTheme()
    return when (severity) {
        SeverityLevel.EMERGENCY -> if (dark) StatusDangerBgDark to StatusDangerDark else StatusDangerBg to StatusDanger
        SeverityLevel.SOON -> if (dark) StatusCautionBgDark to StatusCautionDark else StatusCautionBg to StatusCaution
        SeverityLevel.MONITOR -> if (dark) StatusSafeBgDark to StatusSafeDark else StatusSafeBg to StatusSafe
    }
}

@Composable
fun foodSafetyColors(safety: FoodSafetyLevel): Pair<Color, Color> {
    val dark = isSystemInDarkTheme()
    return when (safety) {
        FoodSafetyLevel.SAFE -> if (dark) StatusSafeBgDark to StatusSafeDark else StatusSafeBg to StatusSafe
        FoodSafetyLevel.CAUTION -> if (dark) StatusCautionBgDark to StatusCautionDark else StatusCautionBg to StatusCaution
        FoodSafetyLevel.TOXIC -> if (dark) StatusDangerBgDark to StatusDangerDark else StatusDangerBg to StatusDanger
    }
}

@Composable
fun StatusPill(
    text: String,
    backgroundColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null
) {
    Surface(
        color = backgroundColor,
        contentColor = contentColor,
        shape = RoundedCornerShape(50),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp)
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
    }
}

@Composable
fun SpeciesPill(species: PetSpecies, modifier: Modifier = Modifier) {
    val bg = when (species) {
        PetSpecies.DOG -> MaterialTheme.colorScheme.secondaryContainer
        PetSpecies.CAT -> MaterialTheme.colorScheme.tertiaryContainer
        PetSpecies.ALL -> MaterialTheme.colorScheme.primaryContainer
    }
    val fg = when (species) {
        PetSpecies.DOG -> MaterialTheme.colorScheme.onSecondaryContainer
        PetSpecies.CAT -> MaterialTheme.colorScheme.onTertiaryContainer
        PetSpecies.ALL -> MaterialTheme.colorScheme.onPrimaryContainer
    }
    StatusPill(
        text = if (species == PetSpecies.ALL) "สุนัข & แมว" else species.label,
        backgroundColor = bg,
        contentColor = fg,
        modifier = modifier
    )
}

@Composable
fun BookmarkIconButton(
    isBookmarked: Boolean,
    onToggle: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onToggle,
        modifier = modifier.testTag(testTag)
    ) {
        Icon(
            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
            contentDescription = if (isBookmarked) "ยกเลิกการบันทึก" else "บันทึกไว้อ่าน",
            tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
fun EmptyStateCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(30.dp)
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(width = 6.dp, height = 20.dp)
                    .clip(RoundedCornerShape(50))
                    .background(MaterialTheme.colorScheme.primary)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        if (actionLabel != null && onActionClick != null) {
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
                onClick = onActionClick,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                )
            }
        }
    }
}
