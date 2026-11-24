package com.example.exam_assistant.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
abstract class AnswerRecordDao {
    @Query("SELECT * FROM answer_records ORDER BY lastAnsweredAt DESC, questionId ASC")
    abstract fun observeAll(): Flow<List<AnswerRecord>>

    @Query("SELECT * FROM answer_records")
    abstract suspend fun getAll(): List<AnswerRecord>

    @Query("DELETE FROM answer_records")
    abstract suspend fun clear()

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    protected abstract suspend fun insert(record: AnswerRecord): Long

    @Query(
        """
        UPDATE answer_records
        SET attemptCount = attemptCount + 1,
            correctCount = correctCount + :correctIncrement,
            lastWasCorrect = :wasCorrect,
            lastAnsweredAt = :answeredAt
        WHERE questionId = :questionId
        """,
    )
    protected abstract suspend fun increment(
        questionId: String,
        correctIncrement: Long,
        wasCorrect: Boolean,
        answeredAt: Long,
    )

    @Transaction
    open suspend fun recordAnswer(questionId: String, wasCorrect: Boolean, answeredAt: Long) {
        val correctIncrement = if (wasCorrect) 1L else 0L
        val inserted = insert(
            AnswerRecord(questionId, 1L, correctIncrement, wasCorrect, answeredAt),
        )
        if (inserted == -1L) {
            increment(questionId, correctIncrement, wasCorrect, answeredAt)
        }
    }
}
