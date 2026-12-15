package com.example.fitcheck.data

import kotlin.math.roundToInt

object IngredientCalorieTable {

    // kcal per 100g according to Viện Dinh Dưỡng Bộ Y Tế / USDA
    private val calorieMap = mapOf(
        "Thịt bò thăn" to 145.0,
        "Thịt bò tái" to 145.0,
        "Bắp bò" to 145.0,
        "Nạm bò" to 190.0,
        "Ức gà" to 120.0,
        "Ức gà xé" to 120.0,
        "Thịt gà ta" to 165.0,
        "Đùi gà" to 175.0,
        "Thịt heo nạc" to 140.0,
        "Thịt nạc dăm" to 160.0,
        "Thịt heo bằm" to 150.0,
        "Thịt ba chỉ" to 260.0,
        "Sườn heo" to 200.0,
        "Sườn nướng" to 220.0,
        "Chả lụa" to 136.0,
        "Chả nướng" to 210.0,
        "Bánh phở" to 140.0,
        "Bún tươi" to 110.0,
        "Cơm tấm" to 130.0,
        "Cơm gạo lứt" to 120.0,
        "Cơm trắng" to 130.0,
        "Bánh mì đen" to 250.0,
        "Bánh mì" to 265.0,
        "Yến mạch" to 380.0,
        "Chuối chín" to 89.0,
        "Bột năng" to 350.0,
        "Nước cốt dừa" to 190.0,
        "Đường thốt nốt" to 380.0,
        "Đường tinh luyện" to 387.0,
        "Bơ đậu phộng" to 588.0,
        "Bơ lạt" to 717.0,
        "Quả bơ sáp" to 160.0,
        "Sữa tươi nguyên kem" to 62.0,
        "Sữa tươi không đường" to 50.0,
        "Cá hồi phi lê" to 208.0,
        "Cá lóc" to 97.0,
        "Tôm tươi" to 85.0,
        "Mực tươi" to 92.0,
        "Cá ngừ" to 130.0,
        "Đậu hũ non" to 55.0,
        "Trứng gà" to 140.0,
        "Nước mắm gừng" to 33.33,
        "Nước mắm chua ngọt" to 100.0,
        "Mỡ hành" to 260.0,
        "Rau sống" to 15.0,
        "Dưa leo" to 15.0,
        "Xà lách" to 15.0,
        "Hành lá" to 25.0,
        "Đồ chua củ cải" to 14.0,
        "Bông cải xanh" to 34.0,
        "Khoai tây" to 77.0,
        "Khoai lang" to 86.0,
        "Hạt hạnh nhân" to 579.0,
        "Vừng rang" to 573.0,
        "Muối tinh" to 0.0
    )

    fun getKcalPer100g(ingredientName: String): Double {
        val trimmed = ingredientName.trim()
        calorieMap.forEach { (key, kcal) ->
            if (trimmed.contains(key, ignoreCase = true) || key.contains(trimmed, ignoreCase = true)) {
                return kcal
            }
        }
        return when {
            trimmed.contains("thịt", ignoreCase = true) -> 160.0
            trimmed.contains("cá", ignoreCase = true) -> 120.0
            trimmed.contains("rau", ignoreCase = true) -> 20.0
            trimmed.contains("sữa", ignoreCase = true) -> 60.0
            trimmed.contains("bánh", ignoreCase = true) -> 150.0
            else -> 100.0
        }
    }

    fun calculateCalories(ingredientName: String, quantityGrams: Double): Int {
        val kcalPer100g = getKcalPer100g(ingredientName)
        return ((quantityGrams / 100.0) * kcalPer100g).roundToInt()
    }
}
