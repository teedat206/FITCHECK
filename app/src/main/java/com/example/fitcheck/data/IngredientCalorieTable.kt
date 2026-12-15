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
        "Chả chay nấm" to 136.0,
        "Chả lụa" to 136.0,
        "Chả nướng" to 210.0,
        "Bánh phở" to 140.0,
        "Vỏ bột nguyên cám" to 250.0,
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
        "Chanh tươi" to 29.0,
        "Rau sống" to 15.0,
        "Dưa leo" to 15.0,
        "Xà lách" to 15.0,
        "Hành lá" to 25.0,
        "Đồ chua củ cải" to 14.0,
        "Bông cải xanh" to 34.0,
        "Khoai tây chiên" to 290.0,
        "Khoai tây" to 77.0,
        "Khoai lang" to 86.0,
        "Hạt hạnh nhân" to 579.0,
        "Vừng rang" to 573.0,
        "Tiêu đen" to 250.0,
        "Gừng tươi" to 50.0,
        "Muối tinh" to 0.0,
        "Dâu tây" to 32.0,
        "Cần tây" to 16.0,
        "Dứa" to 50.0,
        "Táo xanh" to 52.0,
        "Cà rốt" to 45.0,
        "Cam tươi" to 45.0,
        "Đuôi bò" to 220.0,
        "Sườn cừu" to 210.0,
        "Cá thu" to 180.0,
        "Cà chua" to 18.0,
        "Mọc nạc" to 160.0,
        "Dọc mùng" to 14.0,
        "Rong biển khô" to 45.0,
        "Phi lê cá rô phi" to 110.0,
        "Đậu ve" to 30.0,
        "Bí đỏ" to 26.0,
        "Rau đắng" to 20.0,
        "Thịt thăn heo" to 140.0,
        "Khổ qua" to 17.0,
        "Mộc nhĩ" to 25.0,
        "Cua đồng" to 89.0,
        "Rau mồng tơi" to 19.0,
        "Bầu" to 14.0,
        "Múi bưởi" to 38.0,
        "Ổi" to 38.0,
        "Hạt óc chó" to 654.0,
        "Sữa hạt macca" to 50.0,
        "Hạt chia" to 486.0,
        "Dưa hấu" to 30.0,
        "Thanh long" to 60.0,
        "Nước ép cà rốt cam" to 45.0,
        "Cơm dẻo" to 130.0,
        "Thịt gà ta xé" to 165.0,
        "Riêu cua" to 120.0,
        "Khoanh giò heo" to 230.0,
        "Mì Quảng" to 160.0,
        "Thịt bò" to 145.0,
        "Bông thiên lý" to 24.0,
        "Bún lá" to 110.0,
        "Đậu hũ chiên" to 270.0,
        "Thịt chân giò" to 230.0,
        "Chả cốm" to 220.0,
        "Sa tế" to 400.0,
        "Trứng cút" to 158.0,
        "Bề bề" to 85.0,
        "Chả mực" to 210.0,
        "Bạc hà" to 15.0,
        "Đậu bắp" to 33.0,
        "Thơm" to 50.0,
        "Cà pháo" to 15.0,
        "Mắm tôm" to 73.0,
        "Mì vàng" to 150.0,
        "Cá chép" to 126.0,
        "Dưa chua" to 19.0,
        "Củ cải trắng" to 18.0,
        "Cá bống" to 90.0,
        "Rau cải" to 15.0,
        "Mực ống" to 92.0,
        "Khoai mỡ" to 120.0,
        "Đậu đen" to 340.0,
        "Xoài chín" to 60.0,
        "Hạt sen tươi" to 89.0,
        "Long nhãn" to 280.0,
        "Nếp cẩm" to 340.0,
        "Nước dừa tươi" to 19.0,
        "Cơm dừa" to 354.0,
        "Bơ sáp" to 160.0,
        "Sương sáo" to 18.0,
        "Bánh bò" to 220.0,
        "Xôi nếp" to 200.0,
        "Lạp xưởng" to 340.0,
        "Chà bông" to 380.0,
        "Gân bò" to 150.0,
        "Xíu mại heo" to 200.0,
        "Trứng muối" to 350.0,
        "Đậu xanh" to 330.0,
        "Bánh chưng" to 230.0,
        "Giò thủ" to 260.0,
        "Bánh canh" to 150.0,
        "Miến dong" to 330.0,
        "Đùi gà góc tư" to 190.0,
        "Bì heo" to 250.0,
        "Chả trứng" to 200.0,
        "Thịt heo quay" to 300.0,
        "Mắm cá linh" to 100.0,
        "Phô mai sợi" to 380.0,
        "Chả giò" to 230.0,
        "Thịt dê" to 143.0,
        "Sữa đặc" to 320.0,
        "Bột báng" to 350.0,
        "Dừa sáp" to 230.0,
        "Cùi bưởi" to 40.0,
        "Phô mai lát" to 350.0,
        "Bột cacao" to 230.0,
        "Mật ong" to 304.0,
        "Bánh su kem" to 320.0,
        "Bột nếp" to 350.0,
        "Cơm sầu riêng" to 147.0
    )

    fun getKcalPer100g(ingredientName: String): Double {
        val trimmed = ingredientName.trim()
        val exact = calorieMap.entries.firstOrNull { (key, _) -> key.equals(trimmed, ignoreCase = true) }
        if (exact != null) return exact.value

        calorieMap.forEach { (key, kcal) ->
            if (trimmed.contains(key, ignoreCase = true)) {
                return kcal
            }
        }
        calorieMap.forEach { (key, kcal) ->
            if (key.contains(trimmed, ignoreCase = true)) {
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
