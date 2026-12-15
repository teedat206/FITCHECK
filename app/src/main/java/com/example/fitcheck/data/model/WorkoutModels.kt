package com.example.fitcheck.data.model

data class ExerciseDetailItem(
    val name: String,
    val sets: Int? = null,
    val reps: String? = null,
    val durationSeconds: Int? = null,
    val restSeconds: Int = 30,
    val startingPosition: String,
    val movementSteps: String,
    val breathing: String,
    val commonMistakes: String,
    val modifications: String,
    val caloriesEstimate: Int
) {
    fun toJsonString(): String {
        val nameEsc = name.replace("\"", "\\\"")
        val setsStr = if (sets != null) ""","sets":$sets""" else ""
        val repsStr = if (reps != null) ""","reps":"${reps.replace("\"", "\\\"")}" """ else ""
        val durStr = if (durationSeconds != null) ""","durationSeconds":$durationSeconds""" else ""
        val startEsc = startingPosition.replace("\"", "\\\"")
        val moveEsc = movementSteps.replace("\"", "\\\"").replace("\n", "\\n")
        val breathEsc = breathing.replace("\"", "\\\"")
        val mistakeEsc = commonMistakes.replace("\"", "\\\"")
        val modEsc = modifications.replace("\"", "\\\"")

        return """{"name":"$nameEsc"$setsStr$repsStr$durStr,"restSeconds":$restSeconds,"startingPosition":"$startEsc","movementSteps":"$moveEsc","breathing":"$breathEsc","commonMistakes":"$mistakeEsc","modifications":"$modEsc","caloriesEstimate":$caloriesEstimate}"""
    }

    companion object {
        fun parseListJson(jsonStr: String?): List<ExerciseDetailItem> {
            if (jsonStr.isNullOrBlank()) return emptyList()
            val list = mutableListOf<ExerciseDetailItem>()
            try {
                val itemPattern = Regex("""\{"name":"(.*?)".*?"restSeconds":(\d+).*?"caloriesEstimate":(\d+)\}""")
                itemPattern.findAll(jsonStr).forEach { match ->
                    val fullMatch = match.value
                    val name = match.groupValues[1]
                    val restSeconds = match.groupValues[2].toIntOrNull() ?: 30
                    val caloriesEstimate = match.groupValues[3].toIntOrNull() ?: 0

                    val setsMatch = Regex(""""sets":(\d+)""").find(fullMatch)
                    val sets = setsMatch?.groupValues?.get(1)?.toIntOrNull()

                    val repsMatch = Regex(""""reps":"(.*?)"""").find(fullMatch)
                    val reps = repsMatch?.groupValues?.get(1)

                    val durMatch = Regex(""""durationSeconds":(\d+)""").find(fullMatch)
                    val durSec = durMatch?.groupValues?.get(1)?.toIntOrNull()

                    val startMatch = Regex(""""startingPosition":"(.*?)"""").find(fullMatch)
                    val startPos = startMatch?.groupValues?.get(1) ?: ""

                    val moveMatch = Regex(""""movementSteps":"(.*?)"""").find(fullMatch)
                    val moveSteps = (moveMatch?.groupValues?.get(1) ?: "").replace("\\n", "\n")

                    val breathMatch = Regex(""""breathing":"(.*?)"""").find(fullMatch)
                    val breath = breathMatch?.groupValues?.get(1) ?: ""

                    val mistakeMatch = Regex(""""commonMistakes":"(.*?)"""").find(fullMatch)
                    val mistakes = mistakeMatch?.groupValues?.get(1) ?: ""

                    val modMatch = Regex(""""modifications":"(.*?)"""").find(fullMatch)
                    val mods = modMatch?.groupValues?.get(1) ?: ""

                    list.add(
                        ExerciseDetailItem(
                            name = name,
                            sets = sets,
                            reps = reps,
                            durationSeconds = durSec,
                            restSeconds = restSeconds,
                            startingPosition = startPos,
                            movementSteps = moveSteps,
                            breathing = breath,
                            commonMistakes = mistakes,
                            modifications = mods,
                            caloriesEstimate = caloriesEstimate
                        )
                    )
                }
            } catch (e: Exception) {
                // Ignore
            }
            return list
        }

        fun toJsonArrayStr(list: List<ExerciseDetailItem>): String {
            return "[" + list.joinToString(",") { it.toJsonString() } + "]"
        }
    }
}

data class SimpleSectionItem(
    val title: String,
    val durationMinutes: Int,
    val description: String
) {
    fun toJsonString(): String {
        val titleEsc = title.replace("\"", "\\\"")
        val descEsc = description.replace("\"", "\\\"")
        return """{"title":"$titleEsc","durationMinutes":$durationMinutes,"description":"$descEsc"}"""
    }

    companion object {
        fun parseListJson(jsonStr: String?): List<SimpleSectionItem> {
            if (jsonStr.isNullOrBlank()) return emptyList()
            val list = mutableListOf<SimpleSectionItem>()
            try {
                val pattern = Regex("""\{"title":"(.*?)","durationMinutes":(\d+),"description":"(.*?)"\}""")
                pattern.findAll(jsonStr).forEach { match ->
                    val title = match.groupValues[1]
                    val dur = match.groupValues[2].toIntOrNull() ?: 0
                    val desc = match.groupValues[3]
                    list.add(SimpleSectionItem(title, dur, desc))
                }
            } catch (e: Exception) {
                // Ignore
            }
            return list
        }

        fun toJsonArrayStr(list: List<SimpleSectionItem>): String {
            return "[" + list.joinToString(",") { it.toJsonString() } + "]"
        }
    }
}
