package com.example.fitcheck.data.model

data class IngredientItem(
    val name: String,
    val quantity: Double,
    val unit: String,
    val calories: Int
) {
    fun toJsonString(): String {
        val escapedName = name.replace("\"", "\\\"")
        val escapedUnit = unit.replace("\"", "\\\"")
        return """{"name":"$escapedName","quantity":$quantity,"unit":"$escapedUnit","calories":$calories}"""
    }

    companion object {
        fun parseListJson(jsonStr: String?): List<IngredientItem> {
            if (jsonStr.isNullOrBlank()) return emptyList()
            val list = mutableListOf<IngredientItem>()
            try {
                val pattern = Regex("""\{"name":"(.*?)","quantity":([\d\.]+),"unit":"(.*?)","calories":(\d+)\}""")
                pattern.findAll(jsonStr).forEach { match ->
                    val name = match.groupValues[1]
                    val qty = match.groupValues[2].toDoubleOrNull() ?: 0.0
                    val unit = match.groupValues[3]
                    val kcal = match.groupValues[4].toIntOrNull() ?: 0
                    list.add(IngredientItem(name, qty, unit, kcal))
                }
            } catch (e: Exception) {
                // Ignore
            }
            return list
        }

        fun toJsonArrayStr(list: List<IngredientItem>): String {
            return "[" + list.joinToString(",") { it.toJsonString() } + "]"
        }
    }
}

data class RecipeStepItem(
    val order: Int,
    val title: String,
    val description: String,
    val durationMinutes: Int? = null
) {
    fun toJsonString(): String {
        val escapedTitle = title.replace("\"", "\\\"")
        val escapedDesc = description.replace("\"", "\\\"")
        val durStr = if (durationMinutes != null) ""","durationMinutes":$durationMinutes""" else ""
        return """{"order":$order,"title":"$escapedTitle","description":"$escapedDesc"$durStr}"""
    }

    companion object {
        fun parseListJson(jsonStr: String?): List<RecipeStepItem> {
            if (jsonStr.isNullOrBlank()) return emptyList()
            val list = mutableListOf<RecipeStepItem>()
            try {
                val pattern = Regex("""\{"order":(\d+),"title":"(.*?)","description":"(.*?)"(?:,"durationMinutes":(\d+))?\}""")
                pattern.findAll(jsonStr).forEach { match ->
                    val order = match.groupValues[1].toIntOrNull() ?: 1
                    val title = match.groupValues[2]
                    val desc = match.groupValues[3]
                    val dur = match.groupValues[4].toIntOrNull()
                    list.add(RecipeStepItem(order, title, desc, dur))
                }
            } catch (e: Exception) {
                // Ignore
            }
            return list
        }

        fun toJsonArrayStr(list: List<RecipeStepItem>): String {
            return "[" + list.joinToString(",") { it.toJsonString() } + "]"
        }
    }
}
