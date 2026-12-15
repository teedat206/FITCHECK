package com.example.fitcheck.data

import com.example.fitcheck.data.entity.MealEntity

object SeedMealsKeep {
    fun getMeals(): List<MealEntity> {
        val goal = SeedData.GOAL_KEEP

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
            createMeal("Phở bò tái truyền thống", "Sáng", 400, 25, "Cung cấp đủ năng lượng và đạm cho buổi sáng năng động.", "Bánh phở 150g, thịt bò tái 90g, nước dùng xương, hành lá"),
            createMeal("Bánh mì pate chả lụa", "Sáng", 380, 10, "Bữa sáng nhanh gọn, hương vị đậm đà quen thuộc.", "Bánh mì 100g, pate 12g, chả lụa 60g, dưa leo"),
            createMeal("Hủ tiếu Nam Vang khô", "Sáng", 420, 20, "Sự kết hợp đa dạng mang lại bữa sáng tròn vị.", "Hủ tiếu 180g, thịt băm 80g, tôm luộc 60g, trứng cút 30g"),
            createMeal("Bún bò Huế chay giò nấm", "Sáng", 380, 20, "Bún bò Huế thơm nức mùi sả ớt thanh đạm.", "Bún tươi 180g, chả chay nấm 50g, đậu hũ 120g, nước dùng sả"),
            createMeal("Bánh cuốn nóng thịt bằm mộc nhĩ", "Sáng", 360, 15, "Bánh cuốn nóng tráng mỏng mềm mượt.", "Bánh cuốn 160g, thịt heo bằm 60g, mộc nhĩ, nước mắm"),
            createMeal("Xôi gấc xé gà nạc", "Sáng", 410, 20, "Xôi gấc đỏ tươi giàu lycopene kết hợp gà xé.", "Xôi gấc 180g, thịt gà xé 70g, dưa leo"),
            createMeal("Hủ tiếu mọc sườn non", "Sáng", 400, 20, "Tô hủ tiếu sườn ngọt thanh năng lượng vừa dồi dào.", "Hủ tiếu 180g, sườn non 80g, mọc nạc 40g"),
            createMeal("Bánh mì ốp la xúc xích nạc", "Sáng", 390, 10, "Bánh mì giòn rụm với trứng kẹp nóng hổi.", "Bánh mì 1 ổ, trứng gà 1 quả, xúc xích nạc 1 cây"),
            createMeal("Cháo lòng heo dồi sụn vừa", "Sáng", 420, 25, "Tô cháo ấm áp đậm đà hương vị truyền thống.", "Cơm tấm 150g, tim gan lòng heo 150g, hành gừng"),
            createMeal("Miến lươn giòn Nghệ An", "Sáng", 370, 20, "Miến lươn thơm ngon đặc sản xứ Nghệ.", "Miến 180g, lươn chiên giòn 170g, rau nổ, răm"),
            createMeal("Bánh mì chả cá Nha Trang", "Sáng", 380, 10, "Chả cá hấp chiên dai thơm kẹp bánh mì giòn.", "Bánh mì 100g, chả cá chiên 80g, dưa chua, ngò"),
            createMeal("Phở gà ta nước trong", "Sáng", 390, 20, "Phở gà ta nước dùng thanh ngọt dịu nhẹ.", "Bánh phở 120g, thịt gà ta xé 80g, lá chanh, hành"),

            // ---- 12 Trưa ----
            createMeal("Cơm tấm sườn nướng", "Trưa", 520, 30, "Món trưa truyền thống thơm ngon, năng lượng cân bằng.", "Cơm tấm 160g, sườn nướng 110g, đồ chua, nước mắm"),
            createMeal("Bún chả Hà Nội", "Trưa", 510, 25, "Thịt nướng thơm lừng ăn kèm bún tươi và rau sống.", "Bún tươi 180g, chả nướng 130g, rau sống, đồ chua củ cải, nước mắm chua ngọt"),
            createMeal("Cá hồi áp chảo sốt bơ chanh khoai tây", "Trưa", 540, 25, "Giàu omega-3 tốt cho tim mạch và trí não.", "Cá hồi phi lê 170g, khoai tây 170g, bơ lạt 10g"),
            createMeal("Cơm gà Hội An xé phay", "Trưa", 500, 25, "Cơm gấc vàng ươm ăn kèm gỏi gà xé phay.", "Cơm dẻo 150g, thịt gà ta 100g, hành tây, rau răm"),
            createMeal("Bún riêu cua giò heo vừa", "Trưa", 490, 25, "Bún riêu chua ngọt thanh nhẹ dịu mát.", "Bún 120g, riêu cua 60g, khoanh giò heo nhỏ 60g, đậu hũ"),
            createMeal("Mì Quảng gà tôm đặc sản", "Trưa", 530, 25, "Đặc sản miền Trung đậm đà thơm béo phồng tôm.", "Mì Quảng 120g, thịt gà 80g, tôm 50g, bánh tráng nướng"),
            createMeal("Cơm bò xào bông thiên lý", "Trưa", 480, 20, "Bò xào bông thiên lý giòn ngọt tự nhiên.", "Cơm trắng 120g, thịt bò 100g, bông thiên lý 100g"),
            createMeal("Bún đậu mắm tôm thịt luộc chả cốm", "Trưa", 550, 20, "Set bún đậu đầy đủ chuẩn vị Hà thành.", "Bún lá 120g, đậu hũ chiên 80g, thịt chân giò 60g, chả cốm"),
            createMeal("Cơm mực xào sa tế rau củ", "Trưa", 490, 20, "Mực xào cay nhẹ đậm vị ăn rất tốn cơm.", "Cơm 120g, mực tươi 120g, hành tây, cần tây"),
            createMeal("Bún cá Rạch Giá chấm mắm ớt", "Trưa", 470, 25, "Bún cá kiên giang thơm ngọt thịt cá lóc.", "Bún 120g, cá lóc phi lê 100g, tôm rim, nước lèo"),
            createMeal("Cơm sườn kho trứng cút", "Trưa", 530, 25, "Cơm gia đình ấm cúng đậm đà bắt vị.", "Cơm trắng 130g, sườn heo 100g, trứng cút 3 quả"),
            createMeal("Bún hải sản tôm bề bề", "Trưa", 510, 25, "Tô bún hải sản chua cay ngọt nước cốt tôm.", "Bún 120g, bề bề 60g, tôm 60g, chả mực 40g"),

            // ---- 12 Tối ----
            createMeal("Canh chua cá lóc & cơm", "Tối", 480, 30, "Món canh đậm đà vị miền Nam, dễ ăn cho bữa tối.", "Cá lóc 120g, bạc hà, đậu bắp, thơm, 1 bát cơm nhỏ"),
            createMeal("Thịt luộc cà pháo mắm tôm & cơm", "Tối", 500, 25, "Hương vị mộc mạc cung cấp đạm và tinh bột vừa đủ.", "Thịt ba chỉ luộc 120g, cà pháo, mắm tôm, cơm trắng"),
            createMeal("Mì xào bò rau củ", "Tối", 520, 20, "Bữa tối nhanh chóng, đầy đủ dưỡng chất.", "Mì vàng 100g, thịt bò 100g, cải ngọt, hành tây"),
            createMeal("Cá chép om dưa & cơm nóng", "Tối", 490, 30, "Cá chép om dưa chua thanh dịu ngon miệng.", "Cá chép 150g, dưa chua 100g, 1 bát cơm trắng"),
            createMeal("Cơm đùi gà kho gừng sả", "Tối", 510, 25, "Đùi gà kho sả ớt ấm bụng ngày se lạnh.", "Cơm trắng 120g, đùi gà 130g, sả, ớt"),
            createMeal("Canh sườn nấu bung dọc mùng", "Tối", 470, 30, "Canh sườn béo nhẹ bung dọc mùng thanh mát.", "Sườn heo 100g, dọc mùng 100g, cà chua, 1 bát cơm"),
            createMeal("Thịt kho tàu củ cải & cơm", "Tối", 530, 35, "Thịt kho củ cải ngọt đậm đà hương vị mâm cơm Việt.", "Thịt heo kho 120g, củ cải trắng 80g, 1 bát cơm"),
            createMeal("Cá bống kho tiêu mặn ngọt & cơm", "Tối", 460, 25, "Cá bống kho tiêu săn cứng cay cay thơm phức.", "Cá bống kho 100g, rau cải luộc, 1 bát cơm"),
            createMeal("Mực dồn thịt sốt cà chua", "Tối", 490, 25, "Mực tươi nhồi thịt bằm sốt cà chua đỏ mọng.", "Mực ống 120g, thịt nạc bằm 60g, cà chua, cơm"),
            createMeal("Canh khoai mỡ thịt băm & cơm", "Tối", 450, 20, "Canh khoai mỡ tím dẻo thơm dịu mát.", "Khoai mỡ 150g, thịt heo băm 50g, ngò ôm, cơm"),
            createMeal("Tôm rim mặn ngọt bún tươi", "Tối", 480, 20, "Tôm rim bóc vỏ vỏ giòn mặn ngọt cuộn bún.", "Tôm tươi 120g, bún tươi 120g, rau sống"),
            createMeal("Bò nhúng dấm rau rừng cuốn bánh tráng", "Tối", 500, 20, "Bò nhúng dấm chua ngọt ăn kèm rau rừng thanh vị.", "Bắp bò 120g, nước dấm dừa, bánh tráng, rau sống"),

            // ---- 10 Phụ ----
            createMeal("Chè đậu đen cốt dừa ít đường", "Phụ", 220, 10, "Món ăn vặt thanh nhiệt, bổ sung năng lượng buổi chiều.", "Đậu đen 100g, nước cốt dừa 30ml, đường phèn"),
            createMeal("Bánh flan truyền thống", "Phụ", 210, 15, "Món tráng miệng ngọt ngào từ trứng sữa thơm béo.", "Trứng gà, sữa đặc, sữa tươi, caramel"),
            createMeal("Sinh tố xoài chín nguyên chất", "Phụ", 200, 5, "Giải khát giàu vitamin C và năng lượng tự nhiên.", "Xoài chín 150g, sữa tươi 100ml"),
            createMeal("Chè hạt sen nhãn Hưng Yên", "Phụ", 180, 15, "Chè hạt sen an thần giúp ngủ ngon.", "Hạt sen tươi 60g, long nhãn 30g, đường thốt nốt"),
            createMeal("Sữa chua nếp cẩm", "Phụ", 230, 5, "Sữa chua dẻo sánh kết hợp nếp cẩm bùi thơm.", "Sữa chua 100g, nếp cẩm nấu dẻo 50g"),
            createMeal("Bánh chuối hấp nước cốt dừa", "Phụ", 240, 15, "Bánh chuối dẻo thơm nước cốt dừa béo ngậy.", "Chuối chín 250g, bột năng 30g, nước cốt dừa 50ml, vừng rang 3g"),
            createMeal("Nước dừa tươi quả xiêm", "Phụ", 150, 2, "Nước dừa tự nhiên bổ sung điện giải cực tốt.", "Nước dừa tươi 300ml, cơm dừa nạo"),
            createMeal("Sinh tố bơ sữa tươi ít đường", "Phụ", 250, 5, "Sinh tố bơ dẻo mịn béo thơm.", "Bơ sáp 100g, sữa tươi 100ml, đá xay"),
            createMeal("Chè thạch sương sáo hạt chia", "Phụ", 170, 5, "Thạch sương sáo đen mát lạnh thanh lọc cơ thể.", "Sương sáo 100g, hạt chia 10g, nước đường thanh"),
            createMeal("Bánh bò hấp thốt nốt", "Phụ", 220, 10, "Bánh bò xốp mềm thơm mùi đường thốt nốt An Giang.", "Bánh bò thốt nốt 100g, dừa nạo")
        )
    }
}
