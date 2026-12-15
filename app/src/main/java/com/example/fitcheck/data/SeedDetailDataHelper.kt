package com.example.fitcheck.data

import com.example.fitcheck.data.model.ExerciseDetailItem
import com.example.fitcheck.data.model.IngredientItem
import com.example.fitcheck.data.model.RecipeStepItem
import com.example.fitcheck.data.model.SimpleSectionItem

data class MealDetailResult(
    val ingredientsJson: String,
    val stepsJson: String,
    val tips: String,
    val servings: Int = 1
)

data class WorkoutDetailResult(
    val muscleGroupsJson: String,
    val warmupJson: String,
    val exercisesJson: String,
    val cooldownJson: String,
    val safetyNotes: String
)

object SeedDetailDataHelper {

    fun getIndividualMealDetail(name: String): MealDetailResult? {
        return when {
            name.contains("Bánh chuối hấp", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Chuối chín", 250.0, "g", IngredientCalorieTable.calculateCalories("Chuối chín", 250.0)),
                    IngredientItem("Bột năng", 30.0, "g", IngredientCalorieTable.calculateCalories("Bột năng", 30.0)),
                    IngredientItem("Bột năng nấu sốt", 5.0, "g", IngredientCalorieTable.calculateCalories("Bột năng", 5.0)),
                    IngredientItem("Nước cốt dừa", 50.0, "ml", IngredientCalorieTable.calculateCalories("Nước cốt dừa", 50.0)),
                    IngredientItem("Đường thốt nốt", 10.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 10.0)),
                    IngredientItem("Muối tinh", 1.0, "g", 0),
                    IngredientItem("Vừng rang", 3.0, "g", IngredientCalorieTable.calculateCalories("Vừng rang", 3.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế chuối", "Lột vỏ 3 trái chuối sứ chín, bóp nhuyễn phần chuối với 10g đường thốt nốt và 1g muối tinh. Xắt lát mỏng phần chuối còn lại để phủ mặt bánh.", 5),
                    RecipeStepItem(2, "Trộn bột chuối", "Hòa 30g bột năng với 50ml nước ấm rồi đổ vào bát chuối vừa bóp, dùng phới lồng khuấy nhẹ tay cho bột đồng nhất.", 5),
                    RecipeStepItem(3, "Hấp bánh chín trong", "Quết dầu ăn mỏng vào khuôn bánh, trút hỗn hợp vào khuôn và xếp chuối thái lát lên trên. Cho vào nồi hấp cách thủy 18 phút lửa vừa.", 18),
                    RecipeStepItem(4, "Thắng sốt cốt dừa", "Cho 50ml nước cốt dừa, 5g bột năng và chút muối vào nồi nhỏ, đun lửa nhỏ khuấy đều đến khi nước sốt sánh mịn ngậy thơm.", 5),
                    RecipeStepItem(5, "Cắt bánh & Thưởng thức", "Chờ bánh nguội dẻo rồi cắt khối tam giác, tưới chan nước cốt dừa béo ngậy và rắc vừng rang lên trên.", 2)
                )
                val tip = "Bánh chuối hấp béo ngon nhất khi chọn chuối sứ vừa chín tới có độ dẻo tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 2)
            }

            name.contains("Phở bò tái", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh phở", 150.0, "g", IngredientCalorieTable.calculateCalories("Bánh phở", 150.0)),
                    IngredientItem("Thịt bò tái", 90.0, "g", IngredientCalorieTable.calculateCalories("Thịt bò tái", 90.0)),
                    IngredientItem("Bắp bò ninh nước dùng", 40.0, "g", IngredientCalorieTable.calculateCalories("Bắp bò", 40.0)),
                    IngredientItem("Hành lá", 20.0, "g", IngredientCalorieTable.calculateCalories("Hành lá", 20.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Trần bánh phở", "Đun sôi nồi nước lăn tăn, cho 150g bánh phở tươi vào chần nhanh trong 15 giây rồi vớt ra tô sứ.", 3),
                    RecipeStepItem(2, "Thái mỏng thịt bò", "Dùng dao sắc thái 90g thịt bò thăn thành từng lát mỏng ngang thớ để thịt mềm ngọt không bị nhảy dai.", 5),
                    RecipeStepItem(3, "Chan nước dùng nóng hổi", "Đun nước dùng xương bò sôi bùng lên, xếp thịt bò tái và hành lá chẻ lên bát phở rồi chan nước dùng sôi sùng sục vào.", 10),
                    RecipeStepItem(4, "Thưởng thức chuẩn vị", "Vắt thêm miếng chanh tươi, rắc chút tiêu đen xay và ăn kèm rau ngổ gừng tươi.", 2)
                )
                val tip = "Nước dùng phở phải thật sôi khi chan để thịt bò vừa tái chín mềm ngọt lịm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm tấm sườn", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm tấm", 160.0, "g", IngredientCalorieTable.calculateCalories("Cơm tấm", 160.0)),
                    IngredientItem("Sườn nướng", 110.0, "g", IngredientCalorieTable.calculateCalories("Sườn nướng", 110.0)),
                    IngredientItem("Dưa leo", 50.0, "g", IngredientCalorieTable.calculateCalories("Dưa leo", 50.0)),
                    IngredientItem("Mỡ hành", 10.0, "g", IngredientCalorieTable.calculateCalories("Mỡ hành", 10.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp sườn nướng đậm đà", "Đập dập miếng sườn cốt lết 110g, ướp với sả bằm, tỏi, nước mắm, mật ong và ít dầu ăn trong 30 phút.", 15),
                    RecipeStepItem(2, "Nướng sườn than hồng", "Đặt sườn lên bếp than nướng lửa vừa, lật trở đều 2 mặt đến khi sườn chín vàng sém cạnh và dậy mùi thơm.", 12),
                    RecipeStepItem(3, "Đơm cơm tấm & Thưởng thức", "Xới cơm tấm nóng ra đĩa, đặt miếng sườn nướng lên trên, rưới mỡ hành phi thơm và dưa leo xắt lát.", 3)
                )
                val tip = "Thêm chút mật ong khi ướp giúp miếng sườn nướng có màu cánh gián bắt mắt và thịt không bị khô."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Ức gà luộc cuốn", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Ức gà", 180.0, "g", IngredientCalorieTable.calculateCalories("Ức gà", 180.0)),
                    IngredientItem("Bún tươi", 100.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 100.0)),
                    IngredientItem("Rau sống", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 100.0)),
                    IngredientItem("Nước mắm gừng", 15.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm gừng", 15.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc ức gà mọng nước", "Rửa sạch 180g ức gà với chút muối, thả vào nồi nước sôi có vài lát gừng đập dập luộc nhỏ lửa 12 phút.", 12),
                    RecipeStepItem(2, "Xé phay ức gà", "Vớt ức gà ra ngâm vào bát nước đá lạnh 3 phút cho thịt giòn, sau đó xé miếng dài vừa ăn.", 5),
                    RecipeStepItem(3, "Bày đĩa cuốn", "Xếp ức gà xé lên đĩa cùng bún tươi 100g, rau xà lách, dưa leo xắt sợi mỏng và chấm cùng mắm gừng tỏi ớt.", 3)
                )
                val tip = "Ngâm ức gà luộc vào nước đá ngay sau khi vớt giúp thớ thịt gà giữ nguyên độ mọng ngọt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún chả Hà Nội", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 180.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 180.0)),
                    IngredientItem("Chả nướng", 130.0, "g", IngredientCalorieTable.calculateCalories("Chả nướng", 130.0)),
                    IngredientItem("Rau sống", 80.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 80.0)),
                    IngredientItem("Đồ chua củ cải", 50.0, "g", IngredientCalorieTable.calculateCalories("Đồ chua củ cải", 50.0)),
                    IngredientItem("Nước mắm chua ngọt", 20.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 20.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Băm thịt & Tẩm ướp", "Băm 130g thịt heo nạc và ba chỉ, viên thành miếng chả tròn bẹt rồi ướp hành tím bằm, mắm và mật ong.", 15),
                    RecipeStepItem(2, "Nướng chả sém cạnh", "Kẹp chả vào vỉ nướng trên bếp than hồng cho vàng rộm 2 mặt chả miếng và chả viên.", 10),
                    RecipeStepItem(3, "Pha nước mắm chua ngọt", "Pha nước mắm ấm với dấm nẹp, đường, tỏi ớt và đu đủ bào giòn mặn ngọt hài hòa.", 5)
                )
                val tip = "Nước mắm bún chả nên giữ độ ấm vừa phải để dậy hương thơm của thịt nướng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cháo yến mạch", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Yến mạch", 40.0, "g", IngredientCalorieTable.calculateCalories("Yến mạch", 40.0)),
                    IngredientItem("Thịt heo bằm", 90.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 90.0)),
                    IngredientItem("Hành lá", 15.0, "g", IngredientCalorieTable.calculateCalories("Hành lá", 15.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Xào săn thịt bằm", "Cho 90g thịt heo bằm vào nồi phi thơm cùng hành tím và chút gia vị nhạt.", 3),
                    RecipeStepItem(2, "Nấu cháo yến mạch", "Trút 300ml nước đun sôi vào nồi, thả 40g yến mạch cán mỏng vào đun sôi nhỏ lửa 6 phút cho cháo nở bung dẻo.", 6),
                    RecipeStepItem(3, "Múc cháo & Rắc tiêu", "Múc cháo yến mạch nóng ra bát, rắc hành lá thái nhỏ và chút tiêu xay thơm phức.", 2)
                )
                val tip = "Dùng yến mạch cán mỏng giúp cháo nấu nhanh chín dẻo mịn chỉ trong vài phút."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sinh tố bơ đậu phộng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Quả bơ sáp", 120.0, "g", IngredientCalorieTable.calculateCalories("Quả bơ sáp", 120.0)),
                    IngredientItem("Chuối chín", 100.0, "g", IngredientCalorieTable.calculateCalories("Chuối chín", 100.0)),
                    IngredientItem("Bơ đậu phộng", 22.0, "g", IngredientCalorieTable.calculateCalories("Bơ đậu phộng", 22.0)),
                    IngredientItem("Sữa tươi không đường", 100.0, "ml", IngredientCalorieTable.calculateCalories("Sữa tươi không đường", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế hoa quả", "Nạo lấy thịt 120g bơ sáp chín và bóc vỏ 1 trái chuối chín thơm cắt khoanh tròn.", 2),
                    RecipeStepItem(2, "Xay sinh tố mịn sánh", "Cho bơ, chuối, 22g bơ đậu phộng và 100ml sữa tươi vào cối xay sinh tố xay nhuyễn trong 45 giây.", 2),
                    RecipeStepItem(3, "Rót ra ly", "Rót sinh tố dẻo quánh ra ly cao và thưởng thức ngay năng lượng dồi dào.", 1)
                )
                val tip = "Đông lạnh chuối trước khi xay giúp sinh tố có độ dẻo mịn như kem mà không cần cho nhiều đá."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cá hồi áp chảo", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cá hồi phi lê", 170.0, "g", IngredientCalorieTable.calculateCalories("Cá hồi phi lê", 170.0)),
                    IngredientItem("Khoai tây", 170.0, "g", IngredientCalorieTable.calculateCalories("Khoai tây", 170.0)),
                    IngredientItem("Bơ lạt", 10.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 10.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Áp chảo cá hồi", "Thấm khô phi lê cá hồi 170g, ướp chút muối tiêu. Áp chảo mặt da 3 phút đến khi giòn rụm rồi lật mặt thịt 2 phút.", 8),
                    RecipeStepItem(2, "Làm sốt bơ chanh", "Đun chảy 10g bơ lạt trong chảo, vắt 1 muỗng cốt chanh và chút muối vào khuấy tan tạo sốt thơm ngậy.", 4),
                    RecipeStepItem(3, "Luộc khoai tây & Bày đĩa", "Luộc chín khoai tây nghiền mịn làm nếp bánh ăn kèm đĩa cá hồi áp chảo tươi ngon.", 10)
                )
                val tip = "Áp chảo phần da cá hồi trước giúp miếng cá giòn ngon và giữ trọn độ ẩm bên trong."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bò bít tết", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt bò thăn", 220.0, "g", IngredientCalorieTable.calculateCalories("Thịt bò thăn", 220.0)),
                    IngredientItem("Khoai tây", 220.0, "g", IngredientCalorieTable.calculateCalories("Khoai tây", 220.0)),
                    IngredientItem("Bơ lạt", 35.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 35.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế thịt bò", "Dùng khăn thấm khô 220g bò thăn dày 2.5cm, rắc muối biển và tiêu hạt giã dập lên 2 mặt thịt.", 5),
                    RecipeStepItem(2, "Chiên khoai tây giòn", "Cắt khoai tây thành thanh dài, chiên ngập dầu lửa vừa đến khi chín vàng rụm rồi vớt ra ráo dầu.", 12),
                    RecipeStepItem(3, "Ap chảo bò tết Medium-Rare", "Đun chảo gang thật nóng với chút dầu, áp chảo bò 2.5 phút mỗi mặt cùng bơ lạt và tỏi đập dập.", 6),
                    RecipeStepItem(4, "Nghỉ thịt & Bày đĩa", "Để thịt bò nghỉ trên thớt 5 phút trước khi cắt để nước ngọt thịt không bị chảy tràn ra ngoài.", 5)
                )
                val tip = "Luôn để thịt bò nghỉ 5 phút sau khi nướng/áp chảo để thịt mọng nước chuẩn vị bít tết."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Salad ức gà nướng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Ức gà", 170.0, "g", IngredientCalorieTable.calculateCalories("Ức gà", 170.0)),
                    IngredientItem("Xà lách", 100.0, "g", IngredientCalorieTable.calculateCalories("Xà lách", 100.0)),
                    IngredientItem("Dưa leo", 50.0, "g", IngredientCalorieTable.calculateCalories("Dưa leo", 50.0)),
                    IngredientItem("Bơ lạt", 10.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 10.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp & Nướng ức gà", "Ức gà 170g ướp lá thơm và tiêu, áp chảo hoặc nướng nồi chiên không dầu 160 độ C trong 12 phút.", 12),
                    RecipeStepItem(2, "Rửa rau & Trộn salad", "Rửa sạch 100g xà lách tươi, dưa leo xắt miếng dầy vừa ăn.", 5),
                    RecipeStepItem(3, "Thái gà & Chan sốt", "Thái ức gà nướng thành lát mỏng, xếp lên tô rau xanh và rưới sốt bơ chanh dầu olive thơm mát.", 3)
                )
                val tip = "Rửa rau xà lách bằng nước đá giúp rau giòn ngọt và giữ nguyên độ tươi lâu hơn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            else -> null
        }
    }

    fun getIndividualWorkoutDetail(name: String): WorkoutDetailResult? {
        return when {
            name.contains("Burpees", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi","Cơ mông","Cơ ngực","Cơ vai","Cơ lõi (Core)"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp toàn thân", 2, "Xoay cổ tay, cổ chân, vai, hông và đầu gối nhẹ nhàng."),
                    SimpleSectionItem("Jumping Jacks kích hoạt", 2, "Bật nhảy nhẹ nhàng kích hoạt nhịp tim và làm nóng toàn thân.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Burpees bùng nổ",
                        sets = 12,
                        reps = "40 giây tập / 20 giây nghỉ",
                        durationSeconds = 720,
                        restSeconds = 20,
                        startingPosition = "Đứng thẳng người, chân rộng bằng vai, hai tay thả lỏng dọc thân.",
                        movementSteps = "1. Hạ người ngồi xổm (squat), đặt 2 lòng bàn tay xuống sàn rộng bằng vai.\n2. Bật mạnh 2 chân ra sau về tư thế Plank cao, thân người thẳng từ đầu đến gót chân.\n3. Hạ ngực chạm sàn (hoặc hít đất 1 nhịp).\n4. Bật nhảy 2 chân trở lại vị trí ngồi xổm sát tay.\n5. Bật nhảy cao lên không trung, giơ 2 tay qua đầu và tiếp đất nhẹ nhàng bằng nửa bàn chân trước.",
                        breathing = "Hít vào khi hạ người xuống, thở ra dứt khoát khi bật nhảy lên cao.",
                        commonMistakes = "Võng lưng khi ở tư thế Plank, chụm đầu gối vào trong khi tiếp đất, không siết cơ bụng.",
                        modifications = "Bản dễ hơn cho người mới: Bước từng chân ra sau thay vì bật nhảy, bỏ động tác hít đất và không bật nhảy lên cao.",
                        caloriesEstimate = 240
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ đùi trước & đùi sau", 2, "Đứng một chân kéo cổ chân ra sau, giữ 30 giây mỗi bên."),
                    SimpleSectionItem("Giãn cơ vai & ngực", 2, "Đan tay sau lưng mở rộng lồng ngực, hít thở sâu thả lỏng.")
                )
                val safety = "Lưu ý an toàn: Không phù hợp với người bị chấn thương khớp cổ tay, khớp gối hoặc có tiền sử tim mạch. Dừng lại ngay nếu thấy chóng mặt hay tức ngực."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Plank", ignoreCase = true) -> {
                val musclesJson = """["Cơ bụng","Cơ lõi (Core)","Cơ vai","Cơ lưng"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp vai & cổ tay", 2, "Khởi động kĩ khớp vai và cổ tay để chịu lực."),
                    SimpleSectionItem("Tư thế con mèo (Cat-Cow)", 1, "Kéo giãn nhẹ nhàng các đốt sống thắt lưng.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Plank giữ tĩnh siết cơ bụng",
                        sets = 6,
                        reps = "60 giây giữ / 30 giây nghỉ",
                        durationSeconds = 540,
                        restSeconds = 30,
                        startingPosition = "Chống khuỷu tay xuống thảm vuông góc ngay dưới vai, hai chân dang rộng bằng hông, ngón chân chống sàn.",
                        movementSteps = "1. Nâng người lên sao cho thân người tạo thành một đường thẳng từ đầu, lưng, mông đến gót chân.\n2. Siết chặt cơ bụng, siết mông và giữ cổ ở vị trí trung tính nhìn xuống thảm.\n3. Giữ nguyên tư thế tĩnh trong 60 giây.",
                        breathing = "Hít thở đều đặn và nhịp nhàng, tuyệt đối không nín thở khi siết cơ.",
                        commonMistakes = "Võng thắt lưng xuống thấp gây đau lưng, đẩy mông quá cao lên không trung, hoặc ngẩng đầu gây mỏi cổ.",
                        modifications = "Bản dễ hơn: Hạ hai đầu gối chạm thảm (Knee Plank). Bản khó hơn: Nâng luân phiên một chân lên không trung.",
                        caloriesEstimate = 180
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Tư thế em bé (Child Pose)", 3, "Quỳ gối ngửa lưng thả lỏng thắt lưng và bờ vai hoàn toàn.")
                )
                val safety = "Lưu ý an toàn: Người đau thắt lưng cấp tính không nên giữ Plank quá 30 giây mỗi hiệp."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Chạy bộ tại chỗ", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi","Cơ bắp chân","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ chân & khớp gối", 2, "Xoay tròn hai cổ chân và khớp gối."),
                    SimpleSectionItem("Đi bộ nhịp nhẹ", 1, "Vận động bước nhẹ làm quen nhịp đập tim.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chạy bộ tại chỗ nhịp độ vừa",
                        sets = null,
                        reps = "19 phút chạy liên tục",
                        durationSeconds = 1140,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng người, chân rộng bằng vai, hai tay gập 90 độ ngang hông.",
                        movementSteps = "1. Nhấc luân phiên đùi trái và đùi phải lên nhịp nhàng.\n2. Tiếp đất nhẹ nhàng bằng nửa bàn chân trước, đánh tay tự nhiên theo nhịp chân.\n3. Duy trì vận tốc chạy ổn định trong suốt 19 phút.",
                        breathing = "Hít vào bằng mũi 2 nhịp, thở ra bằng miệng 2 nhịp.",
                        commonMistakes = "Tiếp đất bằng gót chân gây dồn lực lên khớp gối, khom lưng về phía trước.",
                        modifications = "Giảm tốc độ thành đi bộ nâng cao đùi nếu thấy nhịp tim quá nhanh.",
                        caloriesEstimate = 176
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ bắp chân & đùi", 3, "Đứng ép gót chân sau thả lỏng bắp chân.")
                )
                val safety = "Lưu ý an toàn: Mang giày thể thao có độ êm tốt để bảo vệ khớp cổ chân và khớp gối."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Đạp xe thể thao", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ mông","Cơ bắp chân"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay gối & Hông", 2, "Xoay tròn hai đầu gối và xoay hông rộng."),
                    SimpleSectionItem("Đạp chậm nhịp nhẹ", 1, "Đạp xe không lực cản trong 1 phút làm nóng cơ đùi.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Đạp xe duy trì vận tốc",
                        sets = null,
                        reps = "24 phút đạp liên tục",
                        durationSeconds = 1440,
                        restSeconds = 30,
                        startingPosition = "Ngồi cân bằng trên yên xe, chỉnh chiều cao yên sao cho chân hơi chùng nhẹ khi bàn chân ở điểm thấp nhất.",
                        movementSteps = "1. Đặt nửa bàn chân trước lên bàn đạp và bắt đầu đạp xoay vòng tròn đều đặn.\n2. Giữ lưng thẳng tự nhiên, vai thả lỏng, hai tay nắm nhẹ ghi-đông.\n3. Đạp đều đặn vận tốc 18-22 km/h trong 24 phút.",
                        breathing = "Hít sâu đều đặn nhịp nhàng theo vòng đạp.",
                        commonMistakes = "Chỉnh yên xe quá thấp gây gập gối nhói đau, cong gù lưng khi đạp.",
                        modifications = "Giảm mức lực cản xe đạp xuống mức nhẹ nhất nếu mỏi đùi.",
                        caloriesEstimate = 200
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ đùi trước", 3, "Đứng kéo cổ chân áp sát mông giãn cơ đùi.")
                )
                val safety = "Lưu ý an toàn: Đảm bảo yên xe được chốt chắc chắn trước khi bắt đầu bài tập."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Jump Squat", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi","Cơ mông","Cơ bắp chân"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ chân gối", 2, "Xoay kĩ khớp cổ chân và gối."),
                    SimpleSectionItem("Squat nhẹ không bật", 2, "Thực hiện 10 nhịp Squat thường làm nóng đùi.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Jump Squat bật nhảy bộc phát",
                        sets = 12,
                        reps = "45 giây bật / 15 giây nghỉ",
                        durationSeconds = 720,
                        restSeconds = 15,
                        startingPosition = "Đứng thẳng, chân rộng bằng vai, mũi chân hướng nhẹ ra ngoài 15 độ.",
                        movementSteps = "1. Hạ mông ra sau đẩy hông về tư thế Squat đùi song song sàn.\n2. Dùng sức bộc phát đùi và mông bật nhảy mạnh lên không trung.\n3. Tiếp đất nhẹ nhàng từ mũi chân sang gót chân và ngay lập tức nhún người xuống Squat nhịp tiếp theo.",
                        breathing = "Hít vào khi hạ người xuống Squat, thở ra dứt khoát khi bật nhảy lên.",
                        commonMistakes = "Chụm hai đầu gối vào trong khi tiếp đất, dồn lực mạnh xuống gót chân gây chấn động cột sống.",
                        modifications = "Bản dễ hơn: Thực hiện Squat thường kiễng gót không bật nhảy khỏi sàn.",
                        caloriesEstimate = 210
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Ép đùi & Thả lỏng gối", 4, "Ép ngang hai chân thả lỏng hoàn toàn cơ đùi mông.")
                )
                val safety = "Lưu ý an toàn: Người bị chấn thương khớp gối hoặc dây chằng tuyệt đối không tập bài này."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Nhảy dây gia tăng", ignoreCase = true) -> {
                val musclesJson = """["Cơ bắp chân","Cơ vai","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ chân & Khớp vai", 2, "Xoay kĩ hai cổ chân và xoay hai khớp vai."),
                    SimpleSectionItem("Bật nhảy không dây", 1, "Bật nhảy nhịp nhàng tại chỗ làm quen tiết tấu.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Nhảy dây nhịp độ nhanh",
                        sets = 6,
                        reps = "60 giây nhảy / 30 giây nghỉ",
                        durationSeconds = 540,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng người, hai tay cầm hai đầu cán dây sát hông, hai chân chụm sát.",
                        movementSteps = "1. Dùng cổ tay xoay dây qua đầu.\n2. Bật nhảy nhẹ khỏi sàn vừa đủ để dây qua dưới chân (khoảng 2-3cm).\n3. Tiếp đất bằng nửa bàn chân trước nhịp nhàng.",
                        breathing = "Hít thở đều đặn theo nhịp bật nhảy.",
                        commonMistakes = "Vung cả cánh tay thay vì dùng cổ tay xoay dây, bật nhảy quá cao gây tốn sức.",
                        modifications = "Bản dễ hơn: Nhảy dây nhịp đôi (bật 2 nhịp cho 1 vòng dây).",
                        caloriesEstimate = 180
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Kéo giãn bắp chân", 3, "Đứng tựa tường kéo dãn bắp chân sau.")
                )
                val safety = "Lưu ý an toàn: Chọn thảm tập hoặc sàn gỗ có độ đàn hồi tốt khi nhảy dây."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Đi bộ nhanh", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi","Cơ bắp chân","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ chân & Hông", 2, "Xoay nhẹ cổ chân và khớp hông."),
                    SimpleSectionItem("Đi bộ thong thả", 1, "Bước đi thong thả 1 phút làm quen bài tập.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Đi bộ tốc độ nhanh",
                        sets = null,
                        reps = "24 phút đi liên tục",
                        durationSeconds = 1440,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng người, ngực mở rộng, hai tay gập nhẹ đánh theo nhịp bước.",
                        movementSteps = "1. Bước chân tiến về phía trước với tốc độ nhanh (khoảng 5-6 km/h).\n2. Tiếp đất bằng gót chân và miết mượt sang mũi chân.\n3. Đánh tay nhịp nhàng cùng nhịp bước chân.",
                        breathing = "Hít thở sâu tự nhiên theo từng bước đi.",
                        commonMistakes = "Bước chân quá dài gây căng cơ đùi sau, gù lưng cúi đầu.",
                        modifications = "Giảm tốc độ đi bộ vừa phải nếu thấy nhanh mệt.",
                        caloriesEstimate = 120
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ toàn thân", 3, "Đi chậm lại và hít thở sâu thả lỏng tay chân.")
                )
                val safety = "Lưu ý an toàn: Thù hợp với mọi lứa tuổi và người mới bắt đầu luyện tập."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Yoga thư giãn", ignoreCase = true) -> {
                val musclesJson = """["Cơ toàn thân","Cơ cột sống","Linh hoạt"]"""
                val warmup = listOf(
                    SimpleSectionItem("Hít thở bụng Yoga", 2, "Nằm ngửa hít thở sâu bằng bụng thả lỏng tâm trí."),
                    SimpleSectionItem("Xoay vai & Cổ nhẹ", 1, "Khởi động nhẹ cổ và vai.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chuỗi Yoga thư giãn cột sống",
                        sets = null,
                        reps = "14 phút duỗi cơ",
                        durationSeconds = 840,
                        restSeconds = 30,
                        startingPosition = "Giữ tư thế ngồi khoanh chân hoặc nằm ngửa thư giãn trên thảm Yoga.",
                        movementSteps = "1. Thực hiện chuỗi tư thế Chào mặt trời nhẹ nhàng.\n2. Chuyển sang tư thế Chó úp mặt duỗi dài cột sống.\n3. Kết thúc bằng tư thế Em bé thả lỏng hoàn toàn.",
                        breathing = "Hít vào sâu bằng mũi nở cơ bụng, thở ra chậm rãi kéo dài qua mũi.",
                        commonMistakes = "Gồng căng cơ khi giữ thế, nín thở.",
                        modifications = "Sử dụng gạch Yoga kê dưới mông nếu cơ đùi sau quá căng.",
                        caloriesEstimate = 70
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Tư thế Xác chết (Savasana)", 3, "Nằm ngửa nhắm mắt thả lỏng toàn bộ các cơ trên cơ thể.")
                )
                val safety = "Lưu ý an toàn: Lắng nghe cơ thể, tuyệt đối không gượng ép kéo giãn quá ngưỡng đau."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Aerobic sôi động", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi","Cơ mông","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Nhảy bước nhỏ theo nhạc", 2, "Bật nhún hai chân nhịp nhàng theo điệu nhạc."),
                    SimpleSectionItem("Xoay hông & Tay", 1, "Mở rộng hai tay lắc hông làm nóng người.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Tổ hợp Aerobic sôi động",
                        sets = null,
                        reps = "19 phút nhảy liên tục",
                        durationSeconds = 1140,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng người, hai chân rộng bằng vai, nét mặt tươi vui theo nhạc.",
                        movementSteps = "1. Thực hiện các bước nhảy Aerobic cơ bản kết hợp đánh tay.\n2. Di chuyển linh hoạt hai bên tả hữu theo điệu nhạc sôi động.\n3. Giữ tinh thần hào hứng và nhịp tim ổn định.",
                        breathing = "Hít thở đều đặn theo nhịp bài hát.",
                        commonMistakes = "Căng cứng cơ vai, nhảy quá nhanh mất kiểm soát tư thế.",
                        modifications = "Giảm biên độ động tác tay chân nếu theo không kịp nhạc.",
                        caloriesEstimate = 168
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng nhịp thở", 3, "Đi bộ chậm tại chỗ vẩy nhẹ tay chân.")
                )
                val safety = "Lưu ý an toàn: Tập luyện trên bề mặt phẳng không trơn trượt."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            else -> null
        }
    }
}
