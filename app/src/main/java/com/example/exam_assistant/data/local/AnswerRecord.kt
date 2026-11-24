package com.example.exam_assistant.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "answer_records")
data class AnswerRecord(
    @PrimaryKey val questionId: String,
    val attemptCount: Long,
    val correctCount: Long,
    val lastWasCorrect: Boolean,
    val lastAnsweredAt: Long,
)
