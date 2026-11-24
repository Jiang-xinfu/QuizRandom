# QuizRandom

QuizRandom 是离线 Android 刷题应用。工程内置 2,045 道中国近现代史纲要和马克思主义基本原理题，包含单选、多选和判断。作答记录和设置保存在设备上。

## 1. 目录结构

```text
QuizRandom/
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── gradle/
│   ├── libs.versions.toml
│   ├── gradle-daemon-jvm.properties
│   └── wrapper/
└── app/
    ├── build.gradle.kts
    └── src/main/
        ├── AndroidManifest.xml
        ├── res/values/
        │   ├── strings.xml
        │   └── themes.xml
        └── java/com/example/exam_assistant/
            ├── MainActivity.kt
            ├── data/
            │   ├── Question.kt
            │   ├── SampleQuestions.kt
            │   ├── bank/
            │   └── local/
            │       ├── AnswerRecord.kt
            │       ├── AnswerRecordDao.kt
            │       ├── QuizDatabase.kt
            │       └── QuizSettingsStore.kt
            └── ui/
                ├── QuizUiState.kt
                ├── QuizViewModel.kt
                ├── QuizApp.kt
                ├── screens/
                │   ├── HomeScreen.kt
                │   ├── QuizScreen.kt
                │   ├── WrongAnswersScreen.kt
                │   └── SettingsScreen.kt
                └── theme/
                    ├── Theme.kt
                    └── Type.kt
```

目录树展示主要源码及配置。图标、测试和本机 SDK 路径配置沿用 Android Studio 工程。

## 2. Gradle 配置

Kotlin、Compose Material 3、Room、KSP 和 DataStore 通过 Gradle 配置。[settings.gradle.kts](settings.gradle.kts) · [build.gradle.kts](build.gradle.kts) · [app/build.gradle.kts](app/build.gradle.kts) · [libs.versions.toml](gradle/libs.versions.toml)

`minSdk = 26`，`targetSdk = 35`，`compileSdk = 37`。项目和启动器名称为 QuizRandom，应用 ID 沿用 `com.example.exam_assistant`。

## 3. AndroidManifest.xml

应用注册一个启动 Activity，并声明震动权限。应用运行无需联网。[AndroidManifest.xml](app/src/main/AndroidManifest.xml)

## 4. 题目与内置题库

`Question` 的 `answerIndex` 从 0 开始。多选题通过 `additionalAnswerIndices` 保存其余正确选项。三份历史表格和八份原理文档共 2,082 条题目记录，合并 37 条题干、选项和答案相同的重复记录后，收录 791 道单选题、564 道多选题、690 道判断题。附件提供了标准答案，解析字段留空。保留已有题目的 ID 即可关联原有答题记录，为新题分配新 ID。[Question.kt](app/src/main/java/com/example/exam_assistant/data/Question.kt) · [SampleQuestions.kt](app/src/main/java/com/example/exam_assistant/data/SampleQuestions.kt) · [题库源码](app/src/main/java/com/example/exam_assistant/data/bank)

## 5. Room

Room 保存每道题的作答次数、答对次数、最近答题结果和时间。DAO 通过事务更新计数，通过 Flow 推送记录变化。[AnswerRecord.kt](app/src/main/java/com/example/exam_assistant/data/local/AnswerRecord.kt) · [AnswerRecordDao.kt](app/src/main/java/com/example/exam_assistant/data/local/AnswerRecordDao.kt) · [QuizDatabase.kt](app/src/main/java/com/example/exam_assistant/data/local/QuizDatabase.kt)

## 6. ViewModel、状态与设置

ViewModel 使用 StateFlow 发布界面状态。DataStore 持久化四个设置开关。默认只抽未做过的题、显示解析，深色模式和震动默认关闭。[QuizViewModel.kt](app/src/main/java/com/example/exam_assistant/ui/QuizViewModel.kt) · [QuizUiState.kt](app/src/main/java/com/example/exam_assistant/ui/QuizUiState.kt) · [QuizSettingsStore.kt](app/src/main/java/com/example/exam_assistant/data/local/QuizSettingsStore.kt)

## 7. Compose 页面

Activity 加载主题并收集状态，`QuizApp` 根据状态切换页面。[MainActivity.kt](app/src/main/java/com/example/exam_assistant/MainActivity.kt) · [QuizApp.kt](app/src/main/java/com/example/exam_assistant/ui/QuizApp.kt) · [首页](app/src/main/java/com/example/exam_assistant/ui/screens/HomeScreen.kt) · [答题页](app/src/main/java/com/example/exam_assistant/ui/screens/QuizScreen.kt) · [错题列表](app/src/main/java/com/example/exam_assistant/ui/screens/WrongAnswersScreen.kt) · [设置页](app/src/main/java/com/example/exam_assistant/ui/screens/SettingsScreen.kt)

## 8. 随机抽题与判题

每轮开始时，ViewModel 根据当前模式选出候选题并打乱顺序。同一轮按队列推进，每题出现一次。普通练习默认从尚未作答的题中抽取，错题重练始终从最近一次答错的题中抽取。单选和判断点选即判题，多选点击「提交答案」后按正确选项集合判题。Room 写入成功后即可继续。

首页「已做数」按不同题目计数。「正确率」为累计答对次数除以累计作答次数。清空前需确认，操作只删除 Room 中的答题记录。

## 9. 编译运行

1. 用 Android Studio 打开工程根目录。确认已安装 Android SDK 37.0，Gradle JDK 选择 Android Studio 自带的 JDK 25。
2. 执行 Gradle Sync。首次构建可能需要下载 Gradle 依赖。
3. 选择 `app`，连接 Android 8.0（API 26）或以上版本的设备，或选择模拟器，点击 **Run**。

也可在工程根目录用 PowerShell 构建和运行检查。先将 `JAVA_HOME` 指向本机的 JDK 25。

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

Debug APK 位于工程的 `app/build/outputs/apk/debug/app-debug.apk`。
