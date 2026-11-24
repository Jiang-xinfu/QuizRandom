package com.example.exam_assistant.data

import com.example.exam_assistant.data.bank.HistoryMultipleChoice
import com.example.exam_assistant.data.bank.HistorySingleChoice
import com.example.exam_assistant.data.bank.HistoryTrueFalse
import com.example.exam_assistant.data.bank.TheoryChapterFive
import com.example.exam_assistant.data.bank.TheoryChapterFour
import com.example.exam_assistant.data.bank.TheoryChapterOne
import com.example.exam_assistant.data.bank.TheoryChapterSeven
import com.example.exam_assistant.data.bank.TheoryChapterSix
import com.example.exam_assistant.data.bank.TheoryChapterThree
import com.example.exam_assistant.data.bank.TheoryChapterTwo
import com.example.exam_assistant.data.bank.TheoryIntroduction

const val QUESTION_BANK_NAME = "中国近现代史纲要 · 马克思主义基本原理"

val SampleQuestions: List<Question> = buildList {
    addAll(HistorySingleChoice)
    addAll(HistoryMultipleChoice)
    addAll(HistoryTrueFalse)
    addAll(TheoryIntroduction)
    addAll(TheoryChapterOne)
    addAll(TheoryChapterTwo)
    addAll(TheoryChapterThree)
    addAll(TheoryChapterFour)
    addAll(TheoryChapterFive)
    addAll(TheoryChapterSix)
    addAll(TheoryChapterSeven)
}.also { questions ->
    require(questions.distinctBy(Question::id).size == questions.size)
}
