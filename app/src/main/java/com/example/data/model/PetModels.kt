package com.example.data.model

import androidx.annotation.DrawableRes

enum class PetSpecies(val label: String) {
    ALL("ทั้งหมด"),
    DOG("สุนัข"),
    CAT("แมว");

    fun matches(target: PetSpecies): Boolean =
        this == ALL || target == ALL || this == target
}

enum class SeverityLevel(val label: String, val hint: String) {
    EMERGENCY("ฉุกเฉินมาก", "ควรรีบพาพบสัตวแพทย์ทันที"),
    SOON("ควรพบแพทย์", "ควรนัดตรวจภายใน 24–48 ชม."),
    MONITOR("เฝ้าดูอาการ", "ดูแลเบื้องต้นและสังเกตอาการใกล้ชิด")
}

enum class KnowledgeCategory(val label: String) {
    ALL("ทั้งหมด"),
    DAILY_CARE("การดูแล"),
    NUTRITION("โภชนาการ"),
    HEALTH("สุขภาพ"),
    BEHAVIOR("พฤติกรรม"),
    FIRST_AID("ปฐมพยาบาล")
}

enum class FoodSafetyLevel(val label: String) {
    SAFE("ปลอดภัย"),
    CAUTION("ระวัง/ให้แต่น้อย"),
    TOXIC("อันตรายห้ามกิน")
}

data class ArticleSection(
    val heading: String,
    val body: String,
    val bullets: List<String> = emptyList()
)

data class PetArticle(
    val id: String,
    val title: String,
    val subtitle: String,
    val species: PetSpecies,
    val category: KnowledgeCategory,
    val readTimeMinutes: Int,
    @param:DrawableRes val imageRes: Int,
    val isFeatured: Boolean = false,
    val sections: List<ArticleSection>,
    val keyTip: String
)

data class SymptomGuide(
    val id: String,
    val name: String,
    val summary: String,
    val bodySystem: String,
    val species: PetSpecies,
    val severity: SeverityLevel,
    val commonCauses: List<String>,
    val homeCareSteps: List<String>,
    val redFlags: List<String>,
    val avoidActions: List<String>
)

data class FoodItem(
    val id: String,
    val name: String,
    val species: PetSpecies,
    val safety: FoodSafetyLevel,
    val reason: String,
    val servingNote: String
)

data class VaccineScheduleItem(
    val id: String,
    val species: PetSpecies,
    val ageLabel: String,
    val vaccineName: String,
    val typeLabel: String,
    val isCore: Boolean,
    val notes: String
)

data class FirstAidGuide(
    val id: String,
    val title: String,
    val summary: String,
    val urgency: SeverityLevel,
    val steps: List<String>,
    val warningNote: String
)

data class DailyTip(
    val id: String,
    val title: String,
    val body: String,
    val species: PetSpecies
)

data class ReferenceSource(
    val id: String,
    val name: String,
    val organization: String,
    val description: String,
    val url: String
)

enum class PetLifeStage(val label: String, val dogFactor: Double, val catFactor: Double) {
    YOUNG("ลูกสัตว์ (< 1 ปี)", 2.0, 2.5),
    ADULT_INDOOR("โตเต็มวัย (เลี้ยงในบ้าน/ทำหมัน)", 1.3, 1.2),
    ADULT_ACTIVE("โตเต็มวัย (พลังงานสูง/ออกกำลัง)", 1.6, 1.4),
    SENIOR("สูงวัย (7 ปีขึ้นไป)", 1.1, 1.1),
    WEIGHT_LOSS("ควบคุมน้ำหนัก", 1.0, 0.9)
}

data class DailyCareEstimate(
    val rerCalories: Int,
    val dailyCaloriesMin: Int,
    val dailyCaloriesMax: Int,
    val waterMlMin: Int,
    val waterMlMax: Int
)
