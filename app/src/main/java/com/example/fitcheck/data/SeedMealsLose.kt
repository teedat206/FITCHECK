package com.example.fitcheck.data

import com.example.fitcheck.data.entity.MealEntity

object SeedMealsLose {
    fun getMeals(): List<MealEntity> {
        val goal = SeedData.GOAL_LOSE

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
            createMeal("Cháo yến mạch thịt bằm", "Sáng", 300, 10, "Bữa sáng ấm bụng, giàu chất xơ hòa tan giúp no lâu.", "Yến mạch 40g, thịt heo bằm 90g, hành lá, tiêu"),
            createMeal("Bánh mì đen trứng ốp la", "Sáng", 290, 8, "Cung cấp năng lượng bền vững với carbohydrate phức hợp.", "Bánh mì đen 80g, trứng gà 1 quả, xà lách"),
            createMeal("Khoai lang luộc & sữa đậu nành", "Sáng", 280, 15, "Món thanh vị, giàu vitamin A và chất xơ hỗ trợ tiêu hóa.", "Khoai lang luộc 180g, sữa đậu nành không đường 250ml"),
            createMeal("Súp gà xé nấm tuyết", "Sáng", 240, 20, "Súp gà thanh nhẹ, dễ tiêu hóa cho buổi sáng.", "Ức gà xé 120g, nấm tuyết 30g, trứng gà 1 quả"),
            createMeal("Bún gạo lứt mọc giò sống", "Sáng", 290, 15, "Bún lứt thanh đạm giòn dai ngon miệng.", "Bún lứt 120g, mọc heo nạc 100g, hành ngò"),
            createMeal("Sinh tố yến mạch chuối hạt chia", "Sáng", 260, 5, "Thức uống giàu năng lượng tự nhiên và vi chất.", "Yến mạch 35g, chuối 1 quả, hạt chia 10g, sữa hạnh nhân"),
            createMeal("Bánh bao nguyên cám nhân ức gà", "Sáng", 280, 15, "Bánh bao bột cám ít calo, no lâu.", "Vỏ bột nguyên cám 75g, ức gà bằm 60g, mộc nhĩ"),
            createMeal("Súp bí đỏ đậu hũ mềm", "Sáng", 210, 15, "Súp bí đỏ sánh mịn giàu beta-carotene.", "Bí đỏ 150g, đậu hũ non 80g, ngò rí"),
            createMeal("Bánh cuốn chay nấm mộc nhĩ", "Sáng", 270, 15, "Bánh cuốn mềm thanh đạm ít dầu mỡ.", "Bánh cuốn 140g, nấm mèo, củ sắn, nước mắm chay"),
            createMeal("Cháo hạt kê thịt nạc", "Sáng", 250, 25, "Cháo hạt kê bổ dưỡng thanh lọc dạ dày.", "Hạt kê 40g, thịt nạc dăm 40g, hành hoa"),
            createMeal("Bắp luộc & trứng gà luộc", "Sáng", 230, 15, "Bữa sáng dân dã giàu chất xơ và đạm.", "Bắp nếp luộc 1 trái, trứng gà 1 quả"),
            createMeal("Ngũ cốc hạt & sữa chua không đường", "Sáng", 260, 3, "Nhanh gọn, giàu vi khuẩn có lợi cho đường ruột.", "Yến mạch nướng 35g, sữa chua không đường 150g, hạnh nhân"),

            // ---- 12 Trưa ----
            createMeal("Ức gà luộc cuốn rau sống", "Trưa", 350, 20, "Tối ưu hóa lượng đạm nạc và giảm thiểu chất béo.", "Ức gà 180g, rau sống 100g, nước mắm gừng"),
            createMeal("Cơm gạo lứt tôm hấp bông cải", "Trưa", 380, 25, "Kết hợp đạm hải sản lành mạnh và rau xanh chống oxy hóa.", "Cơm gạo lứt 140g, tôm tươi 150g, bông cải xanh 150g"),
            createMeal("Bún lứt trộn ức gà rau củ", "Trưa", 360, 20, "Thanh mát, không ngấy dầu mỡ, giữ dáng hiệu quả.", "Bún gạo lứt 140g, ức gà xé 120g, dưa leo, giá đỗ"),
            createMeal("Salad cá ngừ ngâm nước dưa leo", "Trưa", 280, 10, "Món salad giòn mát giàu đạm nạc.", "Cá ngừ ngâm nước 130g, dưa leo 100g, xà lách, sốt chanh bơ"),
            createMeal("Mực hấp sả gừng & cơm gạo lứt", "Trưa", 340, 20, "Mực hấp giòn ngọt ít calo.", "Mực tươi 180g, sả, gừng, cơm gạo lứt 130g"),
            createMeal("Miến xào nấm rau củ chay", "Trưa", 310, 15, "Miến dong dai ngon kết hợp nhiều rau nấm.", "Miến dong 160g, đậu hũ non 100g, bông cải xanh"),
            createMeal("Bún chả cá thát lát thì là", "Trưa", 330, 20, "Chả cá tự làm dai ngọt không độn bột.", "Bún tươi 180g, chả cá thát lát 120g, thì là, cà chua"),
            createMeal("Cơm gạo lứt bò xào ớt chuông ít dầu", "Trưa", 390, 20, "Thịt bò giàu sắt kết hợp ớt chuông vitamin C.", "Cơm lứt 140g, thịt bò thăn 110g, ớt chuông"),
            createMeal("Tôm nướng muối ớt & rau xà lách", "Trưa", 300, 15, "Tôm nướng đậm đà ít mỡ.", "Tôm sú 220g, muối ớt, xà lách 150g, rau thơm"),
            createMeal("Gỏi ngó sen tôm thịt ức gà", "Trưa", 290, 20, "Gỏi ngó sen giòn sần sật thanh lọc cơ thể.", "Ngó sen 100g, ức gà 120g, tôm 80g, nước mắm chua ngọt"),
            createMeal("Cá thu sốt cà chua ít mỡ & cơm lứt", "Trưa", 370, 25, "Cá thu giàu omega-3 bổ dưỡng.", "Cá thu 120g, cà chua 2 quả, cơm lứt 150g"),
            createMeal("Bún mọc dọc mùng thanh nhẹ", "Trưa", 340, 20, "Bún mọc nước dùng trong ngọt thanh.", "Bún tươi 180g, mọc nạc 80g, dọc mùng, tía tô"),

            // ---- 12 Tối ----
            createMeal("Canh đậu hũ rong biển thịt băm", "Tối", 250, 15, "Bữa tối nhẹ bụng, thanh lọc cơ thể.", "Đậu hũ non 200g, rong biển khô 5g, thịt heo băm 80g"),
            createMeal("Cá rô phi hấp sả gừng rau luộc", "Tối", 280, 20, "Cung cấp omega-3 và đạm dễ tiêu hóa cho bữa tối ít calo.", "Phi lê cá rô phi 180g, sả, gừng, đậu ve luộc 150g, cơm lứt 45g"),
            createMeal("Canh bí đỏ thịt băm thanh đạm", "Tối", 260, 15, "Vị ngọt thanh giúp bữa tối ngon miệng không tích mỡ.", "Khoai tây 180g, thịt băm 70g, hành ngò"),
            createMeal("Canh hến nấu rau đắng", "Tối", 210, 15, "Canh hến giải nhiệt thanh mát.", "Tôm tươi 150g, rau đắng 200g, hành tím, cơm lứt 45g"),
            createMeal("Thịt heo nạc luộc & xà lách chấm mắm gừng", "Tối", 310, 20, "Thịt nạc luộc không mỡ đạm chất lượng.", "Thịt thăn heo 180g, xà lách 150g, nước mắm gừng"),
            createMeal("Canh khổ qua nhồi thịt nạc", "Tối", 240, 25, "Khổ qua giúp hạ đường huyết và thanh nhiệt.", "Thịt thăn heo 120g, khổ qua 150g, mộc nhĩ, cơm lứt 40g"),
            createMeal("Canh cua đồng nấu rau mồng tơi", "Tối", 220, 20, "Canh cua mát lành giàu canxi.", "Đậu hũ non 120g, rau mồng tơi 200g, cơm lứt 100g"),
            createMeal("Canh tôm nấu bầu sắn", "Tối", 230, 15, "Canh bầu ngọt tự nhiên nhẹ bụng.", "Tôm tươi 140g, bầu gọt vỏ 200g, cơm lứt 65g"),
            createMeal("Cá lóc hấp bầu rau thơm", "Tối", 270, 25, "Cá lóc hấp ngọt thịt không dầu mỡ.", "Thịt cá lóc 150g, bầu khúc 100g, hành ngò"),
            createMeal("Salad ức gà nướng dầu olive", "Tối", 300, 20, "Salad rau xanh kết hợp ức gà áp chảo.", "Ức gà 170g, xà lách 100g, xốt bơ chanh olive"),
            createMeal("Canh riêu cua mồng tơi", "Tối", 240, 20, "Món canh dân dã đậm đà miền Bắc.", "Cua đồng 100g, cà chua, mồng tơi"),
            createMeal("Bầu luộc chấm trứng dầm nước mắm", "Tối", 200, 10, "Món ăn thanh đạm tối giản calo.", "Bầu luộc 200g, trứng gà luộc 1 quả, nước mắm"),

            // ---- 10 Phụ ----
            createMeal("Sữa chua Hy Lạp & dâu tây", "Phụ", 150, 3, "Giàu protein giúp kìm hãm cơn thèm ăn giữa buổi.", "Sữa chua Hy Lạp không đường 100g, dâu tây 50g"),
            createMeal("Táo xanh & hạt hạnh nhân", "Phụ", 160, 2, "Chất béo tốt và chất xơ giòn ngọt.", "Táo xanh 1 quả, hạnh nhân rang 15g"),
            createMeal("Sinh tố cần tây dứa nguyên chất", "Phụ", 120, 5, "Hỗ trợ tiêu hóa và thúc đẩy trao đổi chất.", "Cần tây 100g, dứa 80g"),
            createMeal("Bưởi da xanh chín", "Phụ", 130, 5, "Bưởi mọng nước giàu vitamin C và chất xơ.", "Múi bưởi 200g, muối ớt"),
            createMeal("Ổi tươi rắc xí muội", "Phụ", 125, 3, "Ổi giòn ngọt cực giàu vitamin C.", "Ổi 150g, muối xí muội"),
            createMeal("Hạt óc chó rang mộc", "Phụ", 140, 2, "Giàu omega-3 cho trí não minh mẫn.", "Hạt óc chó 20g, hạnh nhân 10g"),
            createMeal("Sữa hạt macca không đường", "Phụ", 130, 2, "Sữa hạt thơm béo tự nhiên.", "Sữa hạt macca 200ml, hạt chia 5g"),
            createMeal("Dưa hấu mọng nước", "Phụ", 120, 3, "Giải khát mọng nước giàu lycopene.", "Dưa hấu miếng 250g, muối ớt"),
            createMeal("Thanh long ruột đỏ", "Phụ", 125, 3, "Giàu anthocyanin chống lão hóa.", "Thanh long 200g, hạt chia 5g"),
            createMeal("Nước ép cà rốt cam", "Phụ", 135, 5, "Thức uống bổ mắt đẹp da.", "Cà rốt 100g, cam tươi 1 quả")
        )
    }
}
