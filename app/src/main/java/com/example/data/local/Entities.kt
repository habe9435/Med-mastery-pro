package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notebook_notes")
data class NotebookNoteEntity(
    @PrimaryKey val id: String,
    val notebookId: String,
    val subjectTrackId: String,
    val title: String,
    val speakerFaculty: String,
    val examFocus: String,
    val primaryTopics: String,
    val auditFlag: String,
    val confidenceTag: String,
    val cleanedMarkdown: String,
    val auditCorrectionNote: String,
    val isBookmarked: Boolean = false,
    val isUserIngested: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "vignettes")
data class VignetteEntity(
    @PrimaryKey val id: String,
    val subjectTrackId: String,
    val examTracksCsv: String,
    val confidenceTag: String,
    val title: String,
    val clinicalVignette: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val optionE: String,
    val correctOption: String, // "A".."E"
    // Phase 1: Probe
    val phase1ProbeHint: String,
    // Phase 2: Solve
    val phase2DeductiveChain: String,
    // Phase 3: Audit (serialized "A||explanation;;B||explanation...")
    val phase3DistractorAudit: String,
    // Phase 4: Revision (serialized "param||intl||local;;...")
    val phase4RevisionRows: String,
    val ethiopianVsInternational: String,
    // Phase 5: Synapses
    val phase5SynapseLink: String,
    val similarConceptFollowup: String,
    val isAiGenerated: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "vignette_attempts")
data class VignetteAttemptEntity(
    @PrimaryKey val vignetteId: String,
    val subjectTrackId: String,
    val selectedOption: String,
    val isCorrect: Boolean,
    val attemptedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "anki_cards")
data class AnkiCardEntity(
    @PrimaryKey val id: String,
    val track: String, // CLOZE_TSV or VIGNETTE_BASIC_HTML
    val subjectTrackId: String,
    val front: String,
    val back: String,
    val extra: String,
    val confidenceTag: String,
    val isMastered: Boolean = false,
    val isAiGenerated: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "tutor_messages")
data class TutorMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val role: String, // "user" or "model"
    val content: String,
    val modeLabel: String, // e.g., "Socratic Grounded", "High Thinking", "Fast Recall"
    val groundingSources: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
