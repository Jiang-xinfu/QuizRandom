package com.example.exam_assistant.data.bank

import com.example.exam_assistant.data.Question
import com.example.exam_assistant.data.QuestionType

// 来源 第七章 共产主义崇高理想及其最终实现.docx
internal val TheoryChapterSeven: List<Question> = listOf(
    Question(
        id = "theory-07-001",
        stem = "关于共产主义，下列表述正确的是（ ）",
        options = listOf(
            "共产主义是一种科学的理论",
            "共产主义是一种科学理论指导下的现实的运动",
            "共产主义是一种未来的社会制度和社会形态",
            "共产主义是历史发展的必然趋势",
        ),
        answerIndex = 0,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(1, 2, 3),
    ),
    Question(
        id = "theory-07-002",
        stem = "关于共产主义理想实现的必然性，马克思主义除了从社会形态更替规律上作了一般性的历史观论证外,还通过对资本主义社会深入研究，科学地论证了（ ）",
        options = listOf(
            "资本主义的历史暂时性",
            "资本主义发展自我否定的趋势",
            "工人阶级解放斗争胜利的必然性",
            "工人阶级推翻旧世界，建设新世界的历史使命",
        ),
        answerIndex = 0,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(1, 2, 3),
    ),
    Question(
        id = "theory-07-003",
        stem = "社会生产力高度发展，产品极大丰富，是共产主义社会实现的必要条件。",
        options = listOf("正确", "错误"),
        answerIndex = 0,
        type = QuestionType.TRUE_FALSE,
    ),
    Question(
        id = "theory-07-004",
        stem = "在实现社会主义的自我发展与完善中要（ ）",
        options = listOf(
            "以与时俱进的马克思主义理论为指导，把握正确的改革方向",
            "选择正确的改革方式与步骤，因地制宜循序渐进",
            "妥善处理改革、发展与稳定的关系",
            "完全按照发达国家模式发展",
        ),
        answerIndex = 0,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(1, 2),
    ),
    Question(
        id = "theory-07-005",
        stem = "列宁在《莫斯科吟》中写道：“十月革命，犹如通天火柱一般，后面燃烧着过去的残物，前面照耀着将来的新途径。”下列对俄国十月革命的评价正确的是（ ）",
        options = listOf(
            "人类历史上首次取得胜利的社会主义革命",
            "打破资本主义一统天下的格局",
            "推动亚洲国家的民族独立运动",
            "建立无产阶级专政的第一次尝试",
        ),
        answerIndex = 0,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(1, 2),
    ),
    Question(
        id = "theory-07-006",
        stem = "共产主义理想一定能实现，是以人类社会发展规律以及资本主义社会的基本矛盾发展为依据的。",
        options = listOf("正确", "错误"),
        answerIndex = 0,
        type = QuestionType.TRUE_FALSE,
    ),
    Question(
        id = "theory-07-007",
        stem = "实现人的自由而全面的发展，是马克思主义追求的根本价值目标。",
        options = listOf("正确", "错误"),
        answerIndex = 0,
        type = QuestionType.TRUE_FALSE,
    ),
    Question(
        id = "theory-07-008",
        stem = "共产主义远大理想与中国特色社会主义共同理想的关系是（ ）",
        options = listOf(
            "从时间上看，二者是最终理想与阶段理想的关系",
            "从层次上看，二者是最高纲领与最低纲领的关系",
            "从范围上看，二者是全人类理想与全体中国人民理想的关系",
            "从哲学上看，二者是抽象和具体的关系",
        ),
        answerIndex = 0,
        type = QuestionType.MULTIPLE_CHOICE,
        additionalAnswerIndices = setOf(1, 2),
    ),
    Question(
        id = "theory-07-009",
        stem = "在社会主义初级阶段只能讲树立中国特色社会主义共同理想，而不应提树立共产主义远大理想，否则就是脱离实际。",
        options = listOf("正确", "错误"),
        answerIndex = 1,
        type = QuestionType.TRUE_FALSE,
    ),
    Question(
        id = "theory-07-010",
        stem = "树立和追求共产主义远大理想，应该积极投身中国特色社会主义建设事业，从我做起，从现在做起。",
        options = listOf("正确", "错误"),
        answerIndex = 0,
        type = QuestionType.TRUE_FALSE,
    ),
)
