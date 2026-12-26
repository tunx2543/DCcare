package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.model.DailyCareEstimate
import com.example.data.model.PetLifeStage
import com.example.data.model.PetSpecies
import kotlin.math.pow
import kotlin.math.roundToInt

object PetIntents {
    fun shareText(context: Context, title: String, content: String) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(
                Intent.EXTRA_TEXT,
                "$title\n\n$content\n\n— แชร์จากแอป เพื่อนสี่ขา (ข้อมูลเพื่อการศึกษาเบื้องต้น)"
            )
        }
        val chooser = Intent.createChooser(shareIntent, "แชร์ข้อมูลผ่าน...")
        try {
            context.startActivity(chooser)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "ไม่พบแอปสำหรับแชร์ข้อมูล", Toast.LENGTH_SHORT).show()
        }
    }

    fun openNearbyVetMap(context: Context) {
        val query = Uri.encode("โรงพยาบาลสัตว์ 24 ชั่วโมง")
        val geoIntent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$query"))
        try {
            context.startActivity(geoIntent)
        } catch (_: ActivityNotFoundException) {
            openUrl(context, "https://www.google.com/maps/search/?api=1&query=$query")
        }
    }

    fun dialPhoneNumber(context: Context, rawPhone: String) {
        val sanitized = rawPhone.filter { it.isDigit() || it == '+' }
        if (sanitized.isBlank()) {
            Toast.makeText(context, "ยังไม่ได้บันทึกเบอร์โทรศัพท์", Toast.LENGTH_SHORT).show()
            return
        }
        val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$sanitized"))
        try {
            context.startActivity(dialIntent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "ไม่สามารถเปิดแอปโทรศัพท์ได้", Toast.LENGTH_SHORT).show()
        }
    }

    fun openUrl(context: Context, url: String) {
        val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        try {
            context.startActivity(webIntent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "ไม่พบเบราว์เซอร์สำหรับเปิดลิงก์", Toast.LENGTH_SHORT).show()
        }
    }

    fun copyPhotoToInternalStorage(context: Context, sourceUri: Uri): String? {
        return try {
            val dir = java.io.File(context.filesDir, "symptom_photos").apply {
                if (!exists()) mkdirs()
            }
            val destFile = java.io.File(dir, "log_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(sourceUri)?.use { input ->
                destFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            } ?: return null
            destFile.absolutePath
        } catch (_: Exception) {
            null
        }
    }
}

object PetCareCalculator {
    /**
     * Standard veterinary guideline:
     * RER (Resting Energy Requirement) = 70 * (weightKg ^ 0.75)
     * MER = RER * lifeStage factor (±10% range for practical daily feeding)
     * Water: ~45–60 ml/kg/day (cats) and ~50–65 ml/kg/day (dogs)
     */
    fun estimate(
        species: PetSpecies,
        weightKg: Double,
        lifeStage: PetLifeStage
    ): DailyCareEstimate {
        val safeWeight = weightKg.coerceIn(0.5, 80.0)
        val rer = 70.0 * safeWeight.pow(0.75)
        val factor = if (species == PetSpecies.CAT) lifeStage.catFactor else lifeStage.dogFactor
        val targetKcal = rer * factor
        val minKcal = (targetKcal * 0.90).roundToInt()
        val maxKcal = (targetKcal * 1.10).roundToInt()

        val waterMin = (safeWeight * if (species == PetSpecies.CAT) 45.0 else 50.0).roundToInt()
        val waterMax = (safeWeight * if (species == PetSpecies.CAT) 60.0 else 65.0).roundToInt()

        return DailyCareEstimate(
            rerCalories = rer.roundToInt(),
            dailyCaloriesMin = minKcal,
            dailyCaloriesMax = maxKcal,
            waterMlMin = waterMin,
            waterMlMax = waterMax
        )
    }
}
