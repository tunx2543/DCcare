package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.local.PetProfileEntity
import com.example.data.local.SymptomLogEntity
import com.example.data.model.SeverityLevel
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.StatusPill
import com.example.ui.components.cutePawBackground
import com.example.ui.components.severityColors
import com.example.util.PetIntents
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun SymptomLogSubScreen(
    logs: List<SymptomLogEntity>,
    petProfiles: List<PetProfileEntity>,
    onBack: () -> Unit,
    onSaveLog: (SymptomLogEntity) -> Unit,
    onDeleteLog: (SymptomLogEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showAddDialog by remember { mutableStateOf(false) }
    var confirmDelete by remember { mutableStateOf<SymptomLogEntity?>(null) }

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
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("symptom_log_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "ย้อนกลับ"
                            )
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "บันทึกอาการย้อนหลัง",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "จดอาการพร้อมรูปถ่ายไว้เปิดให้สัตวแพทย์ดู",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (logs.isNotEmpty()) {
                            IconButton(
                                onClick = {
                                    val report = buildString {
                                        logs.take(15).forEachIndexed { i, log ->
                                            val sev = runCatching { SeverityLevel.valueOf(log.severity).label }
                                                .getOrDefault(log.severity)
                                            append("${i + 1}. [${log.dateTimeText}] น้อง${log.petName}: ${log.symptomTitle} ($sev)")
                                            if (log.notes.isNotBlank()) append("\n   รายละเอียด: ${log.notes}")
                                            append("\n")
                                        }
                                    }
                                    PetIntents.shareText(context, "สรุปประวัติอาการสัตว์เลี้ยง", report.trim())
                                },
                                modifier = Modifier.testTag("share_symptom_report")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Share,
                                    contentDescription = "แชร์รายงานอาการให้สัตวแพทย์",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = "รูปถ่ายและบันทึกเก็บไว้ในเครื่องของคุณแบบส่วนตัว เหมาะสำหรับเก็บไว้เล่าอาการเรียงตามเวลาให้สัตวแพทย์ฟังได้แม่นยำขึ้น",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            if (logs.isEmpty()) {
                item {
                    EmptyStateCard(
                        icon = Icons.Rounded.HistoryEdu,
                        title = "ยังไม่มีบันทึกอาการ",
                        subtitle = "กดปุ่ม \"จดอาการ\" ด้านล่างเพื่อบันทึกอาการ เวลา และแนบรูปถ่ายไว้ให้หมอดูได้เลย",
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            } else {
                items(logs, key = { it.id }) { log ->
                    SymptomLogCard(
                        log = log,
                        onDelete = { confirmDelete = log },
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddDialog = true },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("add_symptom_log_fab")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(imageVector = Icons.Rounded.Add, contentDescription = "จดอาการ")
                Text("จดอาการ", style = MaterialTheme.typography.labelLarge)
            }
        }
    }

    if (showAddDialog) {
        AddSymptomLogDialog(
            petProfiles = petProfiles,
            onDismiss = { showAddDialog = false },
            onSave = {
                onSaveLog(it)
                showAddDialog = false
            }
        )
    }

    confirmDelete?.let { target ->
        AlertDialog(
            onDismissRequest = { confirmDelete = null },
            title = { Text("ลบบันทึกนี้?") },
            text = { Text("ต้องการลบบันทึก \"${target.symptomTitle}\" ของน้อง${target.petName} ออกจากเครื่องหรือไม่") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteLog(target)
                        confirmDelete = null
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("ลบ") }
            },
            dismissButton = {
                TextButton(onClick = { confirmDelete = null }) { Text("ยกเลิก") }
            }
        )
    }
}

@Composable
private fun SymptomLogCard(
    log: SymptomLogEntity,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val severity = runCatching { SeverityLevel.valueOf(log.severity) }
        .getOrDefault(SeverityLevel.MONITOR)
    val (bg, fg) = severityColors(severity)
    val photoFile = remember(log.photoPath) {
        log.photoPath.takeIf { it.isNotBlank() }?.let { File(it) }?.takeIf { it.exists() }
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .testTag("symptom_log_card_${log.id}")
    ) {
        Column(
            modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 14.dp, end = 6.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatusPill(text = severity.label, backgroundColor = bg, contentColor = fg)
                    StatusPill(
                        text = "น้อง${log.petName}",
                        backgroundColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_symptom_log_${log.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "ลบบันทึกอาการ",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Text(
                text = log.symptomTitle,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(end = 10.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Schedule,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = log.dateTimeText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (log.notes.isNotBlank()) {
                Text(
                    text = log.notes,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(end = 10.dp)
                )
            }
            if (photoFile != null) {
                AsyncImage(
                    model = photoFile,
                    contentDescription = "รูปอาการของน้อง${log.petName}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp)
                        .height(176.dp)
                        .clip(RoundedCornerShape(14.dp))
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
private fun AddSymptomLogDialog(
    petProfiles: List<PetProfileEntity>,
    onDismiss: () -> Unit,
    onSave: (SymptomLogEntity) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val defaultTime = remember {
        SimpleDateFormat("d MMM yy HH:mm", Locale.forLanguageTag("th-TH")).format(Date())
    }

    var petName by remember { mutableStateOf(petProfiles.firstOrNull()?.name ?: "") }
    var symptomTitle by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf(SeverityLevel.MONITOR) }
    var dateTimeText by remember { mutableStateOf(defaultTime) }
    var notes by remember { mutableStateOf("") }
    var photoPath by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    val quickSymptoms = listOf("อาเจียน", "ท้องเสีย", "ซึม/ไม่กินข้าว", "คัน/ผื่น", "ไอ/จาม", "เบ่งฉี่")

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val savedPath = withContext(Dispatchers.IO) {
                    PetIntents.copyPhotoToInternalStorage(context, uri)
                }
                if (savedPath != null) {
                    photoPath = savedPath
                }
            }
        }
    }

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
            Text("จดบันทึกอาการ", style = MaterialTheme.typography.headlineSmall)

            if (petProfiles.isNotEmpty()) {
                Text("เลือกน้องจากสมุดบันทึก", style = MaterialTheme.typography.labelMedium)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    petProfiles.forEach { profile ->
                        FilterChip(
                            selected = petName == profile.name,
                            onClick = { petName = profile.name },
                            label = { Text(profile.name, style = MaterialTheme.typography.labelSmall) },
                            shape = RoundedCornerShape(50)
                        )
                    }
                }
            }
            OutlinedTextField(
                value = petName,
                onValueChange = { petName = it },
                label = { Text("ชื่อน้อง *") },
                isError = showError && petName.isBlank(),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("log_pet_name_input")
            )

            Text("อาการที่พบ (แตะเลือกเร็วหรือพิมพ์เอง)", style = MaterialTheme.typography.labelMedium)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                quickSymptoms.forEach { preset ->
                    FilterChip(
                        selected = symptomTitle == preset,
                        onClick = {
                            symptomTitle = preset
                            showError = false
                        },
                        label = { Text(preset, style = MaterialTheme.typography.labelSmall) },
                        shape = RoundedCornerShape(50)
                    )
                }
            }
            OutlinedTextField(
                value = symptomTitle,
                onValueChange = {
                    symptomTitle = it
                    showError = false
                },
                label = { Text("อาการที่สังเกตได้ *") },
                isError = showError && symptomTitle.isBlank(),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("log_symptom_title_input")
            )

            Text("ระดับความรุนแรง", style = MaterialTheme.typography.labelMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                SeverityLevel.entries.forEach { level ->
                    val (bg, fg) = severityColors(level)
                    FilterChip(
                        selected = severity == level,
                        onClick = { severity = level },
                        label = { Text(level.label, style = MaterialTheme.typography.labelSmall) },
                        shape = RoundedCornerShape(50),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = bg,
                            selectedLabelColor = fg
                        )
                    )
                }
            }

            OutlinedTextField(
                value = dateTimeText,
                onValueChange = { dateTimeText = it },
                label = { Text("วันและเวลา") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("รายละเอียดเพิ่มเติม (สี ปริมาณ อาหารล่าสุด)") },
                minLines = 2,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )

            if (photoPath.isNotBlank()) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    AsyncImage(
                        model = File(photoPath),
                        contentDescription = "รูปอาการที่เลือก",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    IconButton(
                        onClick = { photoPath = "" },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "ลบรูป",
                                modifier = Modifier
                                    .padding(4.dp)
                                    .size(18.dp)
                            )
                        }
                    }
                }
            }

            OutlinedButton(
                onClick = {
                    photoPickerLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("pick_symptom_photo_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.AddPhotoAlternate,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (photoPath.isBlank()) "แนบรูปถ่ายอาการ (ไม่บังคับ)" else "เปลี่ยนรูปถ่าย")
            }

            Spacer(modifier = Modifier.height(4.dp))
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
                        val pName = petName.trim()
                        val sTitle = symptomTitle.trim()
                        if (pName.isEmpty() || sTitle.isEmpty()) {
                            showError = true
                            return@Button
                        }
                        onSave(
                            SymptomLogEntity(
                                petName = pName,
                                symptomTitle = sTitle,
                                severity = severity.name,
                                dateTimeText = dateTimeText.trim().ifBlank { defaultTime },
                                notes = notes.trim(),
                                photoPath = photoPath
                            )
                        )
                    },
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .weight(1.6f)
                        .height(48.dp)
                        .testTag("save_symptom_log_button")
                ) { Text("บันทึกอาการ") }
            }
        }
    }
}
