package com.example.data.local

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

private const val TAG = "MedRepository"

class MedRepository(private val db: MedMasteryDatabase) {

    val allNotes: Flow<List<NotebookNoteEntity>> = db.notebookNoteDao().observeAllNotes()
    val allVignettes: Flow<List<VignetteEntity>> = db.vignetteDao().observeAllVignettes()
    val allAttempts: Flow<List<VignetteAttemptEntity>> = db.vignetteAttemptDao().observeAllAttempts()
    val allAnkiCards: Flow<List<AnkiCardEntity>> = db.ankiCardDao().observeAllCards()
    val tutorMessages: Flow<List<TutorMessageEntity>> = db.tutorMessageDao().observeMessages()

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        try {
            if (db.notebookNoteDao().count() == 0) {
                db.notebookNoteDao().insertAll(SeedNotebookData.seedNotes)
            }
            if (db.vignetteDao().count() == 0) {
                db.vignetteDao().insertAll(SeedVignetteAndAnkiData.seedVignettes)
            }
            if (db.ankiCardDao().count() == 0) {
                db.ankiCardDao().insertAll(SeedVignetteAndAnkiData.seedAnkiCards)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to seed local Room database", e)
        }
    }

    suspend fun toggleBookmark(noteId: String, bookmarked: Boolean) = withContext(Dispatchers.IO) {
        try {
            db.notebookNoteDao().updateBookmark(noteId, bookmarked)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to toggle bookmark", e)
        }
    }

    suspend fun saveNote(note: NotebookNoteEntity) = withContext(Dispatchers.IO) {
        try {
            db.notebookNoteDao().insert(note)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save note", e)
        }
    }

    suspend fun saveVignette(vignette: VignetteEntity) = withContext(Dispatchers.IO) {
        try {
            db.vignetteDao().insert(vignette)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save vignette", e)
        }
    }

    suspend fun recordAttempt(
        vignetteId: String,
        subjectTrackId: String,
        selectedOption: String,
        isCorrect: Boolean
    ) = withContext(Dispatchers.IO) {
        try {
            db.vignetteAttemptDao().upsertAttempt(
                VignetteAttemptEntity(
                    vignetteId = vignetteId,
                    subjectTrackId = subjectTrackId,
                    selectedOption = selectedOption,
                    isCorrect = isCorrect
                )
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to record vignette attempt", e)
        }
    }

    suspend fun saveAnkiCard(card: AnkiCardEntity) = withContext(Dispatchers.IO) {
        try {
            db.ankiCardDao().insert(card)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save Anki card", e)
        }
    }

    suspend fun saveAnkiCards(cards: List<AnkiCardEntity>) = withContext(Dispatchers.IO) {
        try {
            db.ankiCardDao().insertAll(cards)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save Anki batch", e)
        }
    }

    suspend fun toggleAnkiMastered(id: String, mastered: Boolean) = withContext(Dispatchers.IO) {
        try {
            db.ankiCardDao().updateMastered(id, mastered)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to update Anki mastered state", e)
        }
    }

    suspend fun deleteAnkiCard(id: String) = withContext(Dispatchers.IO) {
        try {
            db.ankiCardDao().deleteById(id)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to delete Anki card", e)
        }
    }

    suspend fun saveTutorMessage(message: TutorMessageEntity) = withContext(Dispatchers.IO) {
        try {
            db.tutorMessageDao().insert(message)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save tutor message", e)
        }
    }

    suspend fun clearTutorHistory() = withContext(Dispatchers.IO) {
        try {
            db.tutorMessageDao().clearAll()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to clear tutor history", e)
        }
    }
}
