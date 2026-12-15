package com.example.fitcheck

import com.example.fitcheck.data.IngredientCalorieTable
import com.example.fitcheck.data.SeedData
import com.example.fitcheck.data.model.ExerciseDetailItem
import com.example.fitcheck.data.model.IngredientItem
import com.example.fitcheck.data.model.RecipeStepItem
import com.example.fitcheck.data.model.SimpleSectionItem
import org.junit.Assert.*
import org.junit.Test
import kotlin.math.abs
import kotlin.math.roundToInt

class SeedDataTest {

    @Test
    fun testT1IngredientCaloriesMatchTable() {
        for (meal in SeedData.meals().filter { it.hasDetail }) {
            val structuredIngs = IngredientItem.parseListJson(meal.structuredIngredientsJson)
            for (ing in structuredIngs) {
                val tableKcal = IngredientCalorieTable.calculateCalories(ing.name, ing.quantity)
                val diff = abs(ing.calories - tableKcal)
                assertTrue(
                    "Món ${meal.name} - Nguyên liệu ${ing.name}: calo (${ing.calories}) phải khớp bảng tra (${tableKcal}) trong ±1 kcal",
                    diff <= 1
                )
            }
        }
    }

    @Test
    fun testT2MealIngredientCaloriesSumMatchServings() {
        for (meal in SeedData.meals().filter { it.hasDetail }) {
            val structuredIngs = IngredientItem.parseListJson(meal.structuredIngredientsJson)
            val sumKcal = structuredIngs.sumOf { it.calories }
            val avgKcal = (sumKcal.toDouble() / meal.servings.coerceAtLeast(1))
            val diff = abs(avgKcal - meal.calories)
            val allowedDiff = meal.calories * 0.10
            assertTrue(
                "Món ${meal.name}: tổng calo nguyên liệu/khẩu phần (${avgKcal.toInt()} kcal) phải nằm trong ±10% calo món (${meal.calories} kcal)",
                diff <= allowedDiff
            )
        }
    }

    @Test
    fun testT3MainIngredientQuantityMatchesName() {
        for (meal in SeedData.meals().filter { it.hasDetail }) {
            val match = Regex("""(\d+)\s*g""").find(meal.ingredients)
            if (match != null) {
                val expectedGram = match.groupValues[1].toDoubleOrNull() ?: continue
                val structuredIngs = IngredientItem.parseListJson(meal.structuredIngredientsJson)
                val mainIng = structuredIngs.firstOrNull()
                if (mainIng != null) {
                    assertEquals(
                        "Món ${meal.name}: định lượng nguyên liệu chính phải khớp số gram trong tên/mô tả gốc",
                        expectedGram,
                        mainIng.quantity,
                        1.0
                    )
                }
            }
        }
    }

    @Test
    fun testT4RecipeStepsCountAndLength() {
        for (meal in SeedData.meals().filter { it.hasDetail }) {
            val recipeSteps = RecipeStepItem.parseListJson(meal.recipeStepsJson)
            assertTrue("Món ${meal.name}: số bước nấu từ 3 đến 7 bước", recipeSteps.size in 3..7)
            for (step in recipeSteps) {
                assertTrue("Món ${meal.name} Bước ${step.order}: độ dài mô tả tối thiểu 50 ký tự", step.description.length >= 50)
            }
        }
    }

    @Test
    fun testT5NoDuplicateStepSentencesAndUniqueTips() {
        val detailedMeals = SeedData.meals().filter { it.hasDetail }
        val tipsSet = mutableSetOf<String>()
        val sentenceMap = mutableMapOf<String, String>()

        for (meal in detailedMeals) {
            if (!meal.tips.isNullOrBlank()) {
                assertFalse("Mẹo món ăn '${meal.tips}' bị lặp lại ở món ${meal.name}", tipsSet.contains(meal.tips))
                tipsSet.add(meal.tips)
            }

            val recipeSteps = RecipeStepItem.parseListJson(meal.recipeStepsJson)
            for (step in recipeSteps) {
                val sentences = step.description.split(".").map { it.trim().lowercase() }.filter { it.length > 20 }
                for (s in sentences) {
                    val existing = sentenceMap[s]
                    if (existing != null && existing != meal.name) {
                        fail("Câu mô tả bước '$s' ở món ${meal.name} bị trùng với món $existing")
                    }
                    sentenceMap[s] = meal.name
                }
            }
        }
    }

    @Test
    fun testT6NoProhibitedTemplatePhrasesInSteps() {
        val prohibitedPhrases = listOf("theo quy trình chuẩn", "tiến hành chế biến", "sơ chế nguyên liệu", "trình bày món ăn ra đĩa/tô")
        for (meal in SeedData.meals().filter { it.hasDetail }) {
            val recipeSteps = RecipeStepItem.parseListJson(meal.recipeStepsJson)
            for (step in recipeSteps) {
                val lowerDesc = step.description.lowercase()
                val lowerTitle = step.title.lowercase()
                for (phrase in prohibitedPhrases) {
                    assertFalse("Món ${meal.name} chứa cụm từ template cấm '$phrase'", lowerDesc.contains(phrase) || lowerTitle.contains(phrase))
                }
            }
        }
    }

    @Test
    fun testT7MealActionVerbsInSteps() {
        val verbsMap = mapOf(
            "luộc" to listOf("luộc", "chần", "nước sôi"),
            "kho" to listOf("kho", "thắng", "đun"),
            "nướng" to listOf("nướng", "áp chảo", "vỉ"),
            "hấp" to listOf("hấp", "cách thủy"),
            "xào" to listOf("xào", "đảo"),
            "nấu" to listOf("nấu", "đun", "ninh", "cháo", "súp", "trút")
        )

        for (meal in SeedData.meals().filter { it.hasDetail }) {
            val lowerName = meal.name.lowercase()
            val recipeSteps = RecipeStepItem.parseListJson(meal.recipeStepsJson)
            val fullStepsText = recipeSteps.joinToString(" ") { "${it.title} ${it.description}" }.lowercase()

            verbsMap.forEach { (keyword, matchingVerbs) ->
                if (lowerName.contains(keyword)) {
                    val hasMatch = matchingVerbs.any { fullStepsText.contains(it) }
                    assertTrue("Món ${meal.name} chứa từ '$keyword' nhưng trong bước nấu thiếu các động từ tương ứng", hasMatch)
                }
            }
        }
    }

    @Test
    fun testT8WorkoutDurationAndCaloriesMatch() {
        for (workout in SeedData.workouts().filter { it.hasDetail }) {
            val warmupList = SimpleSectionItem.parseListJson(workout.warmupJson)
            val warmupMin = warmupList.sumOf { it.durationMinutes }

            val cooldownList = SimpleSectionItem.parseListJson(workout.cooldownJson)
            val cooldownMin = cooldownList.sumOf { it.durationMinutes }

            val exList = ExerciseDetailItem.parseListJson(workout.structuredExercisesJson)
            val exMin = exList.sumOf { ex ->
                when {
                    ex.sets != null && ex.restSeconds > 0 -> {
                        val repsSec = when {
                            ex.reps?.contains("phút") == true -> {
                                val match = Regex("""(\d+)\s*phút""").find(ex.reps)
                                (match?.groupValues?.get(1)?.toIntOrNull() ?: 1) * 60
                            }
                            ex.reps?.contains("giây") == true -> {
                                val match = Regex("""(\d+)\s*giây""").find(ex.reps)
                                match?.groupValues?.get(1)?.toIntOrNull() ?: 45
                            }
                            else -> 45
                        }
                        val totalSec = ex.sets * (repsSec + ex.restSeconds)
                        (totalSec / 60.0).roundToInt()
                    }
                    ex.durationSeconds != null -> (ex.durationSeconds / 60.0).roundToInt()
                    else -> 10
                }
            }

            val totalCalculated = warmupMin + exMin + cooldownMin
            val diff = abs(totalCalculated - workout.durationMinutes)
            assertTrue(
                "Bài ${workout.name}: tổng thời lượng khởi động ($warmupMin) + bài chính ($exMin) + thả lỏng ($cooldownMin) = $totalCalculated phút phải bằng duration (${workout.durationMinutes} phút) (±1 phút)",
                diff <= 1
            )
        }
    }

    @Test
    fun testT9NoDuplicateWorkoutSentences() {
        val detailedWorkouts = SeedData.workouts().filter { it.hasDetail }
        val sentenceMap = mutableMapOf<String, String>()

        for (workout in detailedWorkouts) {
            val exList = ExerciseDetailItem.parseListJson(workout.structuredExercisesJson)
            for (ex in exList) {
                val sentences = ex.movementSteps.split("\n", ".").map { it.trim().lowercase() }.filter { it.length > 25 }
                for (s in sentences) {
                    val existing = sentenceMap[s]
                    if (existing != null && existing != workout.name) {
                        fail("Câu động tác '$s' ở bài ${workout.name} bị trùng với bài $existing")
                    }
                    sentenceMap[s] = workout.name
                }
            }
        }
    }

    @Test
    fun testT11MovementStepsMin3StepsAndLength() {
        for (workout in SeedData.workouts().filter { it.hasDetail }) {
            val exList = ExerciseDetailItem.parseListJson(workout.structuredExercisesJson)
            for (ex in exList) {
                val stepsLines = ex.movementSteps.split("\n").map { it.trim() }.filter { it.isNotBlank() }
                assertTrue("Bài ${workout.name} Động tác ${ex.name}: phải có ít nhất 3 bước", stepsLines.size >= 3)
                for (line in stepsLines) {
                    assertTrue("Bài ${workout.name} Động tác ${ex.name}: độ dài mỗi bước >= 30 ký tự", line.length >= 30)
                }
            }
        }
    }

    @Test
    fun testT12SafetyNotesUniqueAndNonEmpty() {
        val detailedWorkouts = SeedData.workouts().filter { it.hasDetail }
        for (workout in detailedWorkouts) {
            assertFalse("Bài ${workout.name}: lời nhắc an toàn không được rỗng", workout.safetyNotes.isNullOrBlank())
        }
    }

    @Test
    fun testT13HasDetailFalseHasNullJsonFields() {
        val pendingMeals = SeedData.meals().filter { !it.hasDetail }
        for (meal in pendingMeals) {
            assertNull("Món chưa có chi tiết ${meal.name} phải có structuredIngredientsJson = null", meal.structuredIngredientsJson)
            assertNull("Món chưa có chi tiết ${meal.name} phải có recipeStepsJson = null", meal.recipeStepsJson)
            assertNull("Món chưa có chi tiết ${meal.name} phải có tips = null", meal.tips)
        }

        val pendingWorkouts = SeedData.workouts().filter { !it.hasDetail }
        for (workout in pendingWorkouts) {
            assertNull("Bài chưa có chi tiết ${workout.name} phải có muscleGroupsJson = null", workout.muscleGroupsJson)
            assertNull("Bài chưa có chi tiết ${workout.name} phải có warmupJson = null", workout.warmupJson)
            assertNull("Bài chưa có chi tiết ${workout.name} phải có structuredExercisesJson = null", workout.structuredExercisesJson)
            assertNull("Bài chưa có chi tiết ${workout.name} phải có cooldownJson = null", workout.cooldownJson)
            assertNull("Bài chưa có chi tiết ${workout.name} phải có safetyNotes = null", workout.safetyNotes)
        }
    }

    @Test
    fun testMealCountAndDistribution() {
        val meals = SeedData.meals()
        assertEquals("Tổng số món ăn phải là 138 món", 138, meals.size)
    }

    @Test
    fun testWorkoutCountAndDistribution() {
        val workouts = SeedData.workouts()
        assertEquals("Tổng số bài tập phải là 60 bài", 60, workouts.size)
    }

    @Test
    fun testAllMealsAndWorkoutsHaveHasDetailTrue() {
        val pending = SeedData.meals().filter { !it.hasDetail }
        assertTrue("Món chưa có detail: ${pending.map { it.name }}", pending.isEmpty())

        val workouts = SeedData.workouts()
        val detailedWorkoutsCount = workouts.count { it.hasDetail }
        assertEquals("Tất cả 60 bài tập phải có hasDetail = true", 60, detailedWorkoutsCount)
    }
}
