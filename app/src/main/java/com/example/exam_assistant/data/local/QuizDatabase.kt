package com.example.exam_assistant.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [AnswerRecord::class], version = 1, exportSchema = false)
abstract class QuizDatabase : RoomDatabase() {
    abstract fun answerRecords(): AnswerRecordDao
}
