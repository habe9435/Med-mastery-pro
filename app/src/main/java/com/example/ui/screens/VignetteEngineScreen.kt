package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.VignetteAttemptEntity
import com.example.data.local.VignetteEntity
import com.example.data.model.ExamTrack
import com.example.data.model.SubjectTrack
import com.example.ui.AiTaskState

@Composable
fun VignetteEngineScreen(
    vignettes: List<VignetteEntity>,
    attempts: List<VignetteAttemptEntity>,
    selectedSubject: SubjectTrack?,
    selectedExamTrack: ExamTrack,
    generatorState: AiTaskState,
    onSelectSubject: (SubjectTrack?) -> Unit,
    onSelectOption: (VignetteEntity, String) -> Unit,
    onGenerateVignette: (topic: String, subject: SubjectTrack, useHighThinking: Boolean) -> Unit,
    onClearGeneratorBanner: () -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredVignettes = remember(vignettes, selectedSubject) {
        if (selectedSubject == null) vignettes
        else vignettes.filter { it.subjectTrackId == selectedSubject.id }
    }
    val attemptsMap = remember(attempts) { attempts.associateBy { it.vignetteId } }

    var showGenerator by remember { mutableStateOf(false) }
    var topicInput by remember { mutableStateOf("") }
    var useHighThinking by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "OnCourse 5-Phase QBank",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "Calibrated for ${selectedExamTrack.label} · 3rd-Order Clinical Reasoning",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OutlinedButton(
                        onClick = {
                            onClearGeneratorBanner()
                            showGenerator = !showGenerator
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("toggle_vignette_generator")
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("AI Case")
                    }
                }
            }

            // AI 3rd-Order Vignette Generator Drawer
            item {
                AnimatedVisibility(visible = showGenerator) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Synthesize 5-Phase OnCourse Vignette",
                                style = MaterialTheme.typography.titleMedium
                            )
                            OutlinedTextField(
                                value = topicInput,
                                onValueChange = { topicInput = it },
                                label = { Text("Clinical topic or drug/guideline focus") },
                                placeholder = { Text("e.g., Post-ROSC normothermia, Neonatal PGE1, Severe Malaria STG 2021") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("ai_vignette_topic_input")
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Default.Psychology, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Column {
                                        Text("High Thinking Mode", style = MaterialTheme.typography.titleSmall)
                                        Text(
                                            "Gemini 4 Carbon · ThinkingLevel.HIGH",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Switch(
                                    checked = useHighThinking,
                                    onCheckedChange = { useHighThinking = it },
                                    modifier = Modifier.testTag("vignette_high_thinking_switch")
                                )
                            }
                            val targetSubject = selectedSubject ?: SubjectTrack.INTERNAL_MEDICINE
                            Button(
                                onClick = {
                                    onGenerateVignette(topicInput, targetSubject, useHighThinking)
                                },
                                enabled = generatorState !is AiTaskState.Loading,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("generate_vignette_submit")
                            ) {
                                if (generatorState is AiTaskState.Loading) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(generatorState.label)
                                } else {
                                    Text("Generate ${targetSubject.shortName} Vignette (${selectedExamTrack.badge})")
                                }
                            }
                            when (generatorState) {
                                is AiTaskState.Success -> Text(
                                    text = generatorState.message,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    style = MaterialTheme.typography.bodySmall
                                )
                                is AiTaskState.Error -> Text(
                                    text = generatorState.message,
                                    color = MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.bodySmall
                                )
                                else -> Unit
                            }
                        }
                    }
                }
            }

            // 10 Subject Track Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedSubject == null,
                        onClick = { onSelectSubject(null) },
                        label = { Text("All 10 Tracks (${vignettes.size})") },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("qbank_filter_all")
                    )
                    SubjectTrack.entries.forEach { subject ->
                        FilterChip(
                            selected = selectedSubject == subject,
                            onClick = { onSelectSubject(subject) },
                            label = { Text(subject.shortName) },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("qbank_filter_${subject.id}")
                        )
                    }
                }
            }

            items(filteredVignettes, key = { it.id }) { vignette ->
                OnCourseVignetteCard(
                    vignette = vignette,
                    attempt = attemptsMap[vignette.id],
                    onSelectOption = { opt -> onSelectOption(vignette, opt) }
                )
            }
        }
    }
}

@Composable
private fun OnCourseVignetteCard(
    vignette: VignetteEntity,
    attempt: VignetteAttemptEntity?,
    onSelectOption: (String) -> Unit
) {
    var showProbeHint by remember(vignette.id) { mutableStateOf(false) }
    var showSimilarFollowup by remember(vignette.id) { mutableStateOf(false) }
    val subjectName = SubjectTrack.entries.find { it.id == vignette.subjectTrackId }?.displayName ?: vignette.subjectTrackId

    val options = remember(vignette) {
        listOf(
            "A" to vignette.optionA,
            "B" to vignette.optionB,
            "C" to vignette.optionC,
            "D" to vignette.optionD,
            "E" to vignette.optionE
        )
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = MaterialTheme.shapes.extraSmall
                    ) {
                        Text(
                            text = subjectName.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    ConfidenceBadge(tag = vignette.confidenceTag)
                }
                Text(
                    text = vignette.examTracksCsv,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(text = vignette.title, style = MaterialTheme.typography.titleMedium)
            Text(text = vignette.clinicalVignette, style = MaterialTheme.typography.bodyLarge)

            // PHASE 1: PROBE (Socratic Hint before options)
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lightbulb,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Phase 1 · Probe (Socratic Cue)",
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                        TextButton(
                            onClick = { showProbeHint = !showProbeHint },
                            modifier = Modifier.testTag("probe_toggle_${vignette.id}")
                        ) {
                            Text(if (showProbeHint) "Hide Hint" else "Show Hint")
                        }
                    }
                    AnimatedVisibility(visible = showProbeHint) {
                        Text(
                            text = vignette.phase1ProbeHint,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }

            // OPTIONS A-E
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                options.forEach { (letter, text) ->
                    val isSelected = attempt?.selectedOption == letter
                    val isCorrect = vignette.correctOption == letter
                    val answered = attempt != null

                    val borderColor = when {
                        answered && isCorrect -> MaterialTheme.colorScheme.tertiary
                        answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                    }
                    val containerColor = when {
                        answered && isCorrect -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                        answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
                        else -> MaterialTheme.colorScheme.surface
                    }

                    Surface(
                        onClick = { onSelectOption(letter) },
                        shape = MaterialTheme.shapes.small,
                        color = containerColor,
                        border = BorderStroke(if (answered && (isCorrect || isSelected)) 1.5.dp else 1.dp, borderColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("vignette_${vignette.id}_opt_$letter")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "$letter.",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = text,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.weight(1f)
                            )
                            if (answered && isCorrect) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Correct option",
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(18.dp)
                                )
                            } else if (answered && isSelected && !isCorrect) {
                                Icon(
                                    imageVector = Icons.Default.ErrorOutline,
                                    contentDescription = "Incorrect selection",
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // PHASES 2-5 (Revealed after attempting an option)
            AnimatedVisibility(visible = attempt != null) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    HorizontalDivider()

                    // PHASE 2: SOLVE (Deductive Reasoning Chain)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Phase 2 · Solve (Deductive Reasoning Chain — Correct: ${vignette.correctOption})",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = vignette.phase2DeductiveChain,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    // PHASE 3: AUDIT (Distractor Analysis for EVERY option)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Phase 3 · Audit (Confusion Clarification — All 5 Options)",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        vignette.phase3DistractorAudit.split(";;").filter { it.contains("||") }.forEach { row ->
                            val parts = row.split("||", limit = 2)
                            val optLetter = parts[0].trim()
                            val explanation = parts.getOrElse(1) { "" }
                            val isRight = optLetter == vignette.correctOption
                            Surface(
                                color = if (isRight) {
                                    MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                                },
                                shape = MaterialTheme.shapes.extraSmall,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "$optLetter: $explanation",
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }

                    // PHASE 4: REVISION TABLE & ETHIOPIAN STG VS INTERNATIONAL
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Phase 4 · Revision Matrix & Protocol Audit",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        vignette.phase4RevisionRows.split(";;").filter { it.contains("||") }.forEach { row ->
                            val cols = row.split("||")
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                shape = MaterialTheme.shapes.extraSmall,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = cols.getOrElse(0) { "" },
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                    Text(
                                        text = "Intl: ${cols.getOrElse(1) { "" }}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                    Text(
                                        text = "Local/Pearl: ${cols.getOrElse(2) { "" }}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            shape = MaterialTheme.shapes.small,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Ethiopian STG / 2025 Proclamation vs International: ${vignette.ethiopianVsInternational}",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    // PHASE 5: SYNAPSES & SIMILAR CONCEPT
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        shape = MaterialTheme.shapes.small,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Hub,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = "Phase 5 · Synapses & Transfer",
                                    style = MaterialTheme.typography.titleSmall
                                )
                            }
                            Text(
                                text = vignette.phase5SynapseLink,
                                style = MaterialTheme.typography.bodySmall
                            )
                            TextButton(
                                onClick = { showSimilarFollowup = !showSimilarFollowup },
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text(if (showSimilarFollowup) "Hide Similar Concept" else "Test Similar Concept Follow-up")
                            }
                            AnimatedVisibility(visible = showSimilarFollowup) {
                                Text(
                                    text = vignette.similarConceptFollowup,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
