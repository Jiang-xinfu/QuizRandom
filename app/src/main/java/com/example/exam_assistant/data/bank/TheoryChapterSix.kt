package com.example.exam_assistant.data.bank

import com.example.exam_assistant.data.Question
import com.example.exam_assistant.data.QuestionType

// 来源 第六章   社会主义的发展及其规律.docx
internal val TheoryChapterSix: List<Question> = listOf(
    Question(
        id = "theory-06-001",
        stem = "马克思主义关于无产阶级革命形式的基本观点（ ）",
        options = listOf(
            "暴力革命是无产阶级革命的唯一形式",
            "暴力革命是主要的基本形式",
            "在任何情况下都要争取和平发展原则",
            "无产阶级革命有暴力和和平两种形式",
        ),
        answerIndex = 1,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(3),
    ),
    Question(
        id = "theory-06-002",
        stem = "社会主义社会的主要特征有（ ）",
        options = listOf(
            "剥削制度的消灭和在生产资料所有制上坚持以公有制为主体",
            "按劳分配",
            "大力发展社会主义市场经济",
            "坚持马克思主义指导、共产党的领导",
        ),
        answerIndex = 0,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(1, 2, 3),
    ),
    Question(
        id = "theory-06-003",
        stem = "空想社会主义者只看到了资本主义必然灭亡的命运，却未能揭示资本主义必然灭亡的经济根源；要求埋葬资本主义却看不到埋葬资本主义的力量；憧憬取代资本主义的理想社会，却找不到通往理想社会的现实道路。",
        options = listOf("正确", "错误"),
        answerIndex = 0,
        type = QuestionType.TRUE_FALSE,
    ),
    Question(
        id = "theory-06-004",
        stem = "无产阶级政党选择革命形式和道路应该遵循的基本原则是（ ）",
        options = listOf(
            "暴力革命是无产阶级革命的唯一形式原则",
            "马克思主义普遍真理与本国具体实际相结合的原则",
            "由各国共产党自己决定、反对国际组织发号施令的原则",
            "在任何情况下都要争取和平发展原则",
        ),
        answerIndex = 1,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(2),
    ),
    Question(
        id = "theory-06-005",
        stem = "马克思、恩格斯适应社会的需要，在新的历史条件下创立和发展了（ ）和（ ），为实现社会主义从空想到科学的飞跃奠定了坚实的理论基础。",
        options = listOf(
            "唯物史观",
            "劳动价值论",
            "剩余价值学说",
            "无产阶级专政学说",
        ),
        answerIndex = 0,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(2),
    ),
    Question(
        id = "theory-06-006",
        stem = "习近平指出：“社会主义从来都是在开拓中前进的。”这是对社会主义历史进程的全面总结，也是对社会主义事业发展的深刻启示。如何理解在实践中开拓前进是社会主义事业发展的必然要求？",
        options = listOf(
            "社会主义是亿万人民群众的伟大实践",
            "社会主义实践是一个不断探索的过程",
            "实践探索中出现某种曲折并不改变社会主义的前进趋势",
            "推进社会主义实践发展必须有开拓奋进的精神状态。",
        ),
        answerIndex = 0,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(1, 2, 3),
    ),
    Question(
        id = "theory-06-007",
        stem = "经济文化相对落后国家可以先于发达资本主义国家进入社会主义,违背了马克思主义关于生产关系一定要适合生产力状况的规律。( )",
        options = listOf("正确", "错误"),
        answerIndex = 1,
        type = QuestionType.TRUE_FALSE,
    ),
    Question(
        id = "theory-06-008",
        stem = "社会主义民主与资本主义民主没有本质区别，其实是一样的。",
        options = listOf("正确", "错误"),
        answerIndex = 1,
        type = QuestionType.TRUE_FALSE,
    ),
    Question(
        id = "theory-06-009",
        stem = "社会改革没有统一的、固定的模式，需要解放思想、实事求是、与时俱进、大胆实践和探索。",
        options = listOf("正确", "错误"),
        answerIndex = 0,
        type = QuestionType.TRUE_FALSE,
    ),
    Question(
        id = "theory-06-010",
        stem = "目前,世界社会主义运动已经开始复苏,并出现区域性强劲发展,特别是中国特色社会主义成为世界社会主义运动的主要推动力量。( )",
        options = listOf("正确", "错误"),
        answerIndex = 0,
        type = QuestionType.TRUE_FALSE,
    ),
)
