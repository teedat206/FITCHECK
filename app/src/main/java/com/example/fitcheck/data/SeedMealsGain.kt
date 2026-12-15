package com.example.fitcheck.data

import com.example.fitcheck.data.entity.MealEntity

object SeedMealsGain {
    fun getMeals(): List<MealEntity> {
        val goal = SeedData.GOAL_GAIN

        fun createMeal(
            name: String,
            mealType: String,
            calories: Int,
            prepTimeMinutes: Int,
            description: String,
            ingredients: String
        ): MealEntity {
            val detail = SeedDetailDataHelper.getIndividualMealDetail(name)
            return if (detail != null) {
                MealEntity(
                    name = name,
                    goal = goal,
                    mealType = mealType,
                    calories = calories,
                    prepTimeMinutes = prepTimeMinutes,
                    description = description,
                    ingredients = ingredients,
                    servings = detail.servings,
                    structuredIngredientsJson = detail.ingredientsJson,
                    recipeStepsJson = detail.stepsJson,
                    tips = detail.tips,
                    hasDetail = true
                )
            } else {
                MealEntity(
                    name = name,
                    goal = goal,
                    mealType = mealType,
                    calories = calories,
                    prepTimeMinutes = prepTimeMinutes,
                    description = description,
                    ingredients = ingredients,
                    servings = 1,
                    structuredIngredientsJson = null,
                    recipeStepsJson = null,
                    tips = null,
                    hasDetail = false
                )
            }
        }

        return listOf(
            // ---- 12 Sáng ----
            createMeal("Bánh mì bò kho đặc ruột", "Sáng", 580, 35, "Bữa sáng giàu đạm và calo giúp tăng cân hiệu quả.", "Bánh mì 2 ổ, nạm bò 180g, cà rốt, sả"),
            createMeal("Xôi mặn thập cẩm lạp xưởng", "Sáng", 620, 20, "Năng lượng dồi dào từ nếp và topping giàu dinh dưỡng.", "Xôi nếp 200g, lạp xưởng 50g, chà bông 30g, trứng cút"),
            createMeal("Bánh cuốn nhân thịt chả lụa", "Sáng", 550, 25, "Món ăn mềm mịn cung cấp lượng calo cao.", "Bánh cuốn 250g, thịt băm, chả lụa 70g, hành phi"),
            createMeal("Phở bắp bò gân béo", "Sáng", 600, 25, "Tô phở gân bò thơm béo dồi dào chất đạm.", "Bánh phở 150g, bắp bò 120g, gân bò 50g, nước dùng béo"),
            createMeal("Bún bò Huế giò heo chả giòn", "Sáng", 630, 25, "Tô bún bò huế đậm đà thêm khoanh giò heo béo ngậy.", "Bún to 150g, giò heo 120g, chả cua, bắp bò"),
            createMeal("Bánh mì xíu mại trứng muối", "Sáng", 560, 15, "Xíu mại băm béo bùi kẹp bánh mì rưới sốt cay.", "Bánh mì 2 ổ, xíu mại heo 120g, trứng muối 1 quả"),
            createMeal("Xôi xéo hành phi chà bông mỡ hành", "Sáng", 590, 15, "Xôi dẻo thơm ngậy mỡ hành đậu xanh bùi.", "Nếp dẻo 180g, đậu xanh 50g, chà bông, mỡ hành"),
            createMeal("Bún riêu giò heo đầy đủ topping", "Sáng", 610, 25, "Bún riêu cua thơm nức giò heo huyết huyết tô lớn.", "Bún 150g, khoanh giò 120g, riêu cua, ốc"),
            createMeal("Hủ tiếu mì tôm mực bún chả", "Sáng", 620, 20, "Tô hủ tiếu hải sản tô lớn nạp calo dồi dào.", "Hủ tiếu mì 150g, tôm sú 80g, mực 80g, chả"),
            createMeal("Bánh chưng rán kẹp giò thủ", "Sáng", 640, 15, "Bánh chưng rán giòn rụm béo bùi đậm đà.", "Bánh chưng 150g, giò thủ 60g, dưa hành"),
            createMeal("Bánh canh mọc cua giò heo", "Sáng", 600, 25, "Bánh canh bột lọc dai dẻo nước lèo sệt ngọt.", "Bánh canh 150g, giò heo 100g, mọc cua 60g"),
            createMeal("Miến gà đùi chặt cay", "Sáng", 570, 20, "Miến gà nước lèo béo thơm thịt gà ngon.", "Miến dong 120g, đùi gà chặt 150g, lòng gà"),

            // ---- 12 Trưa ----
            createMeal("Cơm gà chiên mắm bơ tỏi", "Trưa", 780, 35, "Gà chiên giòn thơm bơ tỏi kích thích vị giác tối đa.", "Cơm trắng 200g, đùi gà góc tư 200g, bơ lạt, nước mắm tỏi"),
            createMeal("Bò bít tết khoai tây chiên", "Trưa", 760, 30, "Bữa trưa phong phú protein và chất béo xây dựng cơ bắp.", "Thịt bò thăn 220g, khoai tây chiên 120g, sốt tiêu đen"),
            createMeal("Cơm sườn bì chả đặc biệt", "Trưa", 800, 30, "Phiên bản đầy đủ topping nạp lượng lớn calo.", "Cơm trắng 200g, sườn nướng 120g, bì 40g, chả trứng 50g"),
            createMeal("Cơm thịt heo quay giòn rụm & trứng kho", "Trưa", 750, 25, "Thịt quay giòn béo ngậy kèm trứng kho mặn ngọt.", "Cơm 200g, thịt heo quay 150g, trứng kho 1 quả"),
            createMeal("Bún mắm miền Tây tôm mực thịt quay", "Trưa", 720, 30, "Tô bún mắm đậm đà thơm lừng hải sản miền Tây.", "Bún 150g, mắm cá linh, tôm 80g, mực 80g, heo quay"),
            createMeal("Cơm xào bò lúc lắc khoai tây chiên", "Trưa", 790, 25, "Cơm bò lúc lắc khoai chiên đậm vị xốt.", "Cơm chiên 180g, bò lúc lắc 180g, khoai tây 100g"),
            createMeal("Cơm cá lóc chiên xù xốt chua ngọt", "Trưa", 740, 30, "Cá lóc chiên giòn rụm xốt chua ngọt đưa cơm.", "Cơm 200g, cá lóc chiên 180g, xốt chua ngọt"),
            createMeal("Mì xào giòn hải sản thập cẩm", "Trưa", 770, 25, "Mì chiên giòn rụm xốt hải sản đậm đà.", "Mì giòn 120g, tôm mực cật heo 180g, rau cải"),
            createMeal("Cơm đùi vịt quay xốt tiêu đen", "Trưa", 810, 30, "Vịt quay béo ngậy thơm nức xốt tiêu.", "Cơm trắng 200g, đùi vịt quay 200g, xốt tiêu"),
            createMeal("Bún đậu mắm tôm đặc biệt nem chua chiên", "Trưa", 830, 25, "Mẹt bún đậu đầy đủ nem chua chiên chả cốm béo ngậy.", "Bún 180g, nem chua chiên 80g, chả cốm, dồi chiên"),
            createMeal("Cơm cari gà béo ngậy nước cốt dừa", "Trưa", 760, 35, "Cari gà béo dẻo thơm lừng cốt dừa khoai khoai.", "Cơm 200g, thịt gà 180g, khoai tây, nước cốt dừa 100ml"),
            createMeal("Cơm chiên dương châu tôm lạp xưởng", "Trưa", 780, 20, "Cơm chiên hạt vàng ươm nhiều topping đậm vị.", "Cơm chiên 200g, lạp xưởng 60g, tôm 60g, trứng, đậu hà lan"),

            // ---- 12 Tối ----
            createMeal("Lẩu thái hải sản tôm mực", "Tối", 790, 40, "Bữa tối thị soạn giàu hải sản tươi và mì tôm đậm đà.", "Tôm sú 150g, mực 120g, nghêu 100g, mì gói 2 vắt"),
            createMeal("Gà kho gừng nước cốt dừa", "Tối", 750, 30, "Thịt gà béo ngậy nước cốt dừa ăn kèm 2 bát cơm.", "Thịt gà ta 200g, nước cốt dừa 50ml, gừng, 2 bát cơm"),
            createMeal("Bò lúc lắc khoai tây chiên bơ", "Tối", 770, 25, "Thịt bò mềm mọng xào đậm vị kết hợp khoai tây chiên.", "Thịt bò thăn 180g, ớt chuông, khoai tây chiên 100g"),
            createMeal("Cơm đuôi bò hầm đậu ngự", "Tối", 820, 45, "Đuôi bò hầm mềm dẻo bổ dưỡng đậm đà.", "Đuôi bò 200g, đậu ngự 80g, cà rốt, cơm trắng 200g"),
            createMeal("Cơm sườn cừu áp chảo bơ tỏi", "Tối", 800, 30, "Sườn cừu thơm ngậy bơ tỏi sang trọng.", "Sườn cừu 200g, bơ tỏi, khoai tây, cơm trắng 180g"),
            createMeal("Lẩu riêu cua bắp bò giò heo", "Tối", 830, 35, "Lẩu riêu cua chua ngọt bắp bò díp béo.", "Bắp bò 150g, giò heo 120g, riêu cua, bún 150g"),
            createMeal("Cơm thịt kho trứng hai quả", "Tối", 760, 30, "Thịt kho trứng vị mặn ngọt đậm đà vét sạch cơm.", "Thịt ba chỉ 180g, trứng gà kho 2 quả, 2 bát cơm"),
            createMeal("Mì ý xốt bò bằm phô mai sợi", "Tối", 780, 25, "Mì ý béo ngậy xốt cà chua bò bằm phủ phô mai.", "Mì ý 150g, bò bằm 150g, xốt cà chua, phô mai sợi"),
            createMeal("Cơm chả giò hải sản chiên xù", "Tối", 740, 25, "Chả giò chiên xù xốt mayonnaise béo giòn.", "Chả giò 150g, cơm trắng 200g, xốt bơ trứng"),
            createMeal("Lẩu dê hầm thuốc bắc bún tươi", "Tối", 810, 40, "Thịt dê hầm bổ dưỡng tăng cường sinh lực.", "Thịt dê 200g, thuốc bắc, bún tươi 150g, rau khoai"),
            createMeal("Cơm cá tẩm bột chiên bơ cay", "Tối", 770, 25, "Cá tẩm bột chiên bơ giòn cay béo thơm.", "Phi lê cá 180g, bột chiên giòn, bơ lạt, cơm trắng 200g"),
            createMeal("Cơm canh sườn heo hầm hạt sen củ cải", "Tối", 750, 35, "Sườn heo hầm hạt sen củ cải bùi dẻo.", "Sườn heo 180g, hạt sen 60g, củ cải, 2 bát cơm"),

            // ---- 10 Phụ ----
            createMeal("Sinh tố bơ đậu phộng chuối", "Phụ", 420, 5, "Thức uống bổ sung calo và chất béo thực vật lành mạnh.", "Quả bơ sáp 120g, chuối chín 100g, bơ đậu phộng 22g, sữa tươi 100ml"),
            createMeal("Chè chuối nước cốt dừa trân châu", "Phụ", 380, 20, "Món ngọt béo ngậy cung cấp đường và calo cao.", "Chuối sứ 2 quả, bột báng, nước cốt dừa 80ml"),
            createMeal("Sữa tươi nguyên kem & bánh quy bơ", "Phụ", 400, 2, "Bữa phụ nhanh gọn, giàu năng lượng và chất béo.", "Sữa tươi nguyên kem 300ml, bánh quy bơ 6 cái"),
            createMeal("Sinh tố bơ dừa sáp đặc biệt", "Phụ", 450, 5, "Sinh tố dừa sáp dẻo quánh béo ngậy thơm ngon.", "Dừa sáp 100g, bơ sáp 100g, sữa đặc, đá xay"),
            createMeal("Chè bưởi An Giang béo ngậy", "Phụ", 390, 20, "Chè bưởi giòn giòn sần sật béo nước cốt dừa.", "Củi bưởi 80g, đậu xanh 60g, nước cốt dừa 60ml"),
            createMeal("Bánh mì nướng bơ đường phô mai", "Phụ", 410, 10, "Bánh mì giòn rụm béo thơm phô mai tan chảy.", "Bánh mì 1 ổ, bơ lạt 20g, phô mai lát 2 miếng"),
            createMeal("Sữa hạt óc chó mác ca cacao béo", "Phụ", 370, 5, "Sữa hạt giàu calo và dinh dưỡng cao cấp.", "Sữa hạt 250ml, bột cacao 15g, mật ong"),
            createMeal("Bánh su kem phô mai bơ", "Phụ", 360, 15, "Bánh su kem béo tan ngay trong miệng.", "Bánh su kem 3 cái, nhân phô mai bơ"),
            createMeal("Chè trôi nước đường mật gừng cốt dừa", "Phụ", 430, 25, "Viên chè trôi nước dẻo quánh nhân đậu xanh.", "Bột nếp 100g, đậu xanh 50g, đường thốt nốt, cốt dừa"),
            createMeal("Sinh tố sầu riêng bơ béo", "Phụ", 480, 5, "Sinh tố sầu riêng thơm lừng béo đậm.", "Cơm sầu riêng 80g, bơ chín 80g, sữa đặc 30ml")
        )
    }
}
