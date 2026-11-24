package com.example.exam_assistant.data

enum class QuestionType(val label: String) {
    SINGLE_CHOICE("单选题"),
    MULTIPLE_CHOICE("多选题"),
    TRUE_FALSE("判断题"),
}

data class Question(
    val id: String,
    val stem: String,
    val options: List<String>,
    val answerIndex: Int,
    val explanation: String? = null,
    val type: QuestionType = QuestionType.SINGLE_CHOICE,
    val additionalAnswerIndices: Set<Int> = emptySet(),
) {
    val correctAnswerIndices: Set<Int> = additionalAnswerIndices + answerIndex

    init {
        require(id.isNotBlank() && stem.isNotBlank())
        require(options.size in 2..6)
        require(options.none(String::isBlank))
        require(answerIndex !in additionalAnswerIndices)
        require(correctAnswerIndices.all { it in options.indices })
        require((type == QuestionType.MULTIPLE_CHOICE) == additionalAnswerIndices.isNotEmpty())
        require(type != QuestionType.TRUE_FALSE || options.size == 2)
    }
}
