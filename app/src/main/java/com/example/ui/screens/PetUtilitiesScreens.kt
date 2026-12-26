package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.LocalDrink
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Vaccines
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.PetProfileEntity
import com.example.data.model.PetLifeStage
import com.example.data.model.PetSpecies
import com.example.data.model.ReferenceSource
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.SpeciesFilterRow
import com.example.ui.components.SpeciesPill
import com.example.ui.components.StatusPill
import com.example.ui.components.cutePawBackground
import com.example.util.PetCareCalculator
import com.example.util.PetIntents
import kotlin.math.roundToInt

@Composable
private fun UtilityTopBar(
    title: String,
    subtitle: String,
    onBack: () -> Unit,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("utility_back_button")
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
        if (trailing != null) {
            trailing()
        }
    }
}

@Composable
fun PetProfilesSubScreen(
    profiles: List<PetProfileEntity>,
    onBack: () -> Unit,
    onSaveProfile: (PetProfileEntity) -> Unit,
    onDeleteProfile: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showEditor by remember { mutableStateOf(false) }
    var editingProfile by remember { mutableStateOf<PetProfileEntity?>(null) }
    var confirmDelete by remember { mutableStateOf<PetProfileEntity?>(null) }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 92.dp),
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
                    UtilityTopBar(
                        title = "สมุดบันทึกน้องหมาแมว",
                        subtitle = "เก็บข้อมูลส่วนตัวและรอบสุขภาพไว้ในเครื่องแบบออฟไลน์",
                        onBack = onBack
                    )
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = "ข้อมูลทั้งหมดบันทึกไว้ในเครื่องของคุณเท่านั้น ไม่ต้องสมัครสมาชิก ปลอดภัยและเปิดดูได้แม้ไม่มีอินเทอร์เน็ต",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            if (profiles.isEmpty()) {
                item {
                    EmptyStateCard(
                        icon = Icons.Rounded.Pets,
                        title = "ยังไม่มีโปรไฟล์สัตว์เลี้ยง",
                        subtitle = "กดปุ่ม \"เพิ่มสัตว์เลี้ยง\" ด้านล่างเพื่อจดวันฉีดวัคซีน น้ำหนัก และเบอร์คลินิกประจำ",
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            } else {
                items(profiles, key = { it.id }) { profile ->
                    PetProfileCard(
                        profile = profile,
                        onEdit = {
                            editingProfile = profile
                            showEditor = true
                        },
                        onDelete = { confirmDelete = profile },
                        onCallClinic = { PetIntents.dialPhoneNumber(context, profile.clinicPhone) },
                        onShareSummary = {
                            val speciesLabel = if (profile.species == "CAT") "แมว" else "สุนัข"
                            val text = buildString {
                                append("ชนิด: $speciesLabel")
                                if (profile.breed.isNotBlank()) append(" (${profile.breed})")
                                if (profile.ageText.isNotBlank()) append("\nอายุ: ${profile.ageText}")
                                if (profile.weightKg > 0) append("\nน้ำหนัก: ${profile.weightKg} กก.")
                                if (profile.lastVaccineDate.isNotBlank()) append("\nวัคซีนล่าสุด: ${profile.lastVaccineDate}")
                                if (profile.lastFleaDate.isNotBlank()) append("\nหยดเห็บหมัดล่าสุด: ${profile.lastFleaDate}")
                                if (profile.lastDewormDate.isNotBlank()) append("\nถ่ายพยาธิล่าสุด: ${profile.lastDewormDate}")
                                if (profile.clinicName.isNotBlank()) append("\nคลินิกประจำ: ${profile.clinicName}")
                                if (profile.clinicPhone.isNotBlank()) append(" (${profile.clinicPhone})")
                                if (profile.notes.isNotBlank()) append("\nหมายเหตุ: ${profile.notes}")
                            }
                            PetIntents.shareText(context, "ข้อมูลสุขภาพของน้อง${profile.name}", text)
                        },
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }
        }

        FloatingActionButton(
            onClick = {
                editingProfile = null
                showEditor = true
            },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("add_pet_profile_fab")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(imageVector = Icons.Rounded.Add, contentDescription = "เพิ่มสัตว์เลี้ยง")
                Text("เพิ่มสัตว์เลี้ยง", style = MaterialTheme.typography.labelLarge)
            }
        }
    }

    if (showEditor) {
        PetProfileEditorDialog(
            initial = editingProfile,
            onDismiss = { showEditor = false },
            onSave = {
                onSaveProfile(it)
                showEditor = false
            }
        )
    }

    confirmDelete?.let { target ->
        AlertDialog(
            onDismissRequest = { confirmDelete = null },
            title = { Text("ลบข้อมูลน้อง${target.name}?") },
            text = { Text("ข้อมูลที่บันทึกไว้ในสมุดของน้องตัวนี้จะถูกลบออกจากเครื่อง") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteProfile(target.id)
                        confirmDelete = null
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("ลบข้อมูล") }
            },
            dismissButton = {
                TextButton(onClick = { confirmDelete = null }) { Text("ยกเลิก") }
            }
        )
    }
}

@Composable
private fun PetProfileCard(
    profile: PetProfileEntity,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onCallClinic: () -> Unit,
    onShareSummary: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isCat = profile.species == "CAT"
    val species = if (isCat) PetSpecies.CAT else PetSpecies.DOG
    val avatarBg = if (isCat) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.secondaryContainer
    val avatarFg = if (isCat) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.secondary

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .testTag("pet_profile_card_${profile.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(avatarBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Pets,
                        contentDescription = null,
                        tint = avatarFg,
                        modifier = Modifier.size(26.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = profile.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        SpeciesPill(species = species)
                    }
                    val detailParts = buildList {
                        if (profile.breed.isNotBlank()) add(profile.breed)
                        if (profile.ageText.isNotBlank()) add(profile.ageText)
                        if (profile.weightKg > 0) add("${profile.weightKg} กก.")
                    }
                    if (detailParts.isNotEmpty()) {
                        Text(
                            text = detailParts.joinToString(" • "),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = onShareSummary, modifier = Modifier.testTag("share_pet_${profile.id}")) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = "แชร์ข้อมูลน้อง",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(onClick = onEdit, modifier = Modifier.testTag("edit_pet_${profile.id}")) {
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = "แก้ไขข้อมูล",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(onClick = onDelete, modifier = Modifier.testTag("delete_pet_${profile.id}")) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "ลบข้อมูล",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            if (profile.lastVaccineDate.isNotBlank() || profile.lastFleaDate.isNotBlank() || profile.lastDewormDate.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Vaccines,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "บันทึกการดูแลล่าสุด",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (profile.lastVaccineDate.isNotBlank()) {
                            Text("• วัคซีน: ${profile.lastVaccineDate}", style = MaterialTheme.typography.bodySmall)
                        }
                        if (profile.lastFleaDate.isNotBlank()) {
                            Text("• เห็บหมัด/หนอนหัวใจ: ${profile.lastFleaDate}", style = MaterialTheme.typography.bodySmall)
                        }
                        if (profile.lastDewormDate.isNotBlank()) {
                            Text("• ถ่ายพยาธิ: ${profile.lastDewormDate}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            if (profile.notes.isNotBlank()) {
                Text(
                    text = "หมายเหตุ: ${profile.notes}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (profile.clinicName.isNotBlank() || profile.clinicPhone.isNotBlank()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = profile.clinicName.ifBlank { "คลินิกประจำ" },
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (profile.clinicPhone.isNotBlank()) {
                            Text(
                                text = profile.clinicPhone,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    if (profile.clinicPhone.isNotBlank()) {
                        FilledTonalButton(
                            onClick = onCallClinic,
                            modifier = Modifier.testTag("call_clinic_${profile.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Call,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("โทรด่วน")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PetProfileEditorDialog(
    initial: PetProfileEntity?,
    onDismiss: () -> Unit,
    onSave: (PetProfileEntity) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var species by remember {
        mutableStateOf(if (initial?.species == "CAT") PetSpecies.CAT else PetSpecies.DOG)
    }
    var breed by remember { mutableStateOf(initial?.breed ?: "") }
    var ageText by remember { mutableStateOf(initial?.ageText ?: "") }
    var weightText by remember {
        mutableStateOf(initial?.weightKg?.takeIf { it > 0 }?.toString() ?: "")
    }
    var vaccineDate by remember { mutableStateOf(initial?.lastVaccineDate ?: "") }
    var fleaDate by remember { mutableStateOf(initial?.lastFleaDate ?: "") }
    var dewormDate by remember { mutableStateOf(initial?.lastDewormDate ?: "") }
    var clinicName by remember { mutableStateOf(initial?.clinicName ?: "") }
    var clinicPhone by remember { mutableStateOf(initial?.clinicPhone ?: "") }
    var notes by remember { mutableStateOf(initial?.notes ?: "") }
    var nameError by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.background,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = if (initial == null) "เพิ่มโปรไฟล์สัตว์เลี้ยง" else "แก้ไขข้อมูลน้อง${initial.name}",
                style = MaterialTheme.typography.headlineSmall
            )
            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    nameError = false
                },
                label = { Text("ชื่อสัตว์เลี้ยง *") },
                isError = nameError,
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("pet_name_input")
            )
            SpeciesFilterRow(
                selected = species,
                onSelected = { species = it },
                includeAll = false
            )
            OutlinedTextField(
                value = breed,
                onValueChange = { breed = it },
                label = { Text("สายพันธุ์ (ไม่บังคับ)") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = ageText,
                    onValueChange = { ageText = it },
                    label = { Text("อายุ") },
                    placeholder = { Text("เช่น 2 ปี") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = weightText,
                    onValueChange = { weightText = it },
                    label = { Text("น้ำหนัก (กก.)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f)
                )
            }
            OutlinedTextField(
                value = vaccineDate,
                onValueChange = { vaccineDate = it },
                label = { Text("วัคซีนล่าสุด") },
                placeholder = { Text("เช่น 12 ต.ค. 69") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = fleaDate,
                onValueChange = { fleaDate = it },
                label = { Text("หยดเห็บหมัด/หนอนหัวใจล่าสุด") },
                placeholder = { Text("เช่น 1 ธ.ค. 69") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = dewormDate,
                onValueChange = { dewormDate = it },
                label = { Text("ถ่ายพยาธิล่าสุด") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = clinicName,
                onValueChange = { clinicName = it },
                label = { Text("ชื่อคลินิก/รพ.สัตว์ประจำ") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = clinicPhone,
                onValueChange = { clinicPhone = it },
                label = { Text("เบอร์โทรฉุกเฉินคลินิก") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("แพ้ยา / โรคประจำตัว / หมายเหตุ") },
                minLines = 2,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) { Text("ยกเลิก") }
                Button(
                    onClick = {
                        val trimmed = name.trim()
                        if (trimmed.isEmpty()) {
                            nameError = true
                            return@Button
                        }
                        onSave(
                            PetProfileEntity(
                                id = initial?.id ?: 0,
                                name = trimmed,
                                species = species.name,
                                breed = breed.trim(),
                                ageText = ageText.trim(),
                                weightKg = weightText.trim().toDoubleOrNull() ?: 0.0,
                                lastVaccineDate = vaccineDate.trim(),
                                lastFleaDate = fleaDate.trim(),
                                lastDewormDate = dewormDate.trim(),
                                clinicName = clinicName.trim(),
                                clinicPhone = clinicPhone.trim(),
                                notes = notes.trim()
                            )
                        )
                    },
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .weight(1.6f)
                        .height(48.dp)
                        .testTag("save_pet_profile_button")
                ) {
                    Text("บันทึกข้อมูล")
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CalculatorSubScreen(
    species: PetSpecies,
    weightKg: Float,
    lifeStage: PetLifeStage,
    onBack: () -> Unit,
    onSpeciesSelected: (PetSpecies) -> Unit,
    onWeightChange: (Float) -> Unit,
    onLifeStageSelected: (PetLifeStage) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val safeSpecies = if (species == PetSpecies.CAT) PetSpecies.CAT else PetSpecies.DOG
    val roundedWeight = (weightKg * 2).roundToInt() / 2.0
    val estimate = remember(safeSpecies, roundedWeight, lifeStage) {
        PetCareCalculator.estimate(safeSpecies, roundedWeight, lifeStage)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                UtilityTopBar(
                    title = "คำนวณน้ำ & พลังงานต่อวัน",
                    subtitle = "ประเมินเบื้องต้นตามสูตร RER มาตรฐานสากล",
                    onBack = onBack,
                    trailing = {
                        IconButton(
                            onClick = {
                                val text = """
                                    ชนิด: ${safeSpecies.label}
                                    น้ำหนัก: $roundedWeight กก.
                                    ช่วงวัย: ${lifeStage.label}
                                    น้ำดื่มที่แนะนำ: ${estimate.waterMlMin}–${estimate.waterMlMax} มล./วัน
                                    พลังงานที่แนะนำ: ${estimate.dailyCaloriesMin}–${estimate.dailyCaloriesMax} kcal/วัน
                                """.trimIndent()
                                PetIntents.shareText(context, "ผลคำนวณการดูแลประจำวัน", text)
                            },
                            modifier = Modifier.testTag("share_calc_result")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Share,
                                contentDescription = "แชร์ผลคำนวณ",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                )

                // Input Card
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text("1. เลือกชนิดสัตว์เลี้ยง", style = MaterialTheme.typography.titleSmall)
                        SpeciesFilterRow(
                            selected = safeSpecies,
                            onSelected = onSpeciesSelected,
                            includeAll = false
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("2. น้ำหนักตัว", style = MaterialTheme.typography.titleSmall)
                            StatusPill(
                                text = "$roundedWeight กก.",
                                backgroundColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Slider(
                            value = weightKg,
                            onValueChange = onWeightChange,
                            valueRange = if (safeSpecies == PetSpecies.CAT) 0.5f..15f else 1f..50f,
                            colors = SliderDefaults.colors(
                                thumbColor = MaterialTheme.colorScheme.primary,
                                activeTrackColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag("calc_weight_slider")
                        )

                        Text("3. ช่วงวัย / กิจกรรม", style = MaterialTheme.typography.titleSmall)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            PetLifeStage.entries.forEach { stage ->
                                val selected = lifeStage == stage
                                FilterChip(
                                    selected = selected,
                                    onClick = { onLifeStageSelected(stage) },
                                    label = { Text(stage.label, style = MaterialTheme.typography.labelMedium) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.testTag("calc_stage_${stage.name.lowercase()}")
                                )
                            }
                        }
                    }
                }

                // Result cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    EstimateMetricCard(
                        title = "น้ำดื่มแนะนำ/วัน",
                        value = "${estimate.waterMlMin}–${estimate.waterMlMax}",
                        unit = "มล.",
                        icon = Icons.Rounded.LocalDrink,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                    EstimateMetricCard(
                        title = "พลังงานแนะนำ/วัน",
                        value = "${estimate.dailyCaloriesMin}–${estimate.dailyCaloriesMax}",
                        unit = "kcal",
                        icon = Icons.Rounded.Restaurant,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "RER พื้นฐาน: ${estimate.rerCalories} kcal/วัน",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "หมายเหตุ: ค่าที่ได้เป็นค่าประมาณเบื้องต้นสำหรับสัตว์เลี้ยงสุขภาพปกติ ปริมาณจริงขึ้นอยู่กับอาหารเปียก/เม็ด โรคประจำตัว และคำแนะนำของสัตวแพทย์ (ดูค่า kcal ได้จากฉลากถุงอาหาร)",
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

@Composable
private fun EstimateMetricCard(
    title: String,
    value: String,
    unit: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    containerColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = containerColor,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(26.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = contentColor,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "$unit ต่อวัน",
                style = MaterialTheme.typography.bodySmall,
                color = contentColor
            )
        }
    }
}

@Composable
fun ReferencesSubScreen(
    sources: List<ReferenceSource>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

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
                UtilityTopBar(
                    title = "แหล่งอ้างอิงที่เชื่อถือได้",
                    subtitle = "ข้อมูลสรุปจากเอกสารสาธารณะขององค์กรสัตวแพทย์ชั้นนำ",
                    onBack = onBack
                )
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
                            imageVector = Icons.Rounded.VerifiedUser,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "แอปนี้จัดทำโดยคนรักสัตว์เพื่อรวบรวมความรู้พื้นฐานจากแหล่งสาธารณะที่เชื่อถือได้ ไม่มีคำแนะนำการจ่ายยาหรือขนาดยา หากสัตว์เลี้ยงป่วยควรปรึกษาสัตวแพทย์โดยตรงเสมอ",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }

        items(sources, key = { it.id }) { source ->
            Card(
                onClick = { PetIntents.openUrl(context, source.url) },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .testTag("ref_source_${source.id}")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = source.name,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = source.organization,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = source.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = "เปิดเว็บไซต์อ้างอิง",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}
