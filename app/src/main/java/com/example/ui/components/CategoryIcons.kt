package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Coronavirus
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Healing
import androidx.compose.material.icons.rounded.LocalDining
import androidx.compose.material.icons.rounded.MedicalInformation
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Toys
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import com.example.R
import com.example.data.model.KnowledgeCategory

/**
 * Renders a rounded clay-style category illustration loaded asynchronously via Coil.
 */
@Composable
fun CategoryImageBadge(
    @DrawableRes resId: Int,
    contentDescription: String,
    size: Dp = 48.dp,
    shape: Shape = RoundedCornerShape(16.dp),
    shadowElevation: Dp = 1.dp,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = shape,
        shadowElevation = shadowElevation,
        color = MaterialTheme.colorScheme.surface,
        modifier = modifier.size(size)
    ) {
        LocalDrawableImage(
            resId = resId,
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(size)
                .clip(shape)
        )
    }
}

/**
 * Maps each knowledge article category to its matching 3D clay category illustration.
 */
@DrawableRes
fun knowledgeCategoryImageRes(category: KnowledgeCategory): Int = when (category) {
    KnowledgeCategory.ALL -> R.drawable.img_icon_bookmarks
    KnowledgeCategory.DAILY_CARE -> R.drawable.img_icon_diary
    KnowledgeCategory.NUTRITION -> R.drawable.img_icon_food
    KnowledgeCategory.HEALTH -> R.drawable.img_icon_symptoms
    KnowledgeCategory.BEHAVIOR -> R.drawable.img_icon_behavior
    KnowledgeCategory.FIRST_AID -> R.drawable.img_icon_first_aid
}

/**
 * Maps each knowledge category to a compact Material Symbol for filter chips.
 */
fun knowledgeCategoryVector(category: KnowledgeCategory): ImageVector = when (category) {
    KnowledgeCategory.ALL -> Icons.Rounded.MenuBook
    KnowledgeCategory.DAILY_CARE -> Icons.Rounded.Favorite
    KnowledgeCategory.NUTRITION -> Icons.Rounded.Restaurant
    KnowledgeCategory.HEALTH -> Icons.Rounded.MedicalServices
    KnowledgeCategory.BEHAVIOR -> Icons.Rounded.Toys
    KnowledgeCategory.FIRST_AID -> Icons.Rounded.HealthAndSafety
}

/**
 * Maps each symptom body system to a specific intuitive icon instead of repeating one generic badge.
 */
fun symptomBodySystemIcon(bodySystem: String): ImageVector = when {
    bodySystem.contains("ปัสสาวะ") -> Icons.Rounded.WaterDrop
    bodySystem.contains("หายใจ") -> Icons.Rounded.Air
    bodySystem.contains("ประสาท") -> Icons.Rounded.Psychology
    bodySystem.contains("อาหาร") -> Icons.Rounded.LocalDining
    bodySystem.contains("ผิวหนัง") -> Icons.Rounded.Spa
    bodySystem.contains("หูและตา") -> Icons.Rounded.Visibility
    bodySystem.contains("กระดูก") -> Icons.AutoMirrored.Rounded.DirectionsWalk
    bodySystem.contains("ทั่วไป") -> Icons.Rounded.Bedtime
    else -> Icons.Rounded.MedicalInformation
}

/**
 * Maps each specific symptom ID directly to its custom 100%-matched 3D clay illustration.
 */
@DrawableRes
fun symptomImageRes(symptomId: String, bodySystem: String = ""): Int = when (symptomId) {
    "sym_urinary_block" -> R.drawable.img_sym_urinary_block
    "sym_breathing" -> R.drawable.img_sym_breathing
    "sym_seizure" -> R.drawable.img_sym_seizure
    "sym_bloat" -> R.drawable.img_sym_bloat
    "sym_vomiting" -> R.drawable.img_sym_vomiting
    "sym_diarrhea" -> R.drawable.img_sym_diarrhea
    "sym_lethargy" -> R.drawable.img_sym_lethargy
    "sym_skin_itch" -> R.drawable.img_sym_skin_itch
    "sym_ear_scratch" -> R.drawable.img_sym_ear_scratch
    "sym_eye_discharge" -> R.drawable.img_sym_eye_discharge
    "sym_sneezing" -> R.drawable.img_sym_sneezing
    "sym_limping" -> R.drawable.img_sym_limping
    else -> symptomDrawableRes(bodySystem)
}

/**
 * Fallback mapper by body system if an unknown symptom ID is supplied.
 */
@DrawableRes
fun symptomDrawableRes(bodySystem: String): Int = when {
    bodySystem.contains("หายใจ") -> R.drawable.img_sym_breathing
    bodySystem.contains("ปัสสาวะ") -> R.drawable.img_sym_urinary_block
    bodySystem.contains("ประสาท") -> R.drawable.img_sym_seizure
    bodySystem.contains("อาหาร") -> R.drawable.img_sym_vomiting
    bodySystem.contains("ผิวหนัง") -> R.drawable.img_sym_skin_itch
    bodySystem.contains("หูและตา") -> R.drawable.img_sym_ear_scratch
    bodySystem.contains("กระดูก") -> R.drawable.img_sym_limping
    else -> R.drawable.img_icon_symptoms
}

/**
 * Maps each first-aid emergency topic to a clear, topic-matched icon.
 */
fun firstAidTopicIcon(guideId: String): ImageVector = when (guideId) {
    "fa_toxin" -> Icons.Rounded.Science
    "fa_bleeding" -> Icons.Rounded.Healing
    "fa_heatstroke" -> Icons.Rounded.WbSunny
    "fa_choking" -> Icons.Rounded.Air
    "fa_bug_bite" -> Icons.Rounded.BugReport
    "fa_vet_prep" -> Icons.Rounded.Checklist
    else -> Icons.Rounded.HealthAndSafety
}

/**
 * Maps food item IDs to topic-specific cute icons for fast visual scanning.
 */
fun foodTopicIcon(foodId: String): ImageVector = when (foodId) {
    "f_lily" -> Icons.Rounded.Spa
    "f_bones" -> Icons.Rounded.Pets
    "f_milk", "f_caffeine", "f_alcohol" -> Icons.Rounded.WaterDrop
    "f_choc", "f_xylitol" -> Icons.Rounded.Coronavirus
    else -> Icons.Rounded.Restaurant
}
