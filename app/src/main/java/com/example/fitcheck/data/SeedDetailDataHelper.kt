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
            // ---- BATCH 1 ----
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
                    IngredientItem("Hành lá", 20.0, "g", IngredientCalorieTable.calculateCalories("Hành lá", 20.0)),
                    IngredientItem("Chanh tươi", 10.0, "g", IngredientCalorieTable.calculateCalories("Chanh tươi", 10.0)),
                    IngredientItem("Tiêu đen", 2.0, "g", IngredientCalorieTable.calculateCalories("Tiêu đen", 2.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chần bánh phở tươi", "Đun sôi nồi nước dùng nóng hổi, cho 150g bánh phở tươi vào chần nhanh trong 15 giây rồi vớt ra tô sứ khô ráo.", 3),
                    RecipeStepItem(2, "Thái mỏng thịt bò tái", "Dùng dao sắc thái 90g thịt bò tái thành từng lát mỏng ngang thớ để thịt mềm ngọt không bị nhảy dai khi chan nước.", 5),
                    RecipeStepItem(3, "Chan nước dùng sôi sùng sục", "Đun nước dùng bắp bò sôi bùng lên, xếp thịt bò tái và 20g hành lá chẻ lên bát phở rồi chan nước dùng sôi sùng sục vào.", 12),
                    RecipeStepItem(4, "Nêm vắt chanh tiêu", "Vắt thêm 10g chanh tươi, rắc 2g tiêu đen xay thơm phức và thưởng thức bát phở bò nóng hổi tròn vị.", 5)
                )
                val tip = "Nước dùng phở phải thật sôi khi chan để thịt bò vừa tái chín mềm ngọt lịm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm tấm sườn", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm tấm", 160.0, "g", IngredientCalorieTable.calculateCalories("Cơm tấm", 160.0)),
                    IngredientItem("Sườn nướng", 110.0, "g", IngredientCalorieTable.calculateCalories("Sườn nướng", 110.0)),
                    IngredientItem("Dưa leo", 50.0, "g", IngredientCalorieTable.calculateCalories("Dưa leo", 50.0)),
                    IngredientItem("Mỡ hành", 10.0, "g", IngredientCalorieTable.calculateCalories("Mỡ hành", 10.0)),
                    IngredientItem("Nước mắm chua ngọt", 15.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 15.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp sườn nướng mật ong", "Đập dập miếng sườn cốt lết 110g, ướp với sả bằm, tỏi, nước mắm chua ngọt, mật ong và ít mỡ hành trong 30 phút.", 15),
                    RecipeStepItem(2, "Nướng sườn chín vàng", "Đặt sườn lên bếp nướng vỉ nướng lửa vừa, lật trở đều 2 mặt đến khi sườn nướng chín vàng sém cạnh dậy mùi thơm.", 12),
                    RecipeStepItem(3, "Đơm cơm tấm mỡ hành", "Xới 160g cơm tấm nóng ra đĩa, đặt miếng sườn nướng lên trên, rưới mỡ hành phi thơm cùng dưa leo xắt lát.", 3)
                )
                val tip = "Thêm chút mật ong khi ướp giúp miếng sườn nướng có màu cánh gián bắt mắt và thịt không bị khô."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Ức gà luộc cuốn", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Ức gà", 180.0, "g", IngredientCalorieTable.calculateCalories("Ức gà", 180.0)),
                    IngredientItem("Bún tươi", 100.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 100.0)),
                    IngredientItem("Rau sống", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 100.0)),
                    IngredientItem("Nước mắm gừng", 15.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm gừng", 15.0)),
                    IngredientItem("Gừng tươi", 10.0, "g", IngredientCalorieTable.calculateCalories("Gừng tươi", 10.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc ức gà gừng tươi", "Rửa sạch 180g ức gà với chút muối, thả vào nồi nước luộc có vài lát gừng tươi đập dập luộc nhỏ lửa 12 phút.", 12),
                    RecipeStepItem(2, "Xé phay ức gà ngâm đá", "Vớt ức gà ra ngâm vào bát nước đá lạnh 3 phút cho thịt giòn, sau đó xé phay ức gà thành sợi dài vừa ăn.", 5),
                    RecipeStepItem(3, "Bày đĩa bún gừng cuốn", "Xếp ức gà xé lên đĩa cùng 100g bún tươi, 100g rau sống xà lách dưa leo tươi mát và chấm cùng nước mắm gừng tỏi ớt.", 3)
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
                    RecipeStepItem(1, "Băm thịt nướng tẩm ướp", "Băm 130g thịt nạc và ba chỉ nướng, viên thành chả nướng bẹt rồi ướp hành tím bằm, mắm và nước mắm chua ngọt.", 15),
                    RecipeStepItem(2, "Nướng chả sém than", "Kẹp chả nướng vào vỉ nướng trên bếp than cho vàng rộm 2 mặt chả miếng và chả viên thơm nức.", 8),
                    RecipeStepItem(3, "Pha nước mắm chua ngọt củ cải", "Pha 20g nước mắm chua ngọt ấm với tỏi ớt băm và đồ chua củ cải bào giòn mặn ngọt hài hòa ăn kèm 180g bún tươi rau sống.", 2)
                )
                val tip = "Nước mắm bún chả nên giữ độ ấm vừa phải để dậy hương thơm của thịt nướng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cháo yến mạch", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Yến mạch", 40.0, "g", IngredientCalorieTable.calculateCalories("Yến mạch", 40.0)),
                    IngredientItem("Thịt heo bằm", 90.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 90.0)),
                    IngredientItem("Hành lá", 15.0, "g", IngredientCalorieTable.calculateCalories("Hành lá", 15.0)),
                    IngredientItem("Tiêu đen", 2.0, "g", IngredientCalorieTable.calculateCalories("Tiêu đen", 2.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Xào săn thịt heo bằm", "Cho 90g thịt heo bằm vào nồi phi thơm cùng hành tím và chút gia vị nhạt đun xào săn thịt.", 3),
                    RecipeStepItem(2, "Nấu cháo yến mạch dẻo", "Trút 300ml nước đun sôi vào nồi, thả 40g yến mạch cán mỏng vào đun sôi nhỏ lửa 5 phút cho cháo yến mạch nở bung dẻo.", 5),
                    RecipeStepItem(3, "Múc cháo rắc hành tiêu", "Múc cháo yến mạch nóng ra bát, rắc 15g hành lá thái nhỏ và chút tiêu đen xay thơm phức lên trên.", 2)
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
                    RecipeStepItem(1, "Sơ chế bơ sáp chuối chín", "Nạo lấy thịt 120g quả bơ sáp chín ngậy và bóc vỏ 100g chuối chín thơm cắt khoanh tròn vừa ăn.", 2),
                    RecipeStepItem(2, "Xay sinh tố mịn sánh", "Cho quả bơ sáp, chuối chín, 22g bơ đậu phộng và 100ml sữa tươi không đường vào cối xay sinh tố xay nhuyễn 45 giây.", 2),
                    RecipeStepItem(3, "Rót ra ly thưởng thức", "Rót sinh tố bơ đậu phộng dẻo quánh thơm ngon ra ly cao và thưởng thức ngay năng lượng dồi dào.", 1)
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
                    RecipeStepItem(1, "Áp chảo cá hồi giòn da", "Thấm khô 170g cá hồi phi lê, ướp chút muối tiêu. Áp chảo mặt da 5 phút đến khi giòn rụm rồi lật mặt thịt áp chảo 3 phút.", 8),
                    RecipeStepItem(2, "Làm sốt bơ lạt chanh", "Đun chảy 10g bơ lạt trong chảo, vắt 1 muỗng nước cốt chanh vào khuấy tan tạo sốt bơ chanh thơm ngậy.", 7),
                    RecipeStepItem(3, "Luộc khoai tây nghiền bày đĩa", "Luộc chín 170g khoai tây nghiền mịn làm nền ăn kèm phi lê cá hồi áp chảo thơm rưới sốt bơ chanh.", 10)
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
                    RecipeStepItem(1, "Sơ chế thịt bò thăn", "Dùng khăn thấm khô 220g thịt bò thăn dày 2.5cm, rắc muối biển và tiêu hạt giã dập lên 2 mặt thịt bò.", 5),
                    RecipeStepItem(2, "Chiên khoai tây giòn rụm", "Cắt 220g khoai tây thành thanh dài, chiên ngập dầu lửa vừa trong 12 phút đến khi chín vàng rụm rồi vớt ra ráo dầu.", 12),
                    RecipeStepItem(3, "Ap chảo bò bít tết bơ lạt", "Đun chảo gang thật nóng, áp chảo thịt bò thăn 3 phút mỗi mặt cùng 35g bơ lạt và tỏi đập dập thơm lừng.", 8),
                    RecipeStepItem(4, "Nghỉ thịt bò & Bày đĩa", "Để thịt bò bít tết nghỉ trên thớt 5 phút trước khi cắt để nước ngọt thịt không bị chảy tràn ra ngoài.", 5)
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
                    RecipeStepItem(1, "Ướp & Nướng ức gà bơ", "Ức gà 170g ướp bơ lạt tiêu muối, áp chảo hoặc nướng nồi chiên không dầu 160 độ C trong 12 phút.", 12),
                    RecipeStepItem(2, "Rửa xà lách dưa leo", "Rửa sạch 100g xà lách tươi mát và 50g dưa leo xắt miếng dầy vừa ăn.", 5),
                    RecipeStepItem(3, "Thái ức gà nướng trộn salad", "Thái ức gà nướng thành lát mỏng, xếp lên tô xà lách dưa leo và rưới sốt bơ chanh dầu olive thơm mát.", 3)
                )
                val tip = "Rửa rau xà lách bằng nước đá giúp rau giòn ngọt và giữ nguyên độ tươi lâu hơn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 2 ----
            name.contains("Bánh mì đen trứng ốp la", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh mì đen", 80.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì đen", 80.0)),
                    IngredientItem("Trứng gà", 50.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 50.0)),
                    IngredientItem("Bơ lạt", 3.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 3.0)),
                    IngredientItem("Xà lách", 10.0, "g", IngredientCalorieTable.calculateCalories("Xà lách", 10.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nướng bánh mì đen giòn", "Đặt 2 lát bánh mì đen 80g vào máy nướng bánh mì nướng 2 phút cho giòn rụm thơm phức.", 2),
                    RecipeStepItem(2, "Ốp la trứng gà bơ lạt", "Đun chảy 3g bơ lạt trên chảo chống dính, đập 1 quả trứng gà 50g vào chiên ốp la lòng đào trong 3 phút.", 3),
                    RecipeStepItem(3, "Kẹp xà lách & Bánh mì", "Đặt lá xà lách tươi lên lát bánh mì đen nướng, đặt trứng gà ốp la lên trên và rắc chút tiêu đen xay.", 3)
                )
                val tip = "Dùng bơ lạt thay dầu ăn giúp trứng ốp la ngậy thơm hơn mà không bị gắt mỡ."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Khoai lang luộc & sữa", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Khoai lang", 180.0, "g", IngredientCalorieTable.calculateCalories("Khoai lang", 180.0)),
                    IngredientItem("Sữa tươi không đường", 250.0, "ml", IngredientCalorieTable.calculateCalories("Sữa tươi không đường", 250.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Rửa sạch khoai lang mật", "Rửa sạch bụi đất trên vỏ 180g khoai lang mật tươi, cắt bỏ hai đầu củ khoai.", 3),
                    RecipeStepItem(2, "Luộc khoai lang chín dẻo", "Cho khoai lang vào nồi luộc ngập nước với chút muối trong 10 phút tới khi xiên đũa qua dễ dàng.", 10),
                    RecipeStepItem(3, "Thưởng thức cùng sữa tươi", "Bóc vỏ khoai lang luộc dùng khi còn ấm bùi ăn kèm 250ml sữa tươi không đường mát lành.", 2)
                )
                val tip = "Hấp hoặc luộc khoai lang nguyên vỏ giúp giữ trọn vị ngọt tự nhiên và chất xơ."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Súp gà xé nấm tuyết", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Ức gà xé", 120.0, "g", IngredientCalorieTable.calculateCalories("Ức gà xé", 120.0)),
                    IngredientItem("Trứng gà", 50.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 50.0)),
                    IngredientItem("Bột năng", 8.0, "g", IngredientCalorieTable.calculateCalories("Bột năng", 8.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế nấm tuyết gà xé", "Luộc chín 120g ức gà xé sợi nhỏ. Ngâm nấm tuyết nở mềm rồi cắt bỏ chân nấm thái nhỏ.", 8),
                    RecipeStepItem(2, "Nấu nước súp gà xé", "Đun sôi 400ml nước dùng gà, trút nấm tuyết và thịt ức gà xé vào đun nhỏ lửa 8 phút.", 8),
                    RecipeStepItem(3, "Hòa bột năng tạo vân trứng", "Hòa 8g bột năng tạo độ sánh rồi hạ lòng trắng trứng gà vào khuấy nhẹ tạo vân súp đẹp mắt.", 4)
                )
                val tip = "Khuấy nước súp theo một chiều cố định khi trút trứng để tạo vân súp mảnh mượt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún gạo lứt mọc", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 120.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 120.0)),
                    IngredientItem("Thịt heo bằm", 100.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 100.0)),
                    IngredientItem("Hành lá", 20.0, "g", IngredientCalorieTable.calculateCalories("Hành lá", 20.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Viên mọc thịt heo bằm", "Trộn 100g thịt heo bằm nạc với mộc nhĩ băm nhỏ, viên thành từng viên mọc tròn bón.", 5),
                    RecipeStepItem(2, "Thả mọc nấu nước lèo bún", "Đun sôi 400ml nước dùng thanh, thả các viên mọc vào đun đun nhỏ lửa 8 phút đến khi mọc nổi lên mặt.", 8),
                    RecipeStepItem(3, "Chần bún gạo lứt bày tô", "Chần 120g bún gạo lứt qua nước sôi trút vào tô, chan nước lèo mọc và rắc 20g hành lá thái nhỏ.", 2)
                )
                val tip = "Vo viên mọc nạc cùng ít gia vị tiêu xanh giúp nước bún trong ngọt thanh tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sinh tố yến mạch chuối", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Yến mạch", 35.0, "g", IngredientCalorieTable.calculateCalories("Yến mạch", 35.0)),
                    IngredientItem("Chuối chín", 90.0, "g", IngredientCalorieTable.calculateCalories("Chuối chín", 90.0)),
                    IngredientItem("Sữa tươi không đường", 80.0, "ml", IngredientCalorieTable.calculateCalories("Sữa tươi không đường", 80.0)),
                    IngredientItem("Vừng rang", 2.0, "g", IngredientCalorieTable.calculateCalories("Vừng rang", 2.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ngâm mềm hạt yến mạch", "Cho 35g yến mạch vào ngâm với 50ml nước ấm 3 phút cho hạt yến mạch nở dẻo mềm.", 3),
                    RecipeStepItem(2, "Xay sinh tố chuối chín", "Cho yến mạch đã ngâm, 90g chuối chín và 80ml sữa tươi không đường vào cối xay mịn 40 giây.", 1),
                    RecipeStepItem(3, "Rắc vừng rang thưởng thức", "Rót ra ly, rắc 2g vừng rang thơm bùi lên mặt sinh tố yến mạch chuối.", 1)
                )
                val tip = "Ngâm yến mạch trước khi xay giúp thức uống mịn mượt không bị lợn cợn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh mì pate chả lụa", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh mì", 100.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì", 100.0)),
                    IngredientItem("Chả lụa", 60.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 60.0)),
                    IngredientItem("Thịt ba chỉ", 12.0, "g", IngredientCalorieTable.calculateCalories("Thịt ba chỉ", 12.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nướng giòn vỏ bánh mì", "Cho ổ bánh mì 100g vào lò nướng 2 phút cho vỏ giòn rụm thơm phức.", 2),
                    RecipeStepItem(2, "Phết pate thịt ba chỉ", "Xẻ dọc thân bánh mì, phết 12g pate béo ngậy đều hai bên ruột bánh mì.", 3),
                    RecipeStepItem(3, "Kẹp chả lụa dưa leo", "Xếp 60g chả lụa cắt lát mỏng, dưa leo xắt dầy và chút ngò rí vào giữa ổ bánh mì giòn.", 5)
                )
                val tip = "Nướng lại bánh mì ngay trước khi ăn giúp giữ được độ giòn rụm hoàn hảo."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Hủ tiếu Nam Vang", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 180.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 180.0)),
                    IngredientItem("Thịt heo bằm", 80.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 80.0)),
                    IngredientItem("Tôm tươi", 60.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 60.0)),
                    IngredientItem("Trứng gà", 30.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 30.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chần hủ tiếu luộc tôm", "Chần 180g hủ tiếu dai qua nước sôi rồi trút ra bát. Luộc chín 60g tôm tươi bóc vỏ và 30g trứng gà cút.", 5),
                    RecipeStepItem(2, "Xào săn thịt heo bằm", "Xào săn 80g thịt heo bằm trên chảo với hành tỏi phi thơm và chút xốt mặn ngọt.", 5),
                    RecipeStepItem(3, "Trộn hủ tiếu Nam Vang khô", "Rưới nước sốt mặn ngọt vào 180g hủ tiếu trộn đều, xếp tôm tươi luộc, trứng cút và thịt heo bằm xào lên trên.", 10)
                )
                val tip = "Trộn ít dầu tỏi phi vào hủ tiếu ngay sau khi chần giúp sợi hủ tiếu không bị tơi dính."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún bò Huế chay", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 180.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 180.0)),
                    IngredientItem("Chả chay nấm", 50.0, "g", IngredientCalorieTable.calculateCalories("Chả chay nấm", 50.0)),
                    IngredientItem("Đậu hũ non", 120.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ non", 120.0)),
                    IngredientItem("Rau sống", 200.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 200.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nấu nước lèo sả thơm", "Đun sôi nước dùng củ quả ngọt mát cùng sả đập dập và màu dầu hạt điều lên màu bún bò thơm nức.", 10),
                    RecipeStepItem(2, "Rán vàng chả chay đậu hũ", "Cắt 120g đậu hũ non miếng chiên vàng giòn hai mặt cùng 50g chả chay nấm rồi thả vào nồi nước lèo sả.", 7),
                    RecipeStepItem(3, "Bày tô bún bò Huế chay", "Chần 180g bún tươi to trút ra tô, chan nước lèo nóng hổi và ăn kèm 200g bắp chuối bào rau sống thơm mát.", 3)
                )
                val tip = "Phi sả bằm cùng màu dầu điều giúp nước dùng bún bò Huế thơm đậm đà đúng vị."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh cuốn nóng thịt bằm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh phở", 160.0, "g", IngredientCalorieTable.calculateCalories("Bánh phở", 160.0)),
                    IngredientItem("Thịt heo bằm", 80.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 80.0)),
                    IngredientItem("Mỡ hành", 5.0, "g", IngredientCalorieTable.calculateCalories("Mỡ hành", 5.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Xào nhân thịt mộc nhĩ", "Xào chín 80g thịt heo bằm cùng mộc nhĩ băm nhỏ và ít tiêu hạt đậm đà.", 5),
                    RecipeStepItem(2, "Tráng lá bánh cuốn mỏng", "Cuốn nhân thịt heo bằm vào lá bánh cuốn mỏng mềm mịn rồi xếp lên đĩa ấm.", 7),
                    RecipeStepItem(3, "Rắc hành phi & Chấm mắm", "Rắc hành phi vàng giòn lên bánh cuốn, rưới 5g mỡ hành thơm ngậy và chấm nước mắm chua ngọt nhẹ vị.", 3)
                )
                val tip = "Ăn bánh cuốn khi còn nóng mượt kèm dưa leo chả lụa giúp bữa sáng trọn vị."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Xôi gấc xé gà", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm tấm", 180.0, "g", IngredientCalorieTable.calculateCalories("Cơm tấm", 180.0)),
                    IngredientItem("Thịt gà ta", 100.0, "g", IngredientCalorieTable.calculateCalories("Thịt gà ta", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Đồ xôi gấc dẻo thơm", "Hấp 180g nếp gấc chín tới thơm mùi rượu trắng dẻo hạt xôi màu đỏ tươi.", 12),
                    RecipeStepItem(2, "Luộc & Xé phay gà ta", "Luộc chín 100g đùi gà ta xé sợi vừa ăn trộn với ít hành tây và rau răm.", 6),
                    RecipeStepItem(3, "Đơm xôi gấc bày đĩa", "Đơm xôi gấc dẻo thơm ra đĩa, xếp gà ta xé phay lên trên ăn cùng dưa leo xắt lát.", 2)
                )
                val tip = "Trộn ít mỡ gà vào xôi gấc sau khi hấp giúp hạt xôi bóng bẩy dẻo thơm lâu."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 3 ----
            name.contains("Bánh bao nguyên cám", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Vỏ bột nguyên cám", 75.0, "g", IngredientCalorieTable.calculateCalories("Vỏ bột nguyên cám", 75.0)),
                    IngredientItem("Ức gà bằm", 60.0, "g", IngredientCalorieTable.calculateCalories("Ức gà", 60.0)),
                    IngredientItem("Rau sống", 66.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 66.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Trộn nhân ức gà mộc nhĩ", "Băm nhỏ 60g ức gà kết hợp mộc nhĩ bào sợi, nêm xíu mắm tiêu trộn đều làm nhân.", 5),
                    RecipeStepItem(2, "Nặn vỏ bột nguyên cám", "Cán mỏng 75g vỏ bột nguyên cám, cho nhân ức gà vào giữa nặn tạo hình bánh bao nhỏ.", 5),
                    RecipeStepItem(3, "Hấp bánh bao chín nở", "Xếp bánh bao vào xửng hấp cách thủy trong 15 phút lửa vừa cho vỏ bánh nguyên cám chín dẻo.", 15)
                )
                val tip = "Hấp bánh bao bằng khăn xô đậy vung giúp nước không nhỏ xuống làm nhão mặt bánh."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Súp bí đỏ đậu hũ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Khoai tây", 150.0, "g", IngredientCalorieTable.calculateCalories("Khoai tây", 150.0)),
                    IngredientItem("Đậu hũ non", 120.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ non", 120.0)),
                    IngredientItem("Bột năng", 8.0, "g", IngredientCalorieTable.calculateCalories("Bột năng", 8.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế bí đỏ & Đậu hũ", "Gọt vỏ 150g bí đỏ xắt khối nhỏ, 120g đậu hũ non cắt quân cờ dầy vừa ăn.", 4),
                    RecipeStepItem(2, "Ninh bí đỏ nhuyễn mịn", "Ninh bí đỏ với 350ml nước dùng trong 10 phút cho chín mềm rồi tán nhuyễn mịn.", 10),
                    RecipeStepItem(3, "Thả đậu hũ & Hoàn thiện", "Cho đậu hũ non vào nồi súp bí đỏ, hòa 8g bột năng tạo độ sánh mịn đun nhỏ lửa 3 phút.", 3)
                )
                val tip = "Tán nhuyễn bí đỏ ngay khi còn nóng giúp súp sánh mịn tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh cuốn chay", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh phở", 140.0, "g", IngredientCalorieTable.calculateCalories("Bánh phở", 140.0)),
                    IngredientItem("Đậu hũ non", 80.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ non", 80.0)),
                    IngredientItem("Rau sống", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 100.0)),
                    IngredientItem("Nước mắm chua ngọt", 15.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 15.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế nấm mộc nhĩ củ sắn", "Xào chín củ sắn xắt hạt lựu cùng mộc nhĩ nấm mèo và 80g đậu hũ băm đậm đà.", 6),
                    RecipeStepItem(2, "Cuốn bánh & Xếp đĩa", "Tráng dải nhân chay lên 140g lá bánh cuốn mềm mịn rồi cuộn tròn xếp đĩa.", 6),
                    RecipeStepItem(3, "Pha mắm chay & Dùng kèm", "Pha 15g nước mắm chay chua ngọt nhẹ vị chấm cùng bánh cuốn chay nóng mượt.", 3)
                )
                val tip = "Xào củ sắn ráo nước giúp nhân bánh cuốn chay giòn ngọt không bị nhão."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cháo hạt kê", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Yến mạch", 40.0, "g", IngredientCalorieTable.calculateCalories("Yến mạch", 40.0)),
                    IngredientItem("Thịt heo bằm", 65.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 65.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh hạt kê dẻo nở", "Vo sạch 40g hạt kê, ninh với 350ml nước đun sôi nhỏ lửa trong 18 phút cho nở bùi dẻo.", 18),
                    RecipeStepItem(2, "Xào thịt heo nạc bằm", "Phi thơm hành hoa xào chín 65g thịt heo bằm nạc với chút mắm nhạt.", 4),
                    RecipeStepItem(3, "Trộn cháo kê & Thưởng thức", "Trút thịt bằm xào vào nồi cháo kê đun sôi nhẹ 3 phút rồi múc ra bát rắc tiêu.", 3)
                )
                val tip = "Ninh hạt kê nhỏ lửa khuấy đều tay tránh để cháo kê bén đáy nồi."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bắp luộc & trứng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm tấm", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm tấm", 120.0)),
                    IngredientItem("Trứng gà", 50.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 50.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc bắp nếp giòn dẻo", "Luộc 1 trái bắp nếp tươi 120g trong nước sôi 12 phút tới khi hạt bắp căng bóng dẻo ngọt.", 12),
                    RecipeStepItem(2, "Luộc trứng gà lòng đào", "Luộc 1 quả trứng gà 50g trong 6 phút rồi vớt ra ngâm nước lạnh bóc vỏ.", 6),
                    RecipeStepItem(3, "Thưởng thức bữa sáng", "Dùng bắp nếp luộc dẻo thơm kèm trứng gà luộc giàu đạm thanh nhẹ.", 2)
                )
                val tip = "Luộc bắp nguyên vỏ lụa giúp giữ nguyên độ ngọt thanh mọng nước của hạt bắp."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Hủ tiếu mọc sườn", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 180.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 180.0)),
                    IngredientItem("Sườn heo", 80.0, "g", IngredientCalorieTable.calculateCalories("Sườn heo", 80.0)),
                    IngredientItem("Thịt heo bằm", 30.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 30.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh sườn non trong nước dùng", "Ninh 80g sườn non heo róc xương trong 15 phút cho nước dùng ngọt lèo.", 15),
                    RecipeStepItem(2, "Thả mọc nạc & Chần hủ tiếu", "Viên 30g thịt heo bằm làm mọc thả vào nước lèo. Chần 180g hủ tiếu trút tô.", 8),
                    RecipeStepItem(3, "Múc nước lèo sườn non", "Chan nước lèo nóng hổi cùng sườn non mềm và mọc nạc lên tô hủ tiếu thơm lừng.", 2)
                )
                val tip = "Hớt bọt liên tục khi ninh sườn giúp nước hủ tiếu trong ngọt đượm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh mì ốp la xúc xích", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh mì", 100.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì", 100.0)),
                    IngredientItem("Trứng gà", 50.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 50.0)),
                    IngredientItem("Chả lụa", 40.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 40.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nướng giòn 1 ổ bánh mì", "Cho ổ bánh mì 100g vào lò nướng 2 phút cho vỏ bánh mì nướng giòn rụm.", 2),
                    RecipeStepItem(2, "Chiên trứng ốp la & Xúc xích", "Chiên 1 quả trứng gà 50g ốp la cùng 40g xúc xích nạc khía hoa sém giòn.", 5),
                    RecipeStepItem(3, "Kẹp bánh mì & Rưới tương", "Kẹp trứng ốp la xúc xích vào bánh mì giòn rụm rưới chút tương ớt tỏi.", 3)
                )
                val tip = "Khía nhẹ đường chéo trên xúc xích trước khi chiên giúp xúc xích chín đều giòn sém."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cháo lòng heo", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm tấm", 150.0, "g", IngredientCalorieTable.calculateCalories("Cơm tấm", 150.0)),
                    IngredientItem("Thịt heo nạc", 150.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo nạc", 150.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nấu cháo gạo huyết sánh", "Ninh 150g gạo nấu cháo nhừ sánh thơm mùi huyết luộc đun nhỏ lửa 18 phút.", 18),
                    RecipeStepItem(2, "Sơ chế luộc tim gan dồi", "Luộc chín 150g tim gan lòng heo sạch với gừng tươi rồi thái lát mỏng vừa ăn.", 10),
                    RecipeStepItem(3, "Múc cháo lòng & Rắc tiêu", "Múc cháo nóng ra tô, xếp tim gan dồi heo lên trên rắc hành lá tiêu xay nóng đậm đà.", 2)
                )
                val tip = "Luộc lòng heo kèm gừng đập dập và dấm giúp lòng trắng giòn không bị hôi."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Miến lươn giòn", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 180.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 180.0)),
                    IngredientItem("Cá lóc", 170.0, "g", IngredientCalorieTable.calculateCalories("Cá lóc", 170.0)),
                    IngredientItem("Bơ lạt", 1.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 1.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chiên lươn giòn rụm", "Chiên 170g lươn đã làm sạch tẩm bột trong chảo dầu nóng đến khi giòn rụm vàng thơm.", 10),
                    RecipeStepItem(2, "Nấu nước lèo miến lươn", "Ninh xương lươn đun sôi nước lèo thanh ngọt với hành khô nướng thơm.", 8),
                    RecipeStepItem(3, "Chần miến & Bày đĩa", "Chần 180g miến dong trút tô, chan nước lèo và xếp lươn chiên giòn lên trên cùng rau răm.", 2)
                )
                val tip = "Thả lươn chiên giòn vào tô miến ngay trước khi ăn để lươn giữ độ giòn rụm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh mì chả cá", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh mì", 100.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì", 100.0)),
                    IngredientItem("Chả nướng", 55.0, "g", IngredientCalorieTable.calculateCalories("Chả nướng", 55.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chiên nóng chả cá Nha Trang", "Chiên sơ 55g chả cá Nha Trang thái sợi dài trên chảo nóng cho dậy mùi thơm phức.", 4),
                    RecipeStepItem(2, "Kẹp bánh mì chả cá", "Mổ dọc ổ bánh mì 100g nướng giòn, kẹp chả cá chiên, dưa leo xắt dầy và rau ngò rí.", 4),
                    RecipeStepItem(3, "Rưới nước mắm tỏi ớt", "Rưới chút nước mắm chua ngọt tỏi ớt mặn mòi vào ruột bánh mì chả cá và dùng nóng.", 2)
                )
                val tip = "Ăn bánh mì chả cá kèm chút rau răm thái nhỏ đúng chuẩn hương vị Nha Trang."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 4 ----
            name.contains("Ngũ cốc hạt & sữa chua", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Yến mạch", 35.0, "g", IngredientCalorieTable.calculateCalories("Yến mạch", 35.0)),
                    IngredientItem("Sữa tươi không đường", 150.0, "g", IngredientCalorieTable.calculateCalories("Sữa tươi không đường", 150.0)),
                    IngredientItem("Hạt hạnh nhân", 6.0, "g", IngredientCalorieTable.calculateCalories("Hạt hạnh nhân", 6.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Đơm ngũ cốc yến mạch", "Múc 35g yến mạch nướng giòn rụm ra bát thủy tinh sạch.", 1),
                    RecipeStepItem(2, "Rưới sữa chua không đường", "Rưới 150g sữa chua không đường mát lành phủ đều lên lớp ngũ cốc.", 1),
                    RecipeStepItem(3, "Rắc hạt hạnh nhân bùi", "Rắc 6g hạt hạnh nhân lát mỏng lên trên và thưởng thức ngay bữa sáng giòn ngon.", 1)
                )
                val tip = "Thêm vài quả dâu tây tươi giúp tô ngũ cốc sữa chua đậm vị chua ngọt dồi dào vitamin."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm gạo lứt tôm hấp", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm gạo lứt", 140.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 140.0)),
                    IngredientItem("Tôm tươi", 150.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 150.0)),
                    IngredientItem("Bông cải xanh", 150.0, "g", IngredientCalorieTable.calculateCalories("Bông cải xanh", 150.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế tôm tươi & Bông cải", "Rửa sạch bóc vỏ 150g tôm tươi rút chỉ lưng. Bông cải xanh 150g cắt miếng vừa ăn.", 8),
                    RecipeStepItem(2, "Hấp tôm & Bông cải xanh", "Xếp tôm tươi và bông cải xanh vào xửng hấp cách thủy trong 12 phút lửa vừa cho ngọt giòn.", 12),
                    RecipeStepItem(3, "Bày dĩa cơm gạo lứt", "Đơm 140g cơm gạo lứt dẻo ra đĩa cùng tôm hấp ngọt và bông cải xanh giòn ngon.", 5)
                )
                val tip = "Hấp tôm vừa chín tới giữ trọn độ mọng ngọt và màu đỏ hồng hấp dẫn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún lứt trộn ức gà", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 140.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 140.0)),
                    IngredientItem("Ức gà xé", 120.0, "g", IngredientCalorieTable.calculateCalories("Ức gà xé", 120.0)),
                    IngredientItem("Rau sống", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 100.0)),
                    IngredientItem("Nước mắm chua ngọt", 35.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 35.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc xé phay ức gà", "Luộc chín 120g ức gà với gừng tươi rồi ngâm nước đá xé sợi nhỏ.", 10),
                    RecipeStepItem(2, "Chần bún gạo lứt", "Chần 140g bún gạo lứt qua nước sôi trút vào tô cùng 100g rau sống xắt nhỏ.", 5),
                    RecipeStepItem(3, "Trộn bún ức gà chua ngọt", "Rưới 35g nước mắm chua ngọt tỏi ớt vào tô bún lứt trộn đều thưởng thức mát lành.", 5)
                )
                val tip = "Trộn bún lứt ngay khi bún còn ấm giúp bún thấm vị nước mắm chua ngọt hơn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Salad cá ngừ ngâm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cá ngừ", 130.0, "g", IngredientCalorieTable.calculateCalories("Cá ngừ", 130.0)),
                    IngredientItem("Dưa leo", 100.0, "g", IngredientCalorieTable.calculateCalories("Dưa leo", 100.0)),
                    IngredientItem("Xà lách", 100.0, "g", IngredientCalorieTable.calculateCalories("Xà lách", 100.0)),
                    IngredientItem("Bơ lạt", 10.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 10.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Vắt ráo nước cá ngừ", "Dùng thìa đè ráo phần nước ngâm của 130g cá ngừ dầm tơi.", 3),
                    RecipeStepItem(2, "Cắt dưa leo xà lách", "Rửa sạch xắt khoanh 100g dưa leo và 100g xà lách giòn mát.", 4),
                    RecipeStepItem(3, "Trộn salad cá ngừ", "Cho cá ngừ dầm, dưa leo xà lách vào tô trộn đều với sốt bơ lạt chanh mát dịu.", 3)
                )
                val tip = "Vắt ráo nước cá ngừ giúp món salad giữ độ giòn và không bị nhão."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Mực hấp sả gừng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Mực tươi", 180.0, "g", IngredientCalorieTable.calculateCalories("Mực tươi", 180.0)),
                    IngredientItem("Cơm gạo lứt", 130.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 130.0)),
                    IngredientItem("Gừng tươi", 10.0, "g", IngredientCalorieTable.calculateCalories("Gừng tươi", 10.0)),
                    IngredientItem("Rau sống", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế khía hoa mực tươi", "Rửa sạch 180g mực tươi khía đường chéo hoa trên thân mực.", 5),
                    RecipeStepItem(2, "Hấp mực tươi sả gừng", "Xếp mực lên đĩa cùng sả gừng đập dập hấp cách thủy 10 phút lửa lớn.", 10),
                    RecipeStepItem(3, "Dùng kèm cơm gạo lứt", "Bày mực hấp giòn ngọt ra đĩa ăn kèm 130g cơm gạo lứt dẻo nóng.", 5)
                )
                val tip = "Hấp mực lửa lớn trong thời gian ngắn giúp mực giữ độ giòn ngọt mọng nước."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Miến xào nấm rau củ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 160.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 160.0)),
                    IngredientItem("Đậu hũ non", 100.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ non", 100.0)),
                    IngredientItem("Bông cải xanh", 150.0, "g", IngredientCalorieTable.calculateCalories("Bông cải xanh", 150.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chần miến & Chiên đậu hũ", "Ngâm chần miến dong mềm trút ra ráo. Chiên vàng 100g đậu hũ xắt thanh.", 5),
                    RecipeStepItem(2, "Xào rau củ nấm đùi gà", "Xào chín 150g bông cải xanh và nấm đùi gà trên chảo nóng ít dầu.", 6),
                    RecipeStepItem(3, "Trộn miến xào chay", "Trút miến dong và đậu hũ vào đảo đều cùng rau củ nêm xì dầu nhạt.", 4)
                )
                val tip = "Xào rau củ lửa lớn giúp rau giữ màu xanh tươi mát và độ giòn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún chả cá thát lát", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 180.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 180.0)),
                    IngredientItem("Cá lóc", 120.0, "g", IngredientCalorieTable.calculateCalories("Cá lóc", 120.0)),
                    IngredientItem("Rau sống", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau sống", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Quết chả cá thát lát", "Quết 120g thịt cá thát lát với tiêu thì là đến khi quánh dẻo dai rồi viên miếng.", 8),
                    RecipeStepItem(2, "Nấu nước lèo thì là", "Thả chả cá vào nồi nước lèo đun sôi 8 phút thơm mùi thì là cà chua.", 8),
                    RecipeStepItem(3, "Bày tô bún chả cá", "Chần 180g bún tươi trút tô, chan nước lèo chả cá thát lát ăn kèm rau sống.", 4)
                )
                val tip = "Quết cá thát lát đều tay theo một chiều giúp chả cá dai giòn tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm gạo lứt bò xào", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm gạo lứt", 140.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 140.0)),
                    IngredientItem("Thịt bò thăn", 110.0, "g", IngredientCalorieTable.calculateCalories("Thịt bò thăn", 110.0)),
                    IngredientItem("Bông cải xanh", 120.0, "g", IngredientCalorieTable.calculateCalories("Bông cải xanh", 120.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp thịt bò thăn mỏng", "Thái mỏng 110g thịt bò thăn ướp tỏi bằm và ít xì dầu nhạt 10 phút.", 5),
                    RecipeStepItem(2, "Xào bò ớt chuông lửa lớn", "Xào đảo nhanh thịt bò trên chảo nóng cùng 120g ớt chuông bông cải 5 phút.", 8),
                    RecipeStepItem(3, "Đơm cơm gạo lứt", "Đơm 140g cơm gạo lứt ra đĩa trút thịt bò xào ớt chuông thơm phức lên trên.", 7)
                )
                val tip = "Xào thịt bò lửa lớn đảo nhanh tay giữ thịt mềm ngọt không bị dai dry."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Tôm nướng muối ớt", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Tôm tươi", 220.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 220.0)),
                    IngredientItem("Xà lách", 150.0, "g", IngredientCalorieTable.calculateCalories("Xà lách", 150.0)),
                    IngredientItem("Cơm gạo lứt", 60.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 60.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp tôm sú muối ớt", "Rửa sạch 220g tôm tươi xiên que, ướp muối ớt giã tỏi trong 10 phút.", 5),
                    RecipeStepItem(2, "Nướng tôm chín đỏ", "Đặt tôm lên vỉ nướng bếp than hoặc nồi chiên không dầu 180 độ C trong 8 phút.", 8),
                    RecipeStepItem(3, "Bày đĩa xà lách cơm lứt", "Xếp tôm nướng đỏ rộm ra đĩa cùng 150g xà lách tươi và 60g cơm gạo lứt.", 2)
                )
                val tip = "Nướng tôm vừa vỏ chín hồng giúp thịt tôm ngọt đậm đà."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Gỏi ngó sen tôm thịt", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Dưa leo", 100.0, "g", IngredientCalorieTable.calculateCalories("Dưa leo", 100.0)),
                    IngredientItem("Ức gà", 120.0, "g", IngredientCalorieTable.calculateCalories("Ức gà", 120.0)),
                    IngredientItem("Tôm tươi", 80.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 80.0)),
                    IngredientItem("Nước mắm chua ngọt", 60.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 60.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc tôm thịt ức gà", "Luộc chín 120g ức gà xé sợi và 80g tôm tươi bóc vỏ chẻ đôi.", 8),
                    RecipeStepItem(2, "Trộn gỏi ngó sen dưa leo", "Bóp ráo 100g ngó sen dưa leo bào sợi cùng rau răm ngổ thơm.", 7),
                    RecipeStepItem(3, "Chan mắm chua ngọt", "Rưới 60g nước mắm chua ngọt tỏi ớt trộn gỏi ngó sen tôm gà thấm vị giòn sật.", 5)
                )
                val tip = "Ngâm ngó sen trong nước dấm đường giúp ngó sen giữ màu trắng giòn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 5 ----
            name.contains("Cá thu sốt cà chua", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cá thu", 120.0, "g", IngredientCalorieTable.calculateCalories("Cá thu", 120.0)),
                    IngredientItem("Cà chua", 100.0, "g", IngredientCalorieTable.calculateCalories("Cà chua", 100.0)),
                    IngredientItem("Cơm gạo lứt", 110.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 110.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế và ướp cá thu", "Rửa sạch 120g phi lê cá thu tươi với nước muối loãng, thấm khô rồi ướp chút gia vị gừng hành trong 10 phút.", 5),
                    RecipeStepItem(2, "Áp chảo cá thu ít mỡ", "Đun nóng chảo chống dính với mọt thìa cà phê dầu olive, áp chảo cá thu vàng đều hai mặt rồi gắp ra đĩa riêng.", 6),
                    RecipeStepItem(3, "Sốt cà chua và hoàn thiện", "Xào 100g cà chua chín băm nhỏ tới khi mềm nhuyễn, cho cá thu vào đun rim nhỏ lửa 5 phút rồi ăn cùng 110g cơm gạo lứt.", 5)
                )
                val tip = "Áp chảo cá thu chín tới giúp giữ trọn vị béo ngọt tự nhiên của cá mà không làm mất chất dinh dưỡng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún mọc dọc mùng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 180.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 180.0)),
                    IngredientItem("Mọc nạc", 80.0, "g", IngredientCalorieTable.calculateCalories("Mọc nạc", 80.0)),
                    IngredientItem("Dọc mùng", 100.0, "g", IngredientCalorieTable.calculateCalories("Dọc mùng", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế dọc mùng và mọc", "Tước vỏ 100g dọc mùng xắt lát bóp muối rửa sạch, nặn 80g mọc nạc thành từng viên nhỏ vừa ăn để sẵn ra bát.", 5),
                    RecipeStepItem(2, "Nấu nước dùng mọc thanh nhẹ", "Đun sôi nồi nước dùng từ củ quả, thả mọc nạc vào đun sôi tới khi mọc nổi lên mặt nước thì cho dọc mùng vào chần chín tới.", 6),
                    RecipeStepItem(3, "Chan bún và thưởng thức", "Chần 180g bún tươi qua nước sôi cho vào tô sứ, rưới nước dùng mọc dọc mùng lên trên và rắc hành tía tô thơm phức.", 3)
                )
                val tip = "Tước vỏ và bóp muối kĩ dọc mùng giúp dọc mùng giòn ngon và tuyệt đối không bị ngứa khi ăn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh đậu hũ rong biển", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Đậu hũ non", 200.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ non", 200.0)),
                    IngredientItem("Thịt heo bằm", 80.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 80.0)),
                    IngredientItem("Rong biển khô", 4.0, "g", IngredientCalorieTable.calculateCalories("Rong biển khô", 4.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chuẩn bị nguyên liệu", "Cắt 200g đậu hũ non thành khối vuông vừa ăn, ngâm 4g rong biển khô vào nước ấm 10 phút cho nở mềm rồi vớt ra ráo.", 4),
                    RecipeStepItem(2, "Nấu canh rong biển thịt băm", "Đun sôi 600ml nước dùng thanh nhẹ, thả 80g thịt heo bằm vào khuấy tơi đun hớt bọt kỹ cho nước canh trong vắt.", 5),
                    RecipeStepItem(3, "Cho đậu hũ rong biển", "Thả đậu hũ non và rong biển vào nồi đun sôi nhẹ 3 phút, nêm chút muối thanh rồi tắt bếp rắc hành lá cắt nhỏ.", 3)
                )
                val tip = "Không đun rong biển quá lâu để giữ nguyên độ giòn ngon và hương vị biển đặc trưng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cá rô phi hấp sả gừng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Phi lê cá rô phi", 180.0, "g", IngredientCalorieTable.calculateCalories("Phi lê cá rô phi", 180.0)),
                    IngredientItem("Đậu ve", 100.0, "g", IngredientCalorieTable.calculateCalories("Đậu ve", 100.0)),
                    IngredientItem("Cơm gạo lứt", 45.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 45.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp cá rô phi sả gừng", "Làm sạch 180g phi lê cá rô phi, ướp với sả băm, gừng thái sợi cùng ít hạt nêm trong 15 phút cho ngấm vị thơm.", 5),
                    RecipeStepItem(2, "Hấp cá và luộc rau", "Đặt cá vào đĩa đem hấp cách thủy 12 phút lửa lớn, đồng thời luộc 100g đậu ve trong nồi nước sôi khoảng 4 phút.", 12),
                    RecipeStepItem(3, "Bày đĩa dùng bữa", "Gắp cá rô phi hấp thơm lừng ra đĩa ăn kèm đậu ve luộc chấm mắm tỏi ớt và 45g cơm gạo lứt nóng hổi.", 2)
                )
                val tip = "Hấp cá rô phi cùng sả gừng giúp khử sạch vị tanh và giữ nguyên vị ngọt đậm đà của thịt cá."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh bí đỏ thịt băm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Khoai tây", 180.0, "g", IngredientCalorieTable.calculateCalories("Khoai tây", 180.0)),
                    IngredientItem("Thịt heo bằm", 80.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 80.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế củ quả thịt băm", "Gọt vỏ rửa sạch 180g khoai tây thái khối vuông nhỏ vừa ăn, ướp 80g thịt heo bằm với tí hành tím băm và hạt tiêu.", 5),
                    RecipeStepItem(2, "Nấu canh khoai thịt băm", "Đun sôi 600ml nước sạch, thả thịt heo bằm vào hớt bọt kỹ rồi cho khoai tây vào ninh nhỏ lửa 12 phút tới khi mềm dẻo.", 12),
                    RecipeStepItem(3, "Hoàn thiện bát canh thanh đạm", "Nêm nếm gia vị vừa miệng, múc canh khoai tây thịt bằm ra tô lớn rồi rắc hành ngò thái nhỏ lên thưởng thức.", 2)
                )
                val tip = "Ninh khoai tây lửa nhỏ giúp khoai bở mềm sánh mịn mà nước canh vẫn giữ độ ngọt thanh."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh hến nấu rau đắng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Tôm tươi", 150.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 150.0)),
                    IngredientItem("Rau đắng", 150.0, "g", IngredientCalorieTable.calculateCalories("Rau đắng", 150.0)),
                    IngredientItem("Cơm gạo lứt", 45.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 45.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chuẩn bị tôm và rau đắng", "Rửa sạch 150g tôm tươi bóc vỏ giã hơi dập, nhặt rửa sạch 150g rau đắng tươi để ráo nước chuẩn bị nấu canh.", 4),
                    RecipeStepItem(2, "Nấu nước canh tôm ngọt mát", "Phi thơm hành tím, cho tôm vào đảo nhanh rồi trút 600ml nước sôi vào đun sôi bùng hớt sạch bọt canh.", 5),
                    RecipeStepItem(3, "Thả rau đắng tắt bếp", "Thả rau đắng vào nồi canh đảo nhẹ 30 giây rồi tắt bếp ngay để rau không bị đắng nồng, dùng kèm 45g cơm lứt.", 2)
                )
                val tip = "Tắt bếp ngay sau khi thả rau đắng để giữ màu xanh mướt và vị đắng hậu ngọt tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Thịt heo nạc luộc & xà lách", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt thăn heo", 180.0, "g", IngredientCalorieTable.calculateCalories("Thịt thăn heo", 180.0)),
                    IngredientItem("Xà lách", 150.0, "g", IngredientCalorieTable.calculateCalories("Xà lách", 150.0)),
                    IngredientItem("Nước mắm gừng", 105.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm gừng", 105.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc thịt thăn heo", "Rửa sạch 180g thịt thăn heo, thả vào nồi nước luộc có vài lát gừng đập dập luộc nhỏ lửa 15 phút tới khi chín tới.", 15),
                    RecipeStepItem(2, "Thái thịt và rửa rau", "Vớt thịt heo ra đĩa để nguội bớt rồi thái lát mỏng vừa ăn, rửa sạch 150g rau xà lách tươi ngâm nước muối loãng.", 5),
                    RecipeStepItem(3, "Pha mắm gừng và thưởng thức", "Pha nước mắm gừng ớt tỏi đậm đà, cuộn thịt luộc trong lá xà lách rồi chấm mắm gừng thưởng thức.", 2)
                )
                val tip = "Luộc thịt với gừng tươi giúp thịt nạc dậy mùi thơm ngậy và không bị khô cứng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh khổ qua nhồi thịt", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt thăn heo", 120.0, "g", IngredientCalorieTable.calculateCalories("Thịt thăn heo", 120.0)),
                    IngredientItem("Khổ qua", 150.0, "g", IngredientCalorieTable.calculateCalories("Khổ qua", 150.0)),
                    IngredientItem("Cơm gạo lứt", 38.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 38.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế khổ qua và nhân", "Rửa sạch 150g khổ qua móc bỏ ruột, trộn 120g thịt thăn heo bằm với mộc nhĩ hành tím rồi dồn chặt vào trái khổ qua.", 6),
                    RecipeStepItem(2, "Ninh canh khổ qua", "Đun sôi 600ml nước dùng củ quả, thả khổ qua nhồi thịt vào ninh lửa nhỏ 20 phút cho khổ qua mềm chín ngọt.", 20),
                    RecipeStepItem(3, "Nêm canh và dùng bữa", "Nêm chút muối thanh vị, múc canh khổ qua ra tô ăn kèm 38g cơm gạo lứt giúp thanh nhiệt giải độc cơ thể.", 2)
                )
                val tip = "Trụng sơ khổ qua qua nước sôi trước khi dồn thịt giúp giảm vị đắng gắt hiệu quả."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh cua đồng nấu rau mồng tơi", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Đậu hũ non", 120.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ non", 120.0)),
                    IngredientItem("Rau mồng tơi", 150.0, "g", IngredientCalorieTable.calculateCalories("Rau mồng tơi", 150.0)),
                    IngredientItem("Cơm gạo lứt", 100.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế đậu hũ và rau", "Cắt 120g đậu hũ non thành miếng vuông nhỏ, nhặt rửa sạch 150g rau mồng tơi xắt khúc vừa ăn.", 4),
                    RecipeStepItem(2, "Nấu nước canh thanh mát", "Đun sôi 600ml nước dùng canh thanh mát, thả đậu hũ non và rau mồng tơi vào đun nhỏ lửa trong 4 phút.", 4),
                    RecipeStepItem(3, "Hoàn thành tô canh", "Múc canh mồng tơi đậu hũ thơm ngọt ra bát lớn, dùng bữa tối nhẹ nhàng cùng 100g cơm gạo lứt.", 2)
                )
                val tip = "Không đun mồng tơi quá lâu để giữ độ giòn mềm và màu xanh đẹp mắt của rau."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh tôm nấu bầu sắn", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Tôm tươi", 140.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 140.0)),
                    IngredientItem("Bầu", 200.0, "g", IngredientCalorieTable.calculateCalories("Bầu", 200.0)),
                    IngredientItem("Cơm gạo lứt", 65.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 65.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế tôm tươi và bầu", "Lột vỏ 140g tôm tươi bằm dập ướp chút gia vị, bầu 200g gọt vỏ rửa sạch rồi băm sợi mỏng băm dập.", 4),
                    RecipeStepItem(2, "Nấu canh tôm bầu", "Phi thơm chút hành tím, đảo tôm tươi chín săn rồi đổ 500ml nước đun sôi bùng, thả bầu băm vào đun 3 phút.", 4),
                    RecipeStepItem(3, "Múc canh thưởng thức", "Nêm nếm canh bầu ngọt thanh vừa ăn, múc ra tô rắc hành ngò thưởng thức nóng cùng 65g cơm gạo lứt.", 2)
                )
                val tip = "Xào tôm trước khi nấu nước giúp canh có độ ngọt bùi tự nhiên và màu vàng cam hấp dẫn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 6 ----
            name.contains("Cá lóc hấp bầu rau thơm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cá lóc", 150.0, "g", IngredientCalorieTable.calculateCalories("Cá lóc", 150.0)),
                    IngredientItem("Bầu", 100.0, "g", IngredientCalorieTable.calculateCalories("Bầu", 100.0)),
                    IngredientItem("Cơm gạo lứt", 90.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 90.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế cá lóc và bầu", "Rửa sạch 150g thịt cá lóc cắt khúc vừa ăn, khứa vẩy ướp gừng ớt, 100g bầu gọt vỏ xắt lát làm đế.", 5),
                    RecipeStepItem(2, "Hấp cá lóc cách thủy", "Đặt lớp bầu xuống đĩa, xếp cá lóc lên trên rồi đem hấp cách thủy 15 phút tới khi thịt cá lóc chín mọng thơm lừng.", 15),
                    RecipeStepItem(3, "Bày đĩa ăn cùng cơm lứt", "Gắp cá lóc hấp bầu ra đĩa rắc hành ngò thì là tươi thơm, ăn kèm 90g cơm gạo lứt nóng hổi.", 2)
                )
                val tip = "Thêm hành lá và thì là vào phút cuối khi hấp cá lóc giúp cá giữ trọn hương vị tươi ngọt dịu."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh riêu cua mồng tơi", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cua đồng", 100.0, "g", IngredientCalorieTable.calculateCalories("Cua đồng", 100.0)),
                    IngredientItem("Cà chua", 100.0, "g", IngredientCalorieTable.calculateCalories("Cà chua", 100.0)),
                    IngredientItem("Rau mồng tơi", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau mồng tơi", 100.0)),
                    IngredientItem("Cơm gạo lứt", 95.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 95.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chuẩn bị nước riêu cua", "Lọc 100g cua đồng giã nát lấy nước cốt, đun nhỏ lửa tới khi gạch cua đóng thành mảng chắc mịn thì vớt ra bát.", 6),
                    RecipeStepItem(2, "Nấu nước canh riêu cua", "Phi thơm hành với 100g cà chua bổ múi cau rồi trút nước cua đun sôi bùng, thả 100g rau mồng tơi vào nấu chín.", 5),
                    RecipeStepItem(3, "Chan riêu và thưởng thức", "Thả phần gạch cua đã vớt vào tô canh mồng tơi, dùng bữa tối thanh nhẹ ngọt mát cùng 95g cơm gạo lứt.", 2)
                )
                val tip = "Đun nước cua lửa nhỏ và hớt nhẹ tay để mảng riêu cua không bị vỡ vụn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bầu luộc chấm trứng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bầu", 200.0, "g", IngredientCalorieTable.calculateCalories("Bầu", 200.0)),
                    IngredientItem("Trứng gà", 50.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 50.0)),
                    IngredientItem("Cơm gạo lứt", 85.0, "g", IngredientCalorieTable.calculateCalories("Cơm gạo lứt", 85.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Gọt bầu và luộc trứng", "Gọt vỏ 200g bầu xanh xắt miếng con chì, luộc 1 quả trứng gà trong nước sôi 8 phút rồi bóc vỏ dầm nước mắm ớt.", 8),
                    RecipeStepItem(2, "Luộc bầu xanh", "Thả 200g bầu vào nồi nước sôi đun trong 4 phút tới khi bầu chín tới trong veo giữ độ giòn ngọt tự nhiên.", 4),
                    RecipeStepItem(3, "Bày món ăn đơn giản", "Vớt bầu luộc ra đĩa, chấm bầu luộc thanh ngọt với trứng dầm mắm đậm đà và ăn cùng 85g cơm gạo lứt.", 2)
                )
                val tip = "Không luộc bầu quá lâu làm bầu bị nát và mất đi độ ngọt nhạt tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sữa chua Hy Lạp & dâu tây", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Sữa chua không đường", 100.0, "g", IngredientCalorieTable.calculateCalories("Sữa chua không đường", 100.0)),
                    IngredientItem("Dâu tây", 100.0, "g", IngredientCalorieTable.calculateCalories("Dâu tây", 100.0)),
                    IngredientItem("Hạt chia", 14.0, "g", IngredientCalorieTable.calculateCalories("Hạt chia", 14.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chuẩn bị sữa chua Hy Lạp", "Múc 100g sữa chua Hy Lạp không đường dẻo sánh ra ly thủy tinh sạch.", 2),
                    RecipeStepItem(2, "Rửa sơ chế dâu tây", "Rửa sạch 100g dâu tây tươi qua nước muối loãng, bỏ núm xanh rồi cắt dâu tây thành các lát mỏng đẹp mắt.", 3),
                    RecipeStepItem(3, "Trang trí và thưởng thức", "Xếp dâu tây lên mặt ly sữa chua Hy Lạp, rắc 14g hạt chia lên trên rồi thưởng thức bữa phụ thanh mát giàu protein.", 2)
                )
                val tip = "Sữa chua Hy Lạp dẻo mịn kết hợp dâu tây giòn mọng là món ăn vặt lý tưởng giúp kiểm soát cơn thèm ngọt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Táo xanh & hạt hạnh nhân", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Hạt hạnh nhân", 15.0, "g", IngredientCalorieTable.calculateCalories("Hạt hạnh nhân", 15.0)),
                    IngredientItem("Táo xanh", 140.0, "g", IngredientCalorieTable.calculateCalories("Táo xanh", 140.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế táo xanh tươi", "Rửa sạch 140g táo xanh dưới dòng nước chảy, lau khô rồi thái táo xanh thành các miếng nhỏ vừa ăn.", 3),
                    RecipeStepItem(2, "Chuẩn bị hạt hạnh nhân", "Đếm 15g hạt hạnh nhân rang mộc giòn rụm cho vào dĩa nhỏ cùng các miếng táo xanh thơm mát.", 2),
                    RecipeStepItem(3, "Thưởng thức bữa phụ", "Nhiệm nhặt từng miếng táo giòn ngọt ăn kèm hạt hạnh nhân bùi mỡ để nạp năng lượng lành mạnh giữa giờ.", 2)
                )
                val tip = "Giữ nguyên vỏ táo xanh khi ăn để nạp tối đa chất xơ và hợp chất chống oxy hóa cho cơ thể."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sinh tố cần tây dứa", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cần tây", 100.0, "g", IngredientCalorieTable.calculateCalories("Cần tây", 100.0)),
                    IngredientItem("Dứa", 150.0, "g", IngredientCalorieTable.calculateCalories("Dứa", 150.0)),
                    IngredientItem("Hạt chia", 6.0, "g", IngredientCalorieTable.calculateCalories("Hạt chia", 6.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế cần tây và dứa", "Rửa sạch 100g cần tây tươi cắt khúc ngắn, 150g dứa chín gọt vỏ bỏ mắt thái miếng nhỏ để xay.", 4),
                    RecipeStepItem(2, "Xay sinh tố nguyên chất", "Cho cần tây và dứa vào máy xay sinh tố cùng 100ml nước lọc, xay nhuyễn mịn trong 1 phút.", 2),
                    RecipeStepItem(3, "Rót ly thưởng thức", "Rót sinh tố ra ly, rắc 6g hạt chia lên trên rồi thưởng thức thức uống giải độc đốt mỡ mát lành.", 2)
                )
                val tip = "Uống sinh tố cần tây dứa ngay sau khi xay để bảo toàn toàn bộ lượng vitamin C và enzyme tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bưởi da xanh chín", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Múi bưởi", 200.0, "g", IngredientCalorieTable.calculateCalories("Múi bưởi", 200.0)),
                    IngredientItem("Hạt chia", 11.0, "g", IngredientCalorieTable.calculateCalories("Hạt chia", 11.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Lột vỏ bưởi da xanh", "Gọt vỏ 200g múi bưởi da xanh chín mọng, tách bỏ xơ và hạt lấy phần tép bưởi hồng tươi ráo.", 4),
                    RecipeStepItem(2, "Sắp xếp ra đĩa", "Xếp các tép bưởi hồng mọng nước ra đĩa thủy tinh, rắc 11g hạt chia thơm bùi lên trên tép bưởi.", 2),
                    RecipeStepItem(3, "Thưởng thức bưởi tươi", "Thưởng thức bưởi da xanh ngọt mát chấm chút muối ớt cay nhẹ cho bữa phụ giàu vi chất chống lão hóa.", 2)
                )
                val tip = "Tép bưởi da xanh mọng nước chứa hàm lượng vitamin C cực cao giúp tăng cường trao đổi chất hiệu quả."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Ổi tươi rắc xí muội", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Ổi", 150.0, "g", IngredientCalorieTable.calculateCalories("Ổi", 150.0)),
                    IngredientItem("Hạt hạnh nhân", 12.0, "g", IngredientCalorieTable.calculateCalories("Hạt hạnh nhân", 12.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế ổi tươi giòn", "Rửa sạch 150g ổi tươi dưới vòi nước, cắt bỏ hai đầu rồi bổ ổi thành miếng cau vừa ăn.", 3),
                    RecipeStepItem(2, "Rắc muối xí muội", "Trộn ổi với 1 thìa cà phê muối xí muội chua ngọt đậm đà, ăn kèm 12g hạt hạnh nhân bùi thơm.", 2),
                    RecipeStepItem(3, "Thưởng thức bữa phụ", "Nhâm nhi ổi giòn sật ngấm vị xí muội cùng hạnh nhân nạp lượng lớn vitamin C cho cơ thể.", 2)
                )
                val tip = "Chọn ổi tươi vừa chín tới có độ giòn cứng giúp cảm giác ăn ngon miệng và giàu chất xơ hơn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Hạt óc chó rang mộc", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Hạt óc chó", 20.0, "g", IngredientCalorieTable.calculateCalories("Hạt óc chó", 20.0)),
                    IngredientItem("Hạt hạnh nhân", 2.0, "g", IngredientCalorieTable.calculateCalories("Hạt hạnh nhân", 2.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Tách vỏ óc chó mộc", "Tách 20g nhân hạt óc chó rang mộc giòn thơm ra dĩa nhỏ.", 2),
                    RecipeStepItem(2, "Thêm hạnh nhân rang", "Bổ sung thêm 2g hạt hạnh nhân rang mộc nguyên vị cùng với hạt óc chó.", 2),
                    RecipeStepItem(3, "Thưởng thức hạt khô", "Nhai chậm từng hạt óc chó bùi béo để cơ thể hấp thu trọn vẹn chất béo omega-3 lành mạnh.", 2)
                )
                val tip = "Hạt óc chó rang mộc nguyên vị là bữa phụ tuyệt vời giúp tỉnh táo trí脑 và no lâu bền vững."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sữa hạt macca không đường", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Hạt chia", 5.0, "g", IngredientCalorieTable.calculateCalories("Hạt chia", 5.0)),
                    IngredientItem("Sữa hạt macca", 200.0, "g", IngredientCalorieTable.calculateCalories("Sữa hạt macca", 200.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Rót sữa hạt macca", "Rót 200ml sữa hạt macca thơm béo nguyên chất không đường ra ly thủy tinh.", 2),
                    RecipeStepItem(2, "Thêm hạt chia bổ dưỡng", "Cho 5g hạt chia vào ly sữa macca, khuấy nhẹ và chờ 5 phút cho hạt chia nở mềm sánh.", 5),
                    RecipeStepItem(3, "Thưởng thức ly sữa hạt", "Thưởng thức ly sữa macca hạt chia béo thơm dịu mát cho bữa phụ chiều khỏe khoắn nhẹ nhàng.", 2)
                )
                val tip = "Ngâm hạt chia trong sữa macca 5 phút giúp hạt chia tạo lớp gel dẻo mịn hỗ trợ tiêu hóa rất tốt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 7 ----
            name.contains("Dưa hấu mọng nước", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Dưa hấu", 250.0, "g", IngredientCalorieTable.calculateCalories("Dưa hấu", 250.0)),
                    IngredientItem("Hạt chia", 9.0, "g", IngredientCalorieTable.calculateCalories("Hạt chia", 9.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế dưa hấu mọng nước", "Cắt 250g dưa hấu đỏ thành các miếng tam giác vừa ăn, loại bỏ bớt hạt đen để sẵn ra đĩa.", 3),
                    RecipeStepItem(2, "Rắc hạt chia bổ dưỡng", "Rắc 9g hạt chia thơm bùi lên trên mặt các miếng dưa hấu mọng nước đỏ tươi.", 2),
                    RecipeStepItem(3, "Thưởng thức bữa phụ giải khát", "Thưởng thức dưa hấu mọng nước mát lạnh ngòn ngọt cho bữa phụ giải nhiệt mệt mỏi hiệu quả.", 2)
                )
                val tip = "Dưa hấu chứa lượng nước dồi dào và lycopene hỗ trợ phục hồi cơ thể sau khi vận động."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Thanh long ruột đỏ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thanh long", 200.0, "g", IngredientCalorieTable.calculateCalories("Thanh long", 200.0)),
                    IngredientItem("Hạt chia", 1.0, "g", IngredientCalorieTable.calculateCalories("Hạt chia", 1.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Gọt vỏ thanh long ruột đỏ", "Lột vỏ 200g thanh long ruột đỏ tươi, cắt thanh long thành khối vuông vừa ăn rồi xếp vào tô sứ.", 3),
                    RecipeStepItem(2, "Thêm hạt chia", "Rắc 1g hạt chia lên tô thanh long ruột đỏ mọng thơm ngọt.", 2),
                    RecipeStepItem(3, "Thưởng thức bữa phụ đẹp da", "Ăn thanh long ruột đỏ mát lạnh chứa dồi dào chất chống oxy hóa anthocyanin cho làn da tươi trẻ.", 2)
                )
                val tip = "Thanh long ruột đỏ giàu chất xơ và chất chống oxy hóa tự nhiên giúp thanh lọc đường ruột vô cùng tốt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Nước ép cà rốt cam", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cà rốt", 100.0, "g", IngredientCalorieTable.calculateCalories("Cà rốt", 100.0)),
                    IngredientItem("Cam tươi", 200.0, "g", IngredientCalorieTable.calculateCalories("Cam tươi", 200.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế cà rốt và cam", "Rửa sạch 100g cà rốt gọt vỏ thái khúc, vắt lấy nước cốt 200g cam tươi bỏ hạt ra ly.", 3),
                    RecipeStepItem(2, "Ép nước cà rốt", "Cho cà rốt vào máy ép trái cây lấy nước cốt cà rốt nguyên chất thơm ngọt.", 2),
                    RecipeStepItem(3, "Khuấy đều thưởng thức", "Hòa nước ép cà rốt vào nước cam tươi, khuấy đều rồi thưởng thức ly nước ép tươi mát giàu vitamin A.", 2)
                )
                val tip = "Thêm vài giọt nước cốt chanh vào ly nước ép cà rốt cam giúp giữ hương vị và màu sắc vàng cam bắt mắt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Phở gà ta nước trong", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh phở", 120.0, "g", IngredientCalorieTable.calculateCalories("Bánh phở", 120.0)),
                    IngredientItem("Thịt gà ta xé", 80.0, "g", IngredientCalorieTable.calculateCalories("Thịt gà ta xé", 80.0)),
                    IngredientItem("Hành lá", 20.0, "g", IngredientCalorieTable.calculateCalories("Hành lá", 20.0)),
                    IngredientItem("Thịt gà ta", 50.0, "g", IngredientCalorieTable.calculateCalories("Thịt gà ta", 50.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chần bánh phở tươi", "Đun sôi nồi nước, cho 120g bánh phở vào chần nhanh trong 10 giây rồi vớt ra tô sứ ráo nước.", 3),
                    RecipeStepItem(2, "Xếp thịt gà ta xé", "Xếp 80g thịt gà ta xé sợi cùng 20g hành lá chẻ và vài lá chanh thái chỉ lên trên mặt bánh phở.", 3),
                    RecipeStepItem(3, "Chan nước dùng thơm lừng", "Chan nước dùng xương gà sôi sùng sục vào tô phở, rắc ít tiêu đen thơm nức rồi thưởng thức bát phở nóng hổi.", 10)
                )
                val tip = "Lá chanh thái chỉ mỏng rắc lên tô phở gà giúp dậy mùi thơm đặc trưng thanh nhã của món phở Việt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm gà Hội An xé phay", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm dẻo", 150.0, "g", IngredientCalorieTable.calculateCalories("Cơm dẻo", 150.0)),
                    IngredientItem("Thịt gà ta", 100.0, "g", IngredientCalorieTable.calculateCalories("Thịt gà ta", 100.0)),
                    IngredientItem("Nước mắm chua ngọt", 140.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 140.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nấu cơm gà vàng nghệ", "Nấu 150g cơm dẻo với nước luộc gà và ít bột nghệ cho hạt cơm chín dẻo vàng ươm tơi xốp.", 20),
                    RecipeStepItem(2, "Trộn gỏi gà xé phay", "Trộn 100g thịt gà ta luộc xé phay với 100g hành tây ngâm đá, rau răm và 140g nước mắm chua ngọt.", 5),
                    RecipeStepItem(3, "Bày đĩa cơm gà", "Xới cơm gà nghệ ra đĩa, đặt gỏi gà xé phay lên bên cạnh rồi thưởng thức hương vị đặc sản Hội An thơm ngon.", 2)
                )
                val tip = "Ngâm hành tây thái mỏng vào nước đá lạnh giúp hành giòn sần sật và hoàn toàn hăng gắt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún riêu cua giò heo", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 120.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 120.0)),
                    IngredientItem("Riêu cua", 60.0, "g", IngredientCalorieTable.calculateCalories("Riêu cua", 60.0)),
                    IngredientItem("Khoanh giò heo", 60.0, "g", IngredientCalorieTable.calculateCalories("Khoanh giò heo", 60.0)),
                    IngredientItem("Đậu hũ chiên", 55.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ chiên", 55.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chần bún tươi", "Đun sôi nước, chần 120g bún tươi rồi vớt ra bát ô tô sứ lớn.", 2),
                    RecipeStepItem(2, "Nấu nước riêu cua giò heo", "Ninh 60g khoanh giò heo trong nước dùng cua đồng, thêm 60g riêu cua tôm khô và 55g đậu hũ chiên đun sôi 10 phút.", 10),
                    RecipeStepItem(3, "Chan bún riêu cua", "Gắp giò heo và đậu hũ chiên xếp lên tô bún, múc riêu cua và chan nước dùng chua dịu thơm nức lòng.", 2)
                )
                val tip = "Thêm tí mắm tôm vào tô bún riêu cua giúp hương vị nước dùng đậm đà và chuẩn vị truyền thống."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Mì Quảng gà tôm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Mì Quảng", 120.0, "g", IngredientCalorieTable.calculateCalories("Mì Quảng", 120.0)),
                    IngredientItem("Thịt gà ta", 80.0, "g", IngredientCalorieTable.calculateCalories("Thịt gà ta", 80.0)),
                    IngredientItem("Tôm tươi", 50.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 50.0)),
                    IngredientItem("Chả chay nấm", 120.0, "g", IngredientCalorieTable.calculateCalories("Chả chay nấm", 120.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Kho tôm gà đậm đà", "Ướp 80g thịt gà ta và 50g tôm tươi với nén tỏi ớt gia vị, xào săn rồi rim kho riêu đậm đà 15 phút.", 15),
                    RecipeStepItem(2, "Chần mì Quảng", "Trụng 120g sợi mì Quảng vàng thơm qua nước sôi rồi vớt ra tô sứ lớn.", 2),
                    RecipeStepItem(3, "Bày tô mì Quảng", "Múc nhân tôm gà rim lên tô mì Quảng, chan chút nước lèo đậm đà, rắc đậu phụng rang và ăn kèm bánh tráng nướng.", 2)
                )
                val tip = "Nước lèo mì Quảng chỉ chan xâm xấp mặt sợi mì để giữ vị đậm đà đặc trưng của món ăn xứ Quảng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm bò xào bông thiên lý", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Thịt bò", 100.0, "g", IngredientCalorieTable.calculateCalories("Thịt bò", 100.0)),
                    IngredientItem("Bông thiên lý", 100.0, "g", IngredientCalorieTable.calculateCalories("Bông thiên lý", 100.0)),
                    IngredientItem("Bơ lạt", 22.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 22.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp thịt bò mềm", "Thái mỏng 100g thịt bò thăn ngầm gia vị tỏi bằm và tiêu đen ướp 15 phút cho ngấm.", 5),
                    RecipeStepItem(2, "Xào bò bông thiên lý", "Phi thơm tỏi băm, xào thịt bò tái lửa lớn rồi cho 100g bông thiên lý vào đảo nhanh 2 phút tắt bếp.", 3),
                    RecipeStepItem(3, "Dùng bữa trưa đậm vị", "Thưởng thức dĩa thịt bò xào bông thiên lý giòn ngọt thơm phức cùng 120g cơm trắng nóng hổi.", 2)
                )
                val tip = "Xào thịt bò trên lửa thật lớn và đảo nhanh tay để thịt bò giữ độ mềm mọng ngọt mà không bị nhảy dai."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún đậu mắm tôm thịt luộc", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún lá", 120.0, "g", IngredientCalorieTable.calculateCalories("Bún lá", 120.0)),
                    IngredientItem("Đậu hũ chiên", 80.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ chiên", 80.0)),
                    IngredientItem("Thịt chân giò", 60.0, "g", IngredientCalorieTable.calculateCalories("Thịt chân giò", 60.0)),
                    IngredientItem("Chả cốm", 30.0, "g", IngredientCalorieTable.calculateCalories("Chả cốm", 30.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc thịt chân giò", "Luộc 60g thịt chân giò cuộn chỉ trong 20 phút tới khi chín mềm, vớt ra thái lát mỏng đẹp mắt.", 20),
                    RecipeStepItem(2, "Chiên đậu hũ và chả cốm", "Chiên giòn 80g đậu hũ non và 30g chả cốm trên chảo dầu nóng tới khi vỏ ngoài vàng rụm thơm lừng.", 8),
                    RecipeStepItem(3, "Bày mẹt bún đậu", "Xếp 120g bún lá cắt miếng vuông ra mẹt cùng thịt luộc, đậu hũ, chả cốm, dưa leo xà lách và chấm mắm tôm đánh bông.", 3)
                )
                val tip = "Đánh mắm tôm với chút rượu trắng, đường và chanh tươi rồi rưới mỡ nóng vào cho mắm tôm dậy mùi thơm ngon."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm mực xào sa tế", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Mực tươi", 120.0, "g", IngredientCalorieTable.calculateCalories("Mực tươi", 120.0)),
                    IngredientItem("Sa tế", 46.0, "g", IngredientCalorieTable.calculateCalories("Sa tế", 46.0)),
                    IngredientItem("Dưa leo", 60.0, "g", IngredientCalorieTable.calculateCalories("Dưa leo", 60.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế mực tươi", "Rửa sạch 120g mực tươi khứa vẩy rồng cắt miếng vừa ăn, trụng sơ qua nước sôi sả gừng để mực giòn.", 4),
                    RecipeStepItem(2, "Xào mực sa tế rau củ", "Phi thơm tỏi sa tế băm, trút mực cùng 46g sa tế đậm đà vào đảo lửa lớn trong 3 phút chín tới.", 3),
                    RecipeStepItem(3, "Hoàn thành dĩa cơm", "Múc mực xào sa tế đậm đà cay nồng ra dĩa, ăn kèm 120g cơm trắng dẻo thơm tốn cơm vô cùng.", 2)
                )
                val tip = "Trụng mực qua nước sôi sả gừng giúp mực xào không bị ra nước và giữ trọn độ giòn ngọt sần sật."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 8 ----
            name.contains("Bún cá Rạch Giá", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 120.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 120.0)),
                    IngredientItem("Cá lóc", 100.0, "g", IngredientCalorieTable.calculateCalories("Cá lóc", 100.0)),
                    IngredientItem("Tôm tươi", 60.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 60.0)),
                    IngredientItem("Chả lụa", 140.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 140.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc cá lóc và rim tôm", "Luộc 100g phi lê cá lóc gỡ thịt xào hành thơm, rim 60g tôm tươi với mắm đường cho săn màu cam.", 8),
                    RecipeStepItem(2, "Nấu nước lèo bún cá", "Dùng nước luộc cá ninh cùng củ ngải bún và sả đun sôi bùng nêm nếm vừa vị ngọt thanh dịu mát.", 10),
                    RecipeStepItem(3, "Thưởng thức bún cá", "Xếp 120g bún tươi ra tô, gắp thịt cá lóc và tôm rim lên trên, chan nước lèo nóng chấm mắm ớt.", 2)
                )
                val tip = "Ngải bún là gia vị bí quyết giúp nước lèo bún cá Rạch Giá có mùi thơm độc đáo không đâu có được."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm sườn kho trứng cút", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 130.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 130.0)),
                    IngredientItem("Sườn heo", 100.0, "g", IngredientCalorieTable.calculateCalories("Sườn heo", 100.0)),
                    IngredientItem("Trứng cút", 30.0, "g", IngredientCalorieTable.calculateCalories("Trứng cút", 30.0)),
                    IngredientItem("Chả lụa", 85.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 85.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế sườn heo và trứng", "Chần 100g sườn heo qua nước sôi rửa sạch, luộc 3 quả trứng cút bóc vỏ để sẵn.", 6),
                    RecipeStepItem(2, "Kho sườn trứng cút", "Thắng nước màu dừa, cho sườn heo vào đảo săn rồi trút trứng cút và 200ml nước vào kho riêu 20 phút.", 20),
                    RecipeStepItem(3, "Dùng cơm sườn kho", "Múc sườn kho trứng cút sánh màu cánh gián ra dĩa, rưới sốt kho đậm đà lên 130g cơm trắng nóng.", 2)
                )
                val tip = "Kho sườn hai lửa giúp miếng sườn ngấm sâu gia vị, thịt mềm béo mà trứng cút lại bùi thơm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún hải sản tôm bề bề", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 120.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 120.0)),
                    IngredientItem("Bề bề", 60.0, "g", IngredientCalorieTable.calculateCalories("Bề bề", 60.0)),
                    IngredientItem("Tôm tươi", 60.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 60.0)),
                    IngredientItem("Chả mực", 40.0, "g", IngredientCalorieTable.calculateCalories("Chả mực", 40.0)),
                    IngredientItem("Chả lụa", 140.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 140.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc hải sản tươi", "Hấp chín 60g bề bề bóc vỏ, 60g tôm tươi và chiên sơ 40g chả mực vàng thơm.", 8),
                    RecipeStepItem(2, "Nấu nước bún thái chua cay", "Đun sôi nước dùng xương củ quả với cà chua, dứa, thơm sa tế chua cay đậm đà bùng vị hải sản.", 10),
                    RecipeStepItem(3, "Chan bún hải sản", "Chần 120g bún tươi vào tô, xếp bề bề, tôm tươi, chả mực lên trên rồi chan nước dùng nóng hổi.", 2)
                )
                val tip = "Bề bề hấp cùng ít sả đập dập giúp bóc vỏ dễ dàng hơn và thịt bề bề giữ nguyên độ ngọt đậm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh chua cá lóc & cơm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cá lóc", 120.0, "g", IngredientCalorieTable.calculateCalories("Cá lóc", 120.0)),
                    IngredientItem("Bạc hà", 50.0, "g", IngredientCalorieTable.calculateCalories("Bạc hà", 50.0)),
                    IngredientItem("Đậu bắp", 50.0, "g", IngredientCalorieTable.calculateCalories("Đậu bắp", 50.0)),
                    IngredientItem("Thơm", 50.0, "g", IngredientCalorieTable.calculateCalories("Thơm", 50.0)),
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Nước mắm chua ngọt", 130.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 130.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế cá lóc rau canh", "Rửa sạch 120g cá lóc thái khúc, cắt 50g bạc hà, 50g đậu bắp và 50g thơm miếng vừa ăn.", 5),
                    RecipeStepItem(2, "Nấu canh chua cá lóc", "Đun sôi nước me chua, thả cá lóc vào ninh 10 phút, tiếp đó cho thơm, đậu bắp và bạc hà vào đun bùng.", 10),
                    RecipeStepItem(3, "Dùng bữa tối thanh mát", "Múc canh chua cá lóc ra tô rắc ngò ôm ngổ thơm, ăn kèm 120g cơm trắng nóng hổi tròn vị miền Nam.", 2)
                )
                val tip = "Thả bạc hà vào cuối cùng và tắt bếp ngay để bạc hà giữ nguyên độ xốp giòn không bị mềm nhũn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Thịt luộc cà pháo mắm tôm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt ba chỉ", 120.0, "g", IngredientCalorieTable.calculateCalories("Thịt ba chỉ", 120.0)),
                    IngredientItem("Cà pháo", 50.0, "g", IngredientCalorieTable.calculateCalories("Cà pháo", 50.0)),
                    IngredientItem("Mắm tôm", 30.0, "g", IngredientCalorieTable.calculateCalories("Mắm tôm", 30.0)),
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc thịt ba chỉ", "Rửa sạch 120g thịt ba chỉ, luộc trong nồi nước sôi có vài củ hành tím đập dập 20 phút chín tới.", 20),
                    RecipeStepItem(2, "Thái thịt và pha mắm tôm", "Vớt thịt ba chỉ ra thái lát mỏng, đánh 30g mắm tôm với đường, chanh tươi và ớt băm ngậy bọt.", 5),
                    RecipeStepItem(3, "Thưởng thức mâm cơm dân dã", "Bày thịt luộc ra đĩa cùng 50g cà pháo giòn rụm, chấm mắm tôm và ăn cùng 120g cơm trắng ngọt đậm.", 2)
                )
                val tip = "Luộc thịt ba chỉ với củ hành tím giúp thịt thơm ngậy và phần mỡ có màu trong suốt đẹp mắt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Mì xào bò rau củ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Mì vàng", 100.0, "g", IngredientCalorieTable.calculateCalories("Mì vàng", 100.0)),
                    IngredientItem("Thịt bò", 100.0, "g", IngredientCalorieTable.calculateCalories("Thịt bò", 100.0)),
                    IngredientItem("Rau cải", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau cải", 100.0)),
                    IngredientItem("Chả lụa", 150.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 150.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chần mì vàng và ướp bò", "Trụng 100g mì vàng qua nước sôi rồi vớt ra xóc ít dầu, ướp 100g thịt bò thăn với tỏi tiêu.", 3),
                    RecipeStepItem(2, "Xào thịt bò rau cải", "Xào thịt bò tái chín lửa lớn rồi gắp ra, tiếp tục xào 100g rau cải ngọt và hành tây tới chín tới.", 4),
                    RecipeStepItem(3, "Trộn xào hoàn thiện", "Trút mì vàng và thịt bò vào chảo rau xào đảo đều tay 2 phút nêm dầu hàu rồi trút ra đĩa dùng.", 2)
                )
                val tip = "Trụng mì vàng rồi xóc tí dầu ăn giúp sợi mì tơi giòn tơi xốp mà không bị bết dính khi xào."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cá chép om dưa", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cá chép", 150.0, "g", IngredientCalorieTable.calculateCalories("Cá chép", 150.0)),
                    IngredientItem("Dưa chua", 100.0, "g", IngredientCalorieTable.calculateCalories("Dưa chua", 100.0)),
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Thịt ba chỉ", 48.0, "g", IngredientCalorieTable.calculateCalories("Thịt ba chỉ", 48.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Rán sơ cá chép", "Làm sạch 150g cá chép, khứa vẩy rồi rán sơ vàng hai mặt trên chảo dầu nóng cho săn thịt.", 6),
                    RecipeStepItem(2, "Om cá chép dưa chua", "Xào 100g dưa chua với cà chua và 48g thịt ba chỉ, trút nước đun sôi rồi thả cá chép vào om 20 phút.", 20),
                    RecipeStepItem(3, "Bày đĩa cá om dưa", "Múc cá chép om dưa chua thanh dịu ra tô sâu lòng rắc thì là hành lá, dùng kèm 120g cơm nóng.", 2)
                )
                val tip = "Rán sơ cá chép trước khi om dưa giúp cá không bị tanh và vỡ thịt trong quá trình đun ninh."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm đùi gà kho gừng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Đùi gà", 130.0, "g", IngredientCalorieTable.calculateCalories("Đùi gà", 130.0)),
                    IngredientItem("Chả lụa", 93.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 93.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp đùi gà gừng sả", "Chặt 130g đùi gà thành miếng vừa ăn, ướp với sả băm, gừng thái sợi, nước mắm trong 15 phút.", 5),
                    RecipeStepItem(2, "Kho gà đậm đà", "Phi thơm sả gừng, trút gà vào xào săn rồi đổ 150ml nước đun rim lửa nhỏ 18 phút tới khi nước kho sánh lại.", 18),
                    RecipeStepItem(3, "Thưởng thức cơm gà kho", "Múc đùi gà kho gừng sả thơm lừng ra dĩa, dùng kèm 120g cơm trắng dẻo ấm áp ngày se lạnh.", 2)
                )
                val tip = "Xào săn thịt gà trước khi đổ nước kho giúp thịt gà ngấm đậm gia vị và da gà béo dai ngon."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh sườn nấu bung", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Sườn heo", 100.0, "g", IngredientCalorieTable.calculateCalories("Sườn heo", 100.0)),
                    IngredientItem("Dọc mùng", 100.0, "g", IngredientCalorieTable.calculateCalories("Dọc mùng", 100.0)),
                    IngredientItem("Cà chua", 100.0, "g", IngredientCalorieTable.calculateCalories("Cà chua", 100.0)),
                    IngredientItem("Cơm trắng", 100.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 100.0)),
                    IngredientItem("Chả lụa", 78.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 78.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh sườn heo và sơ chế mùng", "Ninh 100g sườn heo trong 600ml nước 25 phút, tước vỏ 100g dọc mùng bóp muối rửa sạch ráo.", 25),
                    RecipeStepItem(2, "Nấu canh sườn bung", "Phi thơm hành với 100g cà chua và bột nghệ, trút nồi ninh sườn vào đun sôi rồi thả dọc mùng chín bùng.", 5),
                    RecipeStepItem(3, "Dùng bát canh chua ngọt", "Múc canh sườn nấu bung dọc mùng chua thanh màu vàng ươm ra tô, ăn cùng 100g cơm trắng dịu mát.", 2)
                )
                val tip = "Bóp muối thật kỹ dọc mùng và xả nhiều lần nước sạch để canh dọc mùng giòn sật tuyệt đối không ngứa."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Thịt kho tàu củ cải", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt ba chỉ", 120.0, "g", IngredientCalorieTable.calculateCalories("Thịt ba chỉ", 120.0)),
                    IngredientItem("Củ cải trắng", 80.0, "g", IngredientCalorieTable.calculateCalories("Củ cải trắng", 80.0)),
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Nước mắm chua ngọt", 48.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 48.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế thịt heo củ cải", "Cắt 120g thịt ba chỉ thành khối vuông, gọt 80g củ cải trắng xắt miếng vừa ăn ướp nước mắm.", 5),
                    RecipeStepItem(2, "Kho thịt tàu củ cải", "Thắng đường màu cánh gián, cho thịt ba chỉ xào săn rồi trút củ cải và nước dừa vào kho rim 25 phút.", 25),
                    RecipeStepItem(3, "Thưởng thức mâm cơm", "Múc thịt kho tàu củ cải mặn ngọt đậm đà ra tô, rưới nước kho lên 120g cơm trắng dẻo thơm.", 2)
                )
                val tip = "Kho củ cải cùng thịt ba chỉ giúp củ cải hút hết vị ngọt mặn béo ngậy của thịt kho."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 9 ----
            name.contains("Cá bống kho tiêu", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cá bống", 100.0, "g", IngredientCalorieTable.calculateCalories("Cá bống", 100.0)),
                    IngredientItem("Rau cải", 100.0, "g", IngredientCalorieTable.calculateCalories("Rau cải", 100.0)),
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Chả lụa", 146.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 146.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế cá bống tươi", "Làm sạch 100g cá bống tươi bóp muối rửa ráo, ướp với nước mắm tiêu băm tỏi trong 15 phút.", 5),
                    RecipeStepItem(2, "Kho cá bống săn keo", "Thắng nước màu dừa, trút cá bống vào đảo săn rồi đun rim lửa nhỏ 25 phút tới khi nước kho kẹo quánh.", 25),
                    RecipeStepItem(3, "Dùng mâm cơm cá kho", "Múc cá bống kho tiêu cay thơm ra đĩa, ăn cùng 100g rau cải luộc và 120g cơm trắng dẻo ngon.", 2)
                )
                val tip = "Kho cá bống lửa nhỏ riu riu tới khi cạn nước giúp xương cá mềm giòn và thịt cá săn cứng thơm phức."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Mực dồn thịt sốt cà chua", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Mực ống", 120.0, "g", IngredientCalorieTable.calculateCalories("Mực ống", 120.0)),
                    IngredientItem("Thịt heo bằm", 60.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 60.0)),
                    IngredientItem("Cà chua", 100.0, "g", IngredientCalorieTable.calculateCalories("Cà chua", 100.0)),
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Chả lụa", 85.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 85.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Dồn thịt vào mực ống", "Trộn 60g thịt heo bằm với mộc nhĩ dồn chặt vào 120g mực ống tươi rửa sạch rồi lấy tăm ghim lại.", 5),
                    RecipeStepItem(2, "Rán mực và sốt cà chua", "Chiên sơ mực ống dồn thịt trên chảo, tiếp tục trút 100g cà chua băm vào rim đun nhỏ lửa 15 phút.", 15),
                    RecipeStepItem(3, "Bày đĩa mực sốt cà", "Cắt mực dồn thịt thành các khoanh tròn thơm phức, rưới sốt cà chua lên đĩa và dùng kèm 120g cơm trắng.", 2)
                )
                val tip = "Ghim tăm chặt đầu mực trước khi chiên giúp nhân thịt dồn không bị rơi ra ngoài khi sốt cà chua."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Canh khoai mỡ thịt băm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Khoai mỡ", 150.0, "g", IngredientCalorieTable.calculateCalories("Khoai mỡ", 150.0)),
                    IngredientItem("Thịt heo bằm", 50.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 50.0)),
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0)),
                    IngredientItem("Chả lụa", 29.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 29.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế khoai mỡ tím", "Gọt vỏ 150g khoai mỡ tím rửa sạch, dùng muỗng nạo mịn khoai mỡ để nấu canh dẻo sánh.", 5),
                    RecipeStepItem(2, "Nấu canh khoai mỡ thịt băm", "Phi thơm hành tím trút 50g thịt heo bằm xào săn, đổ 500ml nước đun sôi rồi cho khoai mỡ nạo vào đun 8 phút.", 8),
                    RecipeStepItem(3, "Múc canh thưởng thức", "Nêm nếm canh khoai mỡ thơm ngọt ra tô rắc ngò ôm rau ngổ, dùng kèm 120g cơm trắng dẻo mượt.", 2)
                )
                val tip = "Dùng muỗng nạo khoai mỡ thay vì thái dao giúp canh khoai mỡ có độ sánh dẻo mịn tự nhiên vô cùng hấp dẫn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Tôm rim mặn ngọt bún tươi", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Tôm tươi", 120.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 120.0)),
                    IngredientItem("Bún tươi", 120.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 120.0)),
                    IngredientItem("Chả lụa", 181.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 181.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế tôm tươi", "Rửa sạch 120g tôm tươi bóc vỏ bỏ chỉ lưng, ướp tôm với nước mắm, đường và tiêu bằm 10 phút.", 5),
                    RecipeStepItem(2, "Rim tôm mặn ngọt", "Phi thơm tỏi băm, trút tôm tươi vào đảo săn rồi rim đun lửa nhỏ 8 phút tới khi sốt mặn ngọt kẹo quanh tôm.", 8),
                    RecipeStepItem(3, "Cuộn bún tươi dùng bữa", "Xếp tôm rim đỏ rực ra dĩa cùng 120g bún tươi và rau sống, cuộn bún chấm sốt tôm rim ăn đậm đà.", 2)
                )
                val tip = "Rim tôm trên lửa nhỏ tới khi sốt đường mắm kẹo lại giúp vỏ tôm đỏ bóng và thịt tôm giòn sật đậm vị."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bò nhúng dấm rau rừng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bắp bò", 120.0, "g", IngredientCalorieTable.calculateCalories("Bắp bò", 120.0)),
                    IngredientItem("Bánh mì", 60.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì", 60.0)),
                    IngredientItem("Chả lụa", 123.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 123.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Thái mỏng bắp bò", "Dùng dao sắc thái 120g bắp bò thành từng lát thật mỏng ngang thớ để nhúng nhanh chín mềm.", 5),
                    RecipeStepItem(2, "Nấu nước dấm dừa", "Đun sôi nước dấm dừa chua ngọt thanh mát với sả đập dập, củ hành tây thái mỏng và ít ớt tươi.", 5),
                    RecipeStepItem(3, "Nhúng bò cuộn bánh tráng", "Nhúng từng lát bắp bò vào nước dấm sôi trong 10 giây rồi cuộn cùng bánh tráng, rau rừng chấm mắm nêm.", 2)
                )
                val tip = "Chỉ nhúng bắp bò tái vừa chín tới trong nồi dấm sôi để thịt bắp bò giữ độ ngọt mọng mềm mềm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Chè đậu đen cốt dừa", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Đậu đen", 100.0, "g", IngredientCalorieTable.calculateCalories("Đậu đen", 100.0)),
                    IngredientItem("Nước cốt dừa", 30.0, "g", IngredientCalorieTable.calculateCalories("Nước cốt dừa", 30.0)),
                    IngredientItem("Đường thốt nốt", 11.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 11.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh đậu đen mềm dẻo", "Rửa sạch 100g đậu đen ngâm nước ấm 2 giờ, đem ninh với 1 lít nước trong 35 phút tới khi hạt đậu dẻo bở.", 35),
                    RecipeStepItem(2, "Ướp đường thốt nốt", "Múc phần hạt đậu đen ra xào nhẹ với 11g đường thốt nốt cho ngấm vị ngọt rồi trút lại vào nồi nước chè đun sôi.", 5),
                    RecipeStepItem(3, "Rưới nước cốt dừa", "Múc chè đậu đen ra 2 bát ly thủy tinh, rưới 30g nước cốt dừa béo ngậy lên trên rồi thưởng thức.", 2)
                )
                val tip = "Xào hạt đậu đen đã ninh chín với đường trước khi trút vào lại nồi giúp hạt đậu ngấm ngọt bùi sâu."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 2)
            }

            name.contains("Bánh flan truyền thống", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Trứng gà", 100.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 100.0)),
                    IngredientItem("Sữa tươi nguyên kem", 100.0, "g", IngredientCalorieTable.calculateCalories("Sữa tươi nguyên kem", 100.0)),
                    IngredientItem("Đường thốt nốt", 2.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 2.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Thắng đường caramel", "Thắng 2g đường thốt nốt với chút nước trên chảo nhỏ tới khi ngả màu cánh gián thơm lừng rồi tráng đáy khuôn bánh.", 3),
                    RecipeStepItem(2, "Khuấy hỗn hợp trứng sữa", "Khuấy nhẹ 100g trứng gà với 100ml sữa tươi ấm cho tan mịn hoàn toàn rồi lọc qua rây 2 lần cho mịn màng.", 5),
                    RecipeStepItem(3, "Hấp bánh flan", "Rót hỗn hợp trứng sữa vào khuôn, đậy giấy bạc đem hấp cách thủy lửa thật nhỏ 20 phút cho bánh flan chín mượt.", 20)
                )
                val tip = "Lọc hỗn hợp trứng sữa qua rây và hấp lửa thật nhỏ giúp bánh flan mịn mượt hoàn toàn không bị rỗ mặt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sinh tố xoài chín", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Xoài chín", 150.0, "g", IngredientCalorieTable.calculateCalories("Xoài chín", 150.0)),
                    IngredientItem("Sữa tươi nguyên kem", 100.0, "g", IngredientCalorieTable.calculateCalories("Sữa tươi nguyên kem", 100.0)),
                    IngredientItem("Sữa chua không đường", 96.0, "g", IngredientCalorieTable.calculateCalories("Sữa chua không đường", 96.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế xoài chín mọng", "Gọt vỏ 150g xoài chín vàng mọng thơm ngọt, cắt phần thịt xoài thành các khối vuông nhỏ để chuẩn bị xay.", 3),
                    RecipeStepItem(2, "Xay sinh tố xoài", "Cho xoài chín cùng 100ml sữa tươi nguyên kem và 96g sữa chua vào máy xay sinh tố xay mịn nhuyễn trong 1 phút.", 2),
                    RecipeStepItem(3, "Rót ly thưởng thức", "Rót sinh tố xoài dẻo mịn ra ly thủy tinh mát lạnh, trang trí vài miếng xoài tươi trên mặt ly thưởng thức.", 2)
                )
                val tip = "Chọn xoài chín cây thơm lừng giúp ly sinh tố xoài có vị ngọt tự nhiên thanh mát mà không cần thêm đường."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Chè hạt sen nhãn Hưng Yên", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Hạt sen tươi", 60.0, "g", IngredientCalorieTable.calculateCalories("Hạt sen tươi", 60.0)),
                    IngredientItem("Long nhãn", 30.0, "g", IngredientCalorieTable.calculateCalories("Long nhãn", 30.0)),
                    IngredientItem("Đường thốt nốt", 11.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 11.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh hạt sen bở mềm", "Rửa sạch 60g hạt sen tươi bỏ tâm sen, thả vào nồi ninh lửa nhỏ trong 20 phút cho hạt sen bở mềm thơm.", 20),
                    RecipeStepItem(2, "Lồng hạt sen vào long nhãn", "Nấu 11g đường thốt nốt cho tan, trút 30g long nhãn vào rim nhẹ rồi lồng từng hạt sen vào trong múi nhãn.", 5),
                    RecipeStepItem(3, "Hoàn thành ly chè", "Trút nhãn lồng hạt sen vào lại nồi nước chè đun sôi bùng, múc ra ly thưởng thức chè sen nhãn ngọt thanh.", 2)
                )
                val tip = "Bóc tâm hạt sen kỹ trước khi ninh để chè hạt sen nhãn không bị đắng và có vị thanh mát tuyệt hảo."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sữa chua nếp cẩm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Sữa chua không đường", 100.0, "g", IngredientCalorieTable.calculateCalories("Sữa chua không đường", 100.0)),
                    IngredientItem("Nếp cẩm", 50.0, "g", IngredientCalorieTable.calculateCalories("Nếp cẩm", 50.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế nếp cẩm dẻo", "Múc 50g nếp cẩm đã nấu dẻo thơm ngào đường thanh ra ly thủy tinh sạch.", 2),
                    RecipeStepItem(2, "Thêm sữa chua dẻo", "Rót 100g sữa chua dẻo không đường mịn màng phủ lên trên lớp nếp cẩm tím thẫm.", 2),
                    RecipeStepItem(3, "Trộn đều thưởng thức", "Trộn đều lớp sữa chua dẻo và nếp cẩm bùi thơm, thưởng thức món ăn vặt giàu lợi khuẩn cho tiêu hóa.", 2)
                )
                val tip = "Nếp cẩm nấu dẻo ướp lạnh ăn cùng sữa chua tạo độ bùi dẻo lạ miệng và rất tốt cho dạ dày."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 10 ----
            name.contains("Nước dừa tươi quả xiêm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Nước dừa tươi", 300.0, "g", IngredientCalorieTable.calculateCalories("Nước dừa tươi", 300.0)),
                    IngredientItem("Cơm dừa", 26.0, "g", IngredientCalorieTable.calculateCalories("Cơm dừa", 26.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chặt quả dừa xiêm", "Chặt ngọn 1 quả dừa xiêm tươi mát lấy trọn 300ml nước dừa ngọt lịm ra ly thủy tinh.", 2),
                    RecipeStepItem(2, "Nạo cơm dừa dẻo", "Dùng muỗng nạo 26g cơm dừa dẻo mềm thành các sợi dài vừa ăn cho vào ly nước dừa.", 2),
                    RecipeStepItem(3, "Thưởng thức ly nước dừa", "Uống nước dừa tươi ngọt mát kèm cơm dừa dẻo bùi giúp bổ sung khoáng chất điện giải tức thì.", 2)
                )
                val tip = "Nước dừa tươi nguyên chất là đồ uống bổ sung điện giải tự nhiên tốt nhất sau những giờ luyện tập."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sinh tố bơ sữa tươi", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Quả bơ sáp", 100.0, "g", IngredientCalorieTable.calculateCalories("Quả bơ sáp", 100.0)),
                    IngredientItem("Sữa tươi nguyên kem", 100.0, "g", IngredientCalorieTable.calculateCalories("Sữa tươi nguyên kem", 100.0)),
                    IngredientItem("Đường thốt nốt", 7.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 7.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nạo thịt bơ sáp", "Bổ đôi 100g quả bơ sáp chín dẻo, bỏ hạt rồi dùng muỗng nạo trọn phần thịt bơ xanh dẻo mịn.", 3),
                    RecipeStepItem(2, "Xay sinh tố bơ", "Cho bơ sáp vào máy xay cùng 100ml sữa tươi nguyên kem và 7g đường thốt nốt xay nhuyễn mịn 1 phút.", 2),
                    RecipeStepItem(3, "Rót ly thưởng thức", "Rót sinh tố bơ dẻo quánh xanh mát ra ly, thưởng thức hương vị thơm béo đậm đà bổ dưỡng.", 2)
                )
                val tip = "Bơ sáp chọn quả chín nắn nhẹ tay sẽ cho thành phẩm sinh tố dẻo mịn không bị đắng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Chè thạch sương sáo hạt chia", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Sương sáo", 100.0, "g", IngredientCalorieTable.calculateCalories("Sương sáo", 100.0)),
                    IngredientItem("Hạt chia", 10.0, "g", IngredientCalorieTable.calculateCalories("Hạt chia", 10.0)),
                    IngredientItem("Đường thốt nốt", 27.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 27.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Cắt thạch sương sáo", "Cắt 100g thạch sương sáo đen giòn mát thành từng khối vuông vừa ăn cho vào ly lớn.", 3),
                    RecipeStepItem(2, "Pha nước đường hạt chia", "Hòa 27g đường thốt nốt đun sôi để nguội, trút 10g hạt chia vào ngâm 5 phút cho nở gel dẻo.", 5),
                    RecipeStepItem(3, "Rót nước chè thưởng thức", "Rót nước đường hạt chia vào ly thạch sương sáo, thêm đá đập nhỏ thưởng thức chè sương sáo giải nhiệt.", 2)
                )
                val tip = "Thạch sương sáo đen có tác dụng giải nhiệt hạ áp rất tốt cho cơ thể ngày nắng nóng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh bò hấp thốt nốt", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh bò", 100.0, "g", IngredientCalorieTable.calculateCalories("Bánh bò", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Cắt bánh bò thốt nốt", "Cắt 100g bánh bò thốt nốt vàng ươm rễ tre thành các miếng tam giác nhỏ ráo.", 3),
                    RecipeStepItem(2, "Hấp nóng bánh bò", "Xếp bánh bò vào xửng đem hấp cách thủy 5 phút cho bánh bò mềm nóng êm dịu trở lại.", 5),
                    RecipeStepItem(3, "Dùng bánh rễ tre", "Gắp bánh bò hấp thốt nốt ra đĩa, thưởng thức từng miếng bánh bò xốp dẻo bùi thơm mùi đường thốt nốt.", 2)
                )
                val tip = "Hấp lại bánh bò trước khi ăn giúp bánh khôi phục độ xốp mềm rễ tre ngọt dịu đặc trưng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh mì bò kho", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Nạm bò", 180.0, "g", IngredientCalorieTable.calculateCalories("Nạm bò", 180.0)),
                    IngredientItem("Bánh mì", 60.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì", 60.0)),
                    IngredientItem("Chả lụa", 58.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 58.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế nạm bò", "Cắt 180g nạm bò thành khối vuông, ướp với gia vị bò kho sả ớt trong 20 phút cho ngấm sâu đậm vị.", 20),
                    RecipeStepItem(2, "Ninh bò kho mềm nhừ", "Xào săn nạm bò, đổ 600ml nước dừa tươi vào ninh nhỏ lửa 40 phút cùng cà rốt tới khi bò mềm dẻo.", 40),
                    RecipeStepItem(3, "Thưởng thức bánh mì bò kho", "Múc bò kho đậm đà thơm lừng ra tô rắc húng giỗi, chấm cùng 60g bánh mì đặc ruột giòn rụm nạp năng lượng.", 2)
                )
                val tip = "Ninh nạm bò với nước dừa tươi giúp thịt bò mềm béo bùi và nước sốt bò kho có vị ngọt thanh tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Xôi mặn thập cẩm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Xôi nếp", 200.0, "g", IngredientCalorieTable.calculateCalories("Xôi nếp", 200.0)),
                    IngredientItem("Lạp xưởng", 30.0, "g", IngredientCalorieTable.calculateCalories("Lạp xưởng", 30.0)),
                    IngredientItem("Chà bông", 30.0, "g", IngredientCalorieTable.calculateCalories("Chà bông", 30.0)),
                    IngredientItem("Mỡ hành", 2.0, "g", IngredientCalorieTable.calculateCalories("Mỡ hành", 2.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Đồ xôi nếp dẻo thơm", "Đồ 200g xôi nếp trắng dẻo thơm rưới ít mỡ gà cho hạt xôi bóng mượt dẻo lâu.", 20),
                    RecipeStepItem(2, "Chiên lạp xưởng xắt mỏng", "Rán 30g lạp xưởng xắt mỏng trên chảo không mỡ tới khi lạp xưởng vàng thơm chín tới.", 5),
                    RecipeStepItem(3, "Bày hộp xôi mặn", "Đơm xôi nếp ra đĩa, xếp lạp xưởng, 30g chà bông, rưới mỡ hành thơm lừng thưởng thức bữa sáng năng lượng dồi dào.", 2)
                )
                val tip = "Rán lạp xưởng bằng nước thay vì dầu giúp lạp xưởng ra bớt mỡ mà vẫn mềm thơm không ngấy."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh cuốn nhân thịt chả lụa", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh phở", 250.0, "g", IngredientCalorieTable.calculateCalories("Bánh phở", 250.0)),
                    IngredientItem("Chả lụa", 70.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 70.0)),
                    IngredientItem("Thịt heo bằm", 70.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo bằm", 70.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Xào nhân thịt heo mộc nhĩ", "Phi thơm hành, xào 70g thịt heo bằm với mộc nhĩ hành tím chín thơm đậm đà gia vị.", 5),
                    RecipeStepItem(2, "Sắp xếp bánh cuốn", "Bày 250g bánh cuốn tráng mỏng mềm mượt lên đĩa cùng 70g chả lụa cắt miếng mỏng và hành phi.", 3),
                    RecipeStepItem(3, "Chan nước mắm thưởng thức", "Rưới 50ml nước mắm chua ngọt ấm nóng lên đĩa bánh cuốn, dùng kèm giá trần rau thơm tròn vị.", 2)
                )
                val tip = "Thêm tí mỡ hành phi giòn rụm lên đĩa bánh cuốn giúp tăng hương vị béo ngậy bắt miệng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Phở bắp bò gân", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh phở", 150.0, "g", IngredientCalorieTable.calculateCalories("Bánh phở", 150.0)),
                    IngredientItem("Bắp bò", 120.0, "g", IngredientCalorieTable.calculateCalories("Bắp bò", 120.0)),
                    IngredientItem("Gân bò", 50.0, "g", IngredientCalorieTable.calculateCalories("Gân bò", 50.0)),
                    IngredientItem("Nạm bò", 74.0, "g", IngredientCalorieTable.calculateCalories("Nạm bò", 74.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh gân bò mềm dẻo", "Ninh 50g gân bò trong nồi nước dùng béo 35 phút tới khi gân bò mềm dẻo trong ngần thơm phức.", 35),
                    RecipeStepItem(2, "Chần bánh phở và bắp bò", "Chần 150g bánh phở qua nước sôi vớt ra tô, xếp 120g bắp bò tái chín và gân bò mềm lên trên tô phở.", 3),
                    RecipeStepItem(3, "Chan nước dùng béo ngậy", "Chan nước dùng phở bò béo đậm đà sôi sùng sục vào tô, rắc hành lá tiêu đen thưởng thức tô phở bắp bò gân.", 2)
                )
                val tip = "Gân bò ninh đủ thời gian sẽ tạo độ dẻo quánh bùi béo tự nhiên mà không bị dai cứng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún bò Huế giò heo chả", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 150.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 150.0)),
                    IngredientItem("Khoanh giò heo", 120.0, "g", IngredientCalorieTable.calculateCalories("Khoanh giò heo", 120.0)),
                    IngredientItem("Chả lụa", 139.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 139.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh khoanh giò heo sả ớt", "Ninh 120g khoanh giò heo trong nước dùng sả ớt mắm ruốc Huế 35 phút tới khi da giò heo mềm ngậy.", 35),
                    RecipeStepItem(2, "Chần bún sợi to", "Chần 150g bún tươi sợi to qua nước sôi cho vào tô sứ sâu lòng, xếp khoanh giò heo và 100g chả lên tô.", 3),
                    RecipeStepItem(3, "Chan nước bún bò Huế", "Chan nước dùng bún bò Huế đỏ cam thơm nức mùi sả mắm ruốc, rắc rau húng hành tây ăn bùng vị.", 2)
                )
                val tip = "Nước dùng bún bò Huế phải ninh sả đập dập kĩ và nêm mắm ruốc Huế chuẩn vị mới tạo độ đậm đà đặc trưng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh mì xíu mại trứng muối", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Xíu mại heo", 120.0, "g", IngredientCalorieTable.calculateCalories("Xíu mại heo", 120.0)),
                    IngredientItem("Bánh mì", 60.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì", 60.0)),
                    IngredientItem("Trứng muối", 45.0, "g", IngredientCalorieTable.calculateCalories("Trứng muối", 45.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Hấp xíu mại trứng muối", "Vo 120g thịt heo bằm dồn nhân 1 quả trứng muối ở giữa rồi đem hấp cách thủy 15 phút tới khi viên xíu mại chín mọng.", 15),
                    RecipeStepItem(2, "Sốt cà chua đậm đà", "Nấu nước sốt cà chua sền sệt, thả các viên xíu mại trứng muối vào rim nhẹ 5 phút ngấm vị.", 5),
                    RecipeStepItem(3, "Kẹp bánh mì dùng bữa", "Xẻ 60g bánh mì giòn rụm kẹp xíu mại trứng muối bùi béo, rưới sốt cà chua ớt cay nồng thưởng thức bữa sáng.", 2)
                )
                val tip = "Bọc nhân trứng muối bên trong viên xíu mại giúp trứng muối không bị khô mà vẫn giữ vị bùi ngậy tan chảy."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 11 ----
            name.contains("Xôi xéo hành phi", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Xôi nếp", 180.0, "g", IngredientCalorieTable.calculateCalories("Xôi nếp", 180.0)),
                    IngredientItem("Đậu xanh", 50.0, "g", IngredientCalorieTable.calculateCalories("Đậu xanh", 50.0)),
                    IngredientItem("Chà bông", 15.0, "g", IngredientCalorieTable.calculateCalories("Chà bông", 15.0)),
                    IngredientItem("Mỡ hành", 3.0, "g", IngredientCalorieTable.calculateCalories("Mỡ hành", 3.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Đồ xôi nếp vàng nghệ", "Nấu 180g xôi nếp dẻo thơm ngâm ít nghệ cho hạt xôi chín vàng mượt mà tơi xốp.", 20),
                    RecipeStepItem(2, "Nắm đậu xanh bào mỏng", "Ninh 50g đậu xanh giã nhuyễn nắm thành viên chặt rồi bào mỏng phủ lên đĩa xôi nếp.", 15),
                    RecipeStepItem(3, "Bày xôi xéo chà bông", "Rắc 15g chà bông, 3g mỡ hành phi giòn thơm ngậy lên mặt xôi xéo thưởng thức bữa sáng năng lượng dồi dào.", 2)
                )
                val tip = "Bào mỏng lớp đậu xanh bùi ngậy phủ kín mặt xôi nếp tạo vị thơm bùi đặc trưng chuẩn xôi xéo Hà Nội."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún riêu giò heo đầy đủ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 150.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 150.0)),
                    IngredientItem("Khoanh giò heo", 120.0, "g", IngredientCalorieTable.calculateCalories("Khoanh giò heo", 120.0)),
                    IngredientItem("Riêu cua", 60.0, "g", IngredientCalorieTable.calculateCalories("Riêu cua", 60.0)),
                    IngredientItem("Đậu hũ chiên", 36.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ chiên", 36.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh giò heo ngọt nước", "Ninh 120g khoanh giò heo cùng riêu cua trong 30 phút cho giò béo ngậy mềm giòn ngấm vị.", 30),
                    RecipeStepItem(2, "Chần bún tươi tô lớn", "Chần 150g bún tươi qua nước sôi cho vào tô sứ lớn, xếp giò heo, 60g riêu cua và 36g đậu hũ chiên.", 3),
                    RecipeStepItem(3, "Chan nước riêu cua béo", "Chan nước dùng cua đồng đỏ ươm đậm đà vào tô bún riêu giò heo, rắc hành ngò thưởng thức nóng hổi.", 2)
                )
                val tip = "Ninh giò heo lửa vừa giúp nước dùng bún riêu béo đậm đà mà không bị đục màu."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Hủ tiếu mì tôm mực", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh phở", 150.0, "g", IngredientCalorieTable.calculateCalories("Bánh phở", 150.0)),
                    IngredientItem("Tôm tươi", 80.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 80.0)),
                    IngredientItem("Mực tươi", 80.0, "g", IngredientCalorieTable.calculateCalories("Mực tươi", 80.0)),
                    IngredientItem("Chả lụa", 197.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 197.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc tôm mực tươi", "Trụng 80g tôm sú và 80g mực tươi qua nước sôi có gừng sả tới khi chín giòn ngọt.", 5),
                    RecipeStepItem(2, "Chần hủ tiếu mì", "Chần 150g hủ tiếu mì sợi dai qua nước sôi vớt ra tô sứ lớn rưới ít mỡ tỏi thơm.", 3),
                    RecipeStepItem(3, "Chan nước lèo hải sản", "Xếp tôm sú, mực tươi và 197g chả lụa cắt miếng lên tô, chan nước lèo ngọt xương đun sôi sùng sục.", 2)
                )
                val tip = "Trụng hải sản nhanh trong nước sôi gừng sả giúp tôm mực giòn ngọt sần sật không bị dai cứng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh chưng rán kẹp giò thủ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh chưng", 150.0, "g", IngredientCalorieTable.calculateCalories("Bánh chưng", 150.0)),
                    IngredientItem("Giò thủ", 60.0, "g", IngredientCalorieTable.calculateCalories("Giò thủ", 60.0)),
                    IngredientItem("Chả lụa", 103.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 103.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Cắt bánh chưng miếng", "Cắt 150g bánh chưng thành các miếng dẹp vuông đều chuẩn bị rán giòn.", 3),
                    RecipeStepItem(2, "Rán bánh chưng giòn rụm", "Ép bánh chưng rán trên chảo nóng không dầu tới khi hai mặt vỏ bánh chưng vàng giòn rụm béo thơm.", 10),
                    RecipeStepItem(3, "Kẹp giò thủ dùng bữa", "Bày bánh chưng rán ra đĩa ăn kèm 60g giò thủ giòn sật và 103g chả lụa chấm chút nước mắm tiêu.", 2)
                )
                val tip = "Rán bánh chưng lửa vừa và dặm nhẹ bánh giúp bánh chưng giòn tan mặt ngoài mà vỏ bên trong vẫn dẻo quánh."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh canh mọc cua giò heo", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh canh", 150.0, "g", IngredientCalorieTable.calculateCalories("Bánh canh", 150.0)),
                    IngredientItem("Khoanh giò heo", 100.0, "g", IngredientCalorieTable.calculateCalories("Khoanh giò heo", 100.0)),
                    IngredientItem("Mọc nạc", 60.0, "g", IngredientCalorieTable.calculateCalories("Mọc nạc", 60.0)),
                    IngredientItem("Chả lụa", 36.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 36.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh giò heo mọc cua", "Ninh 100g khoanh giò heo béo ngậy 30 phút, tiếp đó thả 60g mọc nạc cua vào đun sôi tới khi mọc nổi lên.", 30),
                    RecipeStepItem(2, "Nấu nước lèo bánh canh", "Cho 150g sợi bánh canh bột lọc vào nồi nước lèo sệt đun nhẹ 3 phút cho sợi bánh canh thấm vị.", 3),
                    RecipeStepItem(3, "Múc tô bánh canh", "Múc bánh canh, khoanh giò heo, mọc cua và 36g chả lụa ra tô sứ, rắc hành ngò tiêu cay thưởng thức nóng.", 2)
                )
                val tip = "Nấu sợi bánh canh bột lọc trực tiếp trong nồi nước lèo giúp nước dùng sánh ngậy vừa vị."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Miến gà đùi chặt cay", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Miến dong", 120.0, "g", IngredientCalorieTable.calculateCalories("Miến dong", 120.0)),
                    IngredientItem("Đùi gà", 100.0, "g", IngredientCalorieTable.calculateCalories("Đùi gà", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc chặt đùi gà", "Luộc 100g đùi gà góc tư tới khi chín tới, vớt ra ngâm nước đá rồi chặt miếng vừa ăn thơm mọng.", 15),
                    RecipeStepItem(2, "Chần miến dong", "Chần 120g miến dong qua nước dùng gà đang sôi bùng cho miến dẻo dai rồi vớt ra tô sứ.", 2),
                    RecipeStepItem(3, "Chan nước miến gà cay", "Xếp đùi gà chặt lên miến dong, chan nước dùng gà béo ngậy thêm ớt cay xắt lát rắc hành răm thơm lừng.", 2)
                )
                val tip = "Chặt đùi gà miếng to sau khi ngâm đá giúp thịt gà săn chắc da giòn béo ngậy."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm gà chiên mắm bơ tỏi", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Đùi gà góc tư", 200.0, "g", IngredientCalorieTable.calculateCalories("Đùi gà góc tư", 200.0)),
                    IngredientItem("Bơ lạt", 20.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 20.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chiên giòn đùi gà", "Ướp 200g đùi gà góc tư với chút gia vị, chiên ngập dầu tới khi da gà vàng rụm giòn tan.", 15),
                    RecipeStepItem(2, "Sốt bơ tỏi nước mắm", "Đun chảy 20g bơ lạt phi thơm tỏi băm, cho nước mắm đường sền sệt rồi trút đùi gà chiên vào đảo đều.", 5),
                    RecipeStepItem(3, "Thưởng thức cơm gà chiên", "Múc đùi gà chiên mắm bơ tỏi béo ngậy thơm nức ra đĩa ăn kèm 200g cơm trắng dẻo thơm và dưa leo.", 2)
                )
                val tip = "Đảo đùi gà trên sốt bơ tỏi lửa lớn giúp sốt mắm bơ áo đều lớp da gà giòn rụm bắt vị."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm sườn bì chả đặc biệt", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Sườn nướng", 120.0, "g", IngredientCalorieTable.calculateCalories("Sườn nướng", 120.0)),
                    IngredientItem("Bì heo", 40.0, "g", IngredientCalorieTable.calculateCalories("Bì heo", 40.0)),
                    IngredientItem("Chả trứng", 50.0, "g", IngredientCalorieTable.calculateCalories("Chả trứng", 50.0)),
                    IngredientItem("Mỡ hành", 3.0, "g", IngredientCalorieTable.calculateCalories("Mỡ hành", 3.0)),
                    IngredientItem("Nước mắm chua ngọt", 68.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 68.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nướng sườn đậm vị", "Nướng 120g sườn nướng cốt lết ướp mật ong trên bếp vỉ tới khi sườn nướng chín vàng sém cạnh.", 15),
                    RecipeStepItem(2, "Hấp chả trứng bì heo", "Hấp 50g chả trứng thịt băm vàng ươm và trộn 40g bì heo rắc thính thơm dẻo.", 15),
                    RecipeStepItem(3, "Bày đĩa cơm sườn đặc biệt", "Đơm 200g cơm trắng ra đĩa, xếp sườn nướng, bì heo, chả trứng, rưới mỡ hành thơm ngậy và chan mắm chua ngọt.", 2)
                )
                val tip = "Quết thêm nước mắm mật ong trong lúc nướng sườn giúp miếng sườn nướng bóng đẹp và đậm đà hơn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm thịt heo quay giòn rụm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Thịt heo quay", 150.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo quay", 150.0)),
                    IngredientItem("Trứng gà", 30.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 30.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chặt thịt heo quay", "Chặt 150g thịt heo quay giòn rụm thành từng miếng vừa ăn béo thơm da giòn.", 3),
                    RecipeStepItem(2, "Kho trứng mặn ngọt", "Ninh 1 quả trứng gà luộc 30g trong nước mắm dừa mặn ngọt tới khi lòng trắng trứng kho đượm màu.", 15),
                    RecipeStepItem(3, "Dùng đĩa cơm thịt quay", "Xới 200g cơm trắng ra đĩa, xếp thịt heo quay giòn rụm cùng trứng kho rưới nước sốt kho đậm đà.", 2)
                )
                val tip = "Thịt heo quay da giòn nổ rụm kết hợp nước sốt trứng kho đậm đà là cặp đôi tăng cân cực ngon miệng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún mắm miền Tây", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún tươi", 150.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 150.0)),
                    IngredientItem("Tôm tươi", 80.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 80.0)),
                    IngredientItem("Mực tươi", 80.0, "g", IngredientCalorieTable.calculateCalories("Mực tươi", 80.0)),
                    IngredientItem("Thịt heo quay", 100.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo quay", 100.0)),
                    IngredientItem("Mắm cá linh", 113.0, "g", IngredientCalorieTable.calculateCalories("Mắm cá linh", 113.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nấu nước lèo mắm cá linh", "Nấu 113g mắm cá linh lọc lấy nước cốt ninh với sả đập dập và nước dừa tươi cho thơm nức đậm đà.", 20),
                    RecipeStepItem(2, "Sơ chế hải sản thịt quay", "Trụng 80g tôm sú, 80g mực tươi vào nồi nước lèo chín tới và chặt 100g thịt heo quay thành miếng vừa.", 5),
                    RecipeStepItem(3, "Chan tô bún mắm", "Chần 150g bún tươi cho vào tô sứ lớn, xếp tôm, mực, thịt heo quay và eggplant rau đắng chan nước lèo mắm nóng.", 2)
                )
                val tip = "Lọc mắm cá linh thật kỹ và ninh sả đập dập giúp nước lèo bún mắm thơm đậm đà không cặn mắm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 12 ----
            name.contains("Cơm xào bò lúc lắc", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 180.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 180.0)),
                    IngredientItem("Thịt bò", 180.0, "g", IngredientCalorieTable.calculateCalories("Thịt bò", 180.0)),
                    IngredientItem("Khoai tây chiên", 100.0, "g", IngredientCalorieTable.calculateCalories("Khoai tây chiên", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp bò lúc lắc", "Cắt 180g thịt bò thăn thành khối vuông 2cm, ướp dầu hàu, tỏi băm và bơ lạt 15 phút ngấm sâu vị.", 5),
                    RecipeStepItem(2, "Chiên khoai tây vàng giòn", "Chiên 100g khoai tây chiên trên chảo ngập dầu nóng tới khi khoai tây vàng giòn vớt ra ráo dầu.", 8),
                    RecipeStepItem(3, "Xào bò lúc lắc lửa lớn", "Xào thịt bò lửa lớn cùng ớt chuông củ hành đảo nhanh trong 3 phút, ăn kèm 180g cơm trắng và khoai chiên.", 3)
                )
                val tip = "Xào bò lúc lắc trên lửa cực lớn và đảo chảo nhanh giúp thịt bò xém cạnh thơm phức mà bên trong mềm mọng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm cá lóc chiên xù", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Cá lóc", 180.0, "g", IngredientCalorieTable.calculateCalories("Cá lóc", 180.0)),
                    IngredientItem("Nước mắm chua ngọt", 305.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 305.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Tẩm bột chiên cá lóc", "Cắt 180g phi lê cá lóc miếng vừa, lăn qua bột chiên xù rồi đem chiên vàng giòn rụm ráo dầu.", 10),
                    RecipeStepItem(2, "Sốt chua ngọt sền sệt", "Phi thơm tỏi ớt băm cùng cà chua dứa nhuyễn, nấu 305g xốt chua ngọt mặn mặn đậm đà sền sệt.", 5),
                    RecipeStepItem(3, "Rưới sốt dùng cơm", "Bày cá lóc chiên xù ra đĩa cùng 200g cơm trắng nóng hổi, rưới xốt chua ngọt béo thơm lên thưởng thức.", 2)
                )
                val tip = "Chiên cá lóc ngập dầu ở nhiệt độ cao giúp lớp bột xù giòn tan mà cá vẫn giữ độ ẩm mọng ngọt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Mì xào giòn hải sản", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Mì vàng", 120.0, "g", IngredientCalorieTable.calculateCalories("Mì vàng", 120.0)),
                    IngredientItem("Tôm tươi", 90.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 90.0)),
                    IngredientItem("Mực tươi", 90.0, "g", IngredientCalorieTable.calculateCalories("Mực tươi", 90.0)),
                    IngredientItem("Bơ lạt", 60.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 60.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chiên vắt mì giòn rụm", "Thả 120g vắt mì vàng vào chảo dầu nóng chiên phồng xốp giòn rụm hai mặt rồi vớt ra ráo dầu.", 5),
                    RecipeStepItem(2, "Xào hải sản rau củ", "Xào 90g tôm tươi và 90g mực tươi cùng rau cải súp lơ đảo lửa lớn nêm dầu hàu sốt sánh mịn.", 5),
                    RecipeStepItem(3, "Rưới sốt hải sản mì giòn", "Trút hỗn hợp sốt hải sản nóng hổi lên vắt mì xào giòn thơm nức, thưởng thức độ giòn xốp mềm mại tuyệt ngon.", 2)
                )
                val tip = "Trút sốt hải sản nóng sền sệt lên mì giòn right trước khi ăn để sợi mì vừa giòn vừa mềm ngấm vị."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm đùi vịt quay", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Thịt heo quay", 150.0, "g", IngredientCalorieTable.calculateCalories("Thịt heo quay", 150.0)),
                    IngredientItem("Nước mắm chua ngọt", 100.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 100.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chặt đùi vịt quay", "Chặt 200g đùi vịt quay da giòn rụm béo thơm thành từng miếng vừa ăn.", 3),
                    RecipeStepItem(2, "Nấu xốt tiêu đen thơm nức", "Phi thơm tỏi hành băm cùng 100g sốt tiêu đen đun sền sệt dậy vị cay nồng thơm nức.", 5),
                    RecipeStepItem(3, "Thưởng thức cơm vịt quay", "Đơm 200g cơm trắng dẻo ra đĩa, xếp đùi vịt quay lên bên cạnh rưới xốt tiêu đen thơm béo dùng nóng.", 2)
                )
                val tip = "Rưới xốt tiêu đen ấm nóng lên thịt vịt quay giúp thịt vịt thơm ngậy và da vịt đậm đà hơn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bún đậu mắm tôm đặc biệt nem chua", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bún lá", 180.0, "g", IngredientCalorieTable.calculateCalories("Bún lá", 180.0)),
                    IngredientItem("Đậu hũ chiên", 100.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ chiên", 100.0)),
                    IngredientItem("Chả cốm", 80.0, "g", IngredientCalorieTable.calculateCalories("Chả cốm", 80.0)),
                    IngredientItem("Thịt ba chỉ", 72.0, "g", IngredientCalorieTable.calculateCalories("Thịt ba chỉ", 72.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chiên giòn chả cốm nem chua", "Chiên 100g đậu hũ non và 80g chả cốm trên chảo dầu nóng cho tới khi vỏ ngoài chín vàng rụm.", 8),
                    RecipeStepItem(2, "Pha mắm tôm đánh bông", "Đánh mắm tôm với chanh tươi, đường và rượu trắng rồi rưới ít mỡ nóng xèo xèo dậy mùi thơm.", 3),
                    RecipeStepItem(3, "Bày mẹt bún đậu đặc biệt", "Bày 180g bún lá, đậu hũ chiên, chả cốm, 72g thịt luộc ra mẹt cùng rau sống dưa leo chấm mắm tôm ngon sảng khoái.", 2)
                )
                val tip = "Chiên chả cốm và đậu hũ giòn nóng hổi ăn ngay với mắm tôm bọt mịn là trải nghiệm ẩm thực tuyệt vời."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm cari gà béo ngậy", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Thịt gà ta", 180.0, "g", IngredientCalorieTable.calculateCalories("Thịt gà ta", 180.0)),
                    IngredientItem("Nước cốt dừa", 100.0, "g", IngredientCalorieTable.calculateCalories("Nước cốt dừa", 100.0)),
                    IngredientItem("Khoai tây", 17.0, "g", IngredientCalorieTable.calculateCalories("Khoai tây", 17.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp thịt gà cari", "Ướp 180g thịt gà ta với bột cari gia vị tỏi sả băm trong 20 phút cho ngấm vàng rộm.", 20),
                    RecipeStepItem(2, "Nấu cari gà cốt dừa", "Xào săn gà, trút 17g khoai tây bở cùng 100ml nước cốt dừa vào ninh đun lửa nhỏ 25 phút sánh dẻo.", 25),
                    RecipeStepItem(3, "Bày đĩa cơm cari", "Múc cari gà béo ngậy nước cốt dừa thơm lừng ra tô, ăn kèm 200g cơm trắng dẻo thơm tốn cơm vô cùng.", 2)
                )
                val tip = "Ninh khoai tây bở mềm trong cari giúp nước sốt cari gà có độ sánh mịn dẻo bùi tự nhiên."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm chiên dương châu", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Lạp xưởng", 60.0, "g", IngredientCalorieTable.calculateCalories("Lạp xưởng", 60.0)),
                    IngredientItem("Tôm tươi", 60.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 60.0)),
                    IngredientItem("Trứng gà", 50.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 50.0)),
                    IngredientItem("Bơ lạt", 27.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 27.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế lạp xưởng tôm", "Cắt hạt lựu 60g lạp xưởng chiên sơ, luộc chín 60g tôm tươi bóc vỏ cắt hạt lựu.", 5),
                    RecipeStepItem(2, "Chiên cơm vàng hạt", "Đập 1 quả trứng gà vào 200g cơm nguội trộn đều, đảo trên chảo lửa lớn cho hạt cơm săn khô vàng đẹp.", 5),
                    RecipeStepItem(3, "Trộn chiên hoàn thiện", "Trút lạp xưởng, tôm tươi và đậu hà lan vào chảo cơm chiên đảo đều tay 3 phút nêm vị vừa ăn.", 3)
                )
                val tip = "Trộn trứng gà trực tiếp vào cơm nguội trước khi chiên giúp từng hạt cơm được áo màu vàng ươm tơi xốp."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Lẩu thái hải sản", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Tôm tươi", 150.0, "g", IngredientCalorieTable.calculateCalories("Tôm tươi", 150.0)),
                    IngredientItem("Mực tươi", 120.0, "g", IngredientCalorieTable.calculateCalories("Mực tươi", 120.0)),
                    IngredientItem("Mì vàng", 120.0, "g", IngredientCalorieTable.calculateCalories("Mì vàng", 120.0)),
                    IngredientItem("Chả lụa", 273.0, "g", IngredientCalorieTable.calculateCalories("Chả lụa", 273.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế hải sản tươi", "Rửa sạch 150g tôm sú, 120g mực tươi cắt khoanh xếp lên đĩa cùng 120g mì vàng.", 5),
                    RecipeStepItem(2, "Nấu nước lẩu thái chua cay", "Đun sôi nước lẩu thái chua cay bùng vị sả ớt, riềng, lá chanh và cà chua chua ngọt đậm đà.", 10),
                    RecipeStepItem(3, "Nhúng hải sản dùng lẩu", "Nhúng tôm sú và mực tươi vào nồi lẩu đang sôi bùng, ăn kèm 120g mì vàng nạp năng lượng thịnh soạn.", 2)
                )
                val tip = "Lá chanh và riềng tươi đập dập là gia vị linh hồn tạo mùi thơm chua cay bùng nổ cho nước lẩu Thái."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Gà kho gừng nước cốt dừa", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt gà ta", 200.0, "g", IngredientCalorieTable.calculateCalories("Thịt gà ta", 200.0)),
                    IngredientItem("Nước cốt dừa", 50.0, "g", IngredientCalorieTable.calculateCalories("Nước cốt dừa", 50.0)),
                    IngredientItem("Cơm trắng", 250.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 250.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp gà gừng tươi", "Chặt 200g thịt gà ta thành miếng vừa ăn, ướp gừng thái sợi, nước mắm, tiêu trong 15 phút ngấm sâu vị.", 15),
                    RecipeStepItem(2, "Kho gà nước cốt dừa", "Phi thơm gừng tỏi, trút gà xào săn rồi đổ 50ml nước cốt dừa vào kho rim lửa nhỏ 20 phút tới khi sốt sánh ngậy.", 20),
                    RecipeStepItem(3, "Dùng cơm gà kho béo", "Múc gà kho gừng nước cốt dừa béo thơm đậm đà ra tô, ăn ngon miệng cùng 250g cơm trắng dẻo thơm.", 2)
                )
                val tip = "Kho gà hai lửa với nước cốt dừa giúp thịt gà thấm vị đậm đà béo ngậy mà da gà vẫn săn giòn."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bò lúc lắc khoai tây chiên bơ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt bò thăn", 180.0, "g", IngredientCalorieTable.calculateCalories("Thịt bò thăn", 180.0)),
                    IngredientItem("Khoai tây chiên", 100.0, "g", IngredientCalorieTable.calculateCalories("Khoai tây chiên", 100.0)),
                    IngredientItem("Bơ lạt", 30.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 30.0)),
                    IngredientItem("Dưa leo", 26.0, "g", IngredientCalorieTable.calculateCalories("Dưa leo", 26.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp bò lúc lắc", "Thái 180g thịt bò thăn thành khối vuông, ướp tỏi băm, tiêu đen và dầu hàu trong 15 phút.", 5),
                    RecipeStepItem(2, "Chiên khoai tây chiên", "Chiên 100g khoai tây chiên ngập dầu giòn rụm vàng ươm vớt ra đĩa ráo mỡ.", 8),
                    RecipeStepItem(3, "Xào bò bơ tỏi lửa lớn", "Đun chảy 30g bơ lạt xào bò lúc lắc lửa lớn cùng ớt chuông củ hành đảo 3 phút, ăn kèm khoai tây chiên.", 3)
                )
                val tip = "Xào thịt bò với bơ lạt ở nhiệt độ cao giúp thịt bò bóng ngậy, bùi béo và thơm nức vị bơ tỏi."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 13 ----
            name.contains("Cơm đuôi bò hầm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Đuôi bò", 200.0, "g", IngredientCalorieTable.calculateCalories("Đuôi bò", 200.0)),
                    IngredientItem("Đậu ngự", 80.0, "g", IngredientCalorieTable.calculateCalories("Đậu ngự", 80.0)),
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Nước mắm chua ngọt", 32.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 32.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế đuôi bò", "Chặt 200g đuôi bò thành khúc vừa ăn, chần qua nước sôi gừng sả rửa sạch cho hết mùi hôi.", 5),
                    RecipeStepItem(2, "Hầm đuôi bò đậu ngự", "Ninh đuôi bò với 800ml nước dừa tươi trong 45 phút, trút 80g đậu ngự và cà rốt vào ninh tiếp 15 phút tới khi chín mềm.", 45),
                    RecipeStepItem(3, "Dùng cơm đuôi bò hầm", "Múc đuôi bò hầm đậu ngự bùi béo ngọt thanh ra tô, rưới nước hầm ngậy vị lên 200g cơm trắng nóng hổi.", 2)
                )
                val tip = "Chần đuôi bò với nước sôi gừng sả trước khi hầm giúp nước hầm béo trong và hoàn toàn khử sạch mùi hôi."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm sườn cừu áp chảo", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Sườn cừu", 200.0, "g", IngredientCalorieTable.calculateCalories("Sườn cừu", 200.0)),
                    IngredientItem("Khoai tây chiên", 50.0, "g", IngredientCalorieTable.calculateCalories("Khoai tây chiên", 50.0)),
                    IngredientItem("Cơm trắng", 180.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 180.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp sườn cừu tươi", "Ướp 200g sườn cừu với lá hương thảo, tỏi băm, tiêu đen và muối biển trong 15 phút ngấm thơm.", 5),
                    RecipeStepItem(2, "Áp chảo sườn cừu bơ tỏi", "Đun chảy 20g bơ lạt trên chảo nóng, áp chảo sườn cừu lửa lớn mỗi mặt 3 phút tới khi sườn cừu chín xém cạnh bơ tỏi.", 6),
                    RecipeStepItem(3, "Dùng đĩa cơm sườn cừu", "Bày sườn cừu áp chảo bơ tỏi ra đĩa ăn kèm khoai tây chiên và 180g cơm trắng dẻo ngon thượng hạng.", 2)
                )
                val tip = "Áp chảo sườn cừu lửa lớn cùng lá hương thảo giúp khóa trọn vị ngọt tự nhiên và tạo mùi thơm quyến rũ."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Lẩu riêu cua bắp bò", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bắp bò", 150.0, "g", IngredientCalorieTable.calculateCalories("Bắp bò", 150.0)),
                    IngredientItem("Khoanh giò heo", 120.0, "g", IngredientCalorieTable.calculateCalories("Khoanh giò heo", 120.0)),
                    IngredientItem("Riêu cua", 60.0, "g", IngredientCalorieTable.calculateCalories("Riêu cua", 60.0)),
                    IngredientItem("Bún tươi", 150.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 150.0)),
                    IngredientItem("Đậu hũ chiên", 37.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ chiên", 37.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ninh khoanh giò heo", "Ninh 120g khoanh giò heo trong nước dùng cua đồng 35 phút cho thịt giò mềm béo ngậy.", 35),
                    RecipeStepItem(2, "Nấu nước lẩu riêu cua", "Thả 60g riêu cua cùng 37g đậu hũ chiên vào nồi lẩu đun sôi bùng nêm giấm nếp chua thanh.", 5),
                    RecipeStepItem(3, "Nhúng bắp bò dùng lẩu", "Nhúng 150g bắp bò thái mỏng vào nồi lẩu riêu cua đang sôi, ăn kèm 150g bún tươi nạp calo tràn đầy.", 2)
                )
                val tip = "Thêm chút giấm nếp chua dịu vào nồi lẩu riêu cua giúp gạch cua đóng mảng chắc và nước lẩu thanh dịu."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm thịt kho trứng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt ba chỉ", 180.0, "g", IngredientCalorieTable.calculateCalories("Thịt ba chỉ", 180.0)),
                    IngredientItem("Trứng gà", 100.0, "g", IngredientCalorieTable.calculateCalories("Trứng gà", 100.0)),
                    IngredientItem("Cơm trắng", 120.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 120.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế thịt ba chỉ", "Cắt 180g thịt ba chỉ thành khối vuông lớn, luộc sơ qua nước sôi rồi ướp nước mắm tiêu.", 5),
                    RecipeStepItem(2, "Kho thịt ba chỉ trứng gà", "Thắng nước màu dừa, cho thịt ba chỉ đảo săn rồi trút 2 quả trứng gà luộc và nước dừa vào kho rim 30 phút.", 30),
                    RecipeStepItem(3, "Thưởng thức mâm cơm kho", "Múc thịt kho ba chỉ béo ngậy cùng 2 quả trứng kho ra dĩa, rưới nước kho lên 120g cơm trắng nóng hổi.", 2)
                )
                val tip = "Kho thịt hai lửa với nước dừa xiêm giúp miếng thịt ba chỉ dẻo quánh béo ngậy lòng đỏ trứng bùi thơm."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Mì ý xốt bò bằm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh phở", 150.0, "g", IngredientCalorieTable.calculateCalories("Bánh phở", 150.0)),
                    IngredientItem("Thịt bò", 150.0, "g", IngredientCalorieTable.calculateCalories("Thịt bò", 150.0)),
                    IngredientItem("Phô mai sợi", 50.0, "g", IngredientCalorieTable.calculateCalories("Phô mai sợi", 50.0)),
                    IngredientItem("Bơ lạt", 22.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 22.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Luộc mì ý Al Dente", "Luộc 150g mì ý trong nồi nước sôi thêm chút muối trong 9 phút tới khi mì chín tới dẻo giòn ráo nước.", 9),
                    RecipeStepItem(2, "Nấu xốt bò bằm cà chua", "Phi thơm tỏi, xào 150g thịt bò bằm với sốt cà chua nhuyễn ninh đun nhỏ lửa 10 phút sánh đậm.", 10),
                    RecipeStepItem(3, "Phủ phô mai sợi dùng mì", "Trút mì ý ra dĩa ô tô, rưới xốt bò bằm nóng hổi lên trên rồi rắc 50g phô mai sợi tan chảy béo ngậy.", 2)
                )
                val tip = "Giữ lại nửa vá nước luộc mì ý cho vào xốt bò bằm giúp sốt cà chua hòa quyện bám đều sợi mì."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm chả giò hải sản", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Chả giò", 150.0, "g", IngredientCalorieTable.calculateCalories("Chả giò", 150.0)),
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Nước mắm chua ngọt", 135.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 135.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chiên chả giò giòn rụm", "Thả 150g chả giò hải sản lăn bột chiên xù vào chảo dầu nóng chiên tới khi vỏ chín vàng rụm vớt ráo mỡ.", 8),
                    RecipeStepItem(2, "Thái chả giò miếng vừa", "Thái chả giò chiên xù thành các khoanh vừa ăn béo thơm nhân hải sản tôm mực băm.", 3),
                    RecipeStepItem(3, "Bày đĩa cơm chả giò", "Đơm 200g cơm trắng dẻo ra đĩa, xếp chả giò chiên xù ra bên cạnh, rưới xốt bơ trứng béo ngậy chấm mắm chua ngọt.", 2)
                )
                val tip = "Chiên chả giò ngập dầu trên lửa vừa giúp vỏ ngoài giòn xốp mà nhân hải sản bên trong vẫn mọng ngọt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Lẩu dê hầm thuốc bắc", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Thịt dê", 200.0, "g", IngredientCalorieTable.calculateCalories("Thịt dê", 200.0)),
                    IngredientItem("Bún tươi", 150.0, "g", IngredientCalorieTable.calculateCalories("Bún tươi", 150.0)),
                    IngredientItem("Đậu hũ chiên", 100.0, "g", IngredientCalorieTable.calculateCalories("Đậu hũ chiên", 100.0)),
                    IngredientItem("Nước mắm chua ngọt", 89.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 89.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế khử mùi thịt dê", "Chặt 200g thịt dê thành miếng vuông, bóp rượu gừng rửa sạch khử hoàn toàn mùi hôi của dê.", 5),
                    RecipeStepItem(2, "Hầm lẩu dê thuốc bắc", "Ninh thịt dê với 1 lít nước dùng vị thuốc bắc đẳng sâm táo đỏ trong 40 phút tới khi thịt dê mềm thơm bùi.", 40),
                    RecipeStepItem(3, "Nhúng bún tươi dùng lẩu", "Múc lẩu dê hầm thuốc bắc ra bếp cồn đun sôi bùng, ăn kèm 150g bún tươi và 100g đậu hũ chiên béo bổ.", 2)
                )
                val tip = "Khử mùi thịt dê bằng rượu gừng đập dập trước khi hầm giúp món lẩu dê thơm nức vị thuốc bắc."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm cá tẩm bột chiên bơ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cá lóc", 180.0, "g", IngredientCalorieTable.calculateCalories("Cá lóc", 180.0)),
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Bơ lạt", 40.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 40.0)),
                    IngredientItem("Nước mắm chua ngọt", 48.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 48.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Tẩm bột chiên giòn cá", "Tẩm 180g phi lê cá qua lớp bột chiên giòn, đem chiên ngập dầu tới khi mặt ngoài cá chín vàng rụm.", 8),
                    RecipeStepItem(2, "Sốt bơ cay ngậy béo", "Đun chảy 40g bơ lạt phi thơm tỏi băm ớt sa tế, trút cá chiên giòn vào đảo nhẹ cho sốt bơ cay phủ đều.", 4),
                    RecipeStepItem(3, "Dùng bữa cơm cá chiên bơ", "Bày cá tẩm bột chiên bơ cay thơm nức ra đĩa cùng 200g cơm trắng dẻo ngọt, rưới sốt bơ béo dùng nóng.", 2)
                )
                val tip = "Áo cá tẩm bột với sốt bơ cay ngay khi vừa vớt chiên giúp cá giữ nguyên độ giòn béo thơm phức."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Cơm canh sườn heo hầm", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Sườn heo", 180.0, "g", IngredientCalorieTable.calculateCalories("Sườn heo", 180.0)),
                    IngredientItem("Hạt sen tươi", 60.0, "g", IngredientCalorieTable.calculateCalories("Hạt sen tươi", 60.0)),
                    IngredientItem("Cơm trắng", 200.0, "g", IngredientCalorieTable.calculateCalories("Cơm trắng", 200.0)),
                    IngredientItem("Nước mắm chua ngọt", 77.0, "g", IngredientCalorieTable.calculateCalories("Nước mắm chua ngọt", 77.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế sườn heo và hạt sen", "Rửa 180g sườn heo chần nước sôi, rửa sạch 60g hạt sen tươi bỏ tâm sen và củ cải trắng cắt khối.", 5),
                    RecipeStepItem(2, "Hầm canh sườn heo hạt sen", "Ninh sườn heo trong 800ml nước 25 phút, cho hạt sen tươi cùng củ cải trắng vào ninh tiếp 15 phút mềm bở.", 25),
                    RecipeStepItem(3, "Dùng cơm canh sườn hạt sen", "Múc canh sườn heo hầm hạt sen ngọt thanh bùi béo ra tô lớn, ăn cùng 200g cơm trắng dẻo ấm bụng.", 2)
                )
                val tip = "Hầm hạt sen tươi cùng sườn heo giúp nước canh ngọt lịm tự nhiên và hạt sen dẻo bở an thần."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Chè chuối nước cốt dừa", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Chuối chín", 150.0, "g", IngredientCalorieTable.calculateCalories("Chuối chín", 150.0)),
                    IngredientItem("Nước cốt dừa", 80.0, "g", IngredientCalorieTable.calculateCalories("Nước cốt dừa", 80.0)),
                    IngredientItem("Đường thốt nốt", 25.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 25.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Ướp chuối sứ chín", "Thái 150g chuối sứ chín dẻo thành các lát xéo, ướp với 25g đường thốt nốt và chút muối 15 phút.", 15),
                    RecipeStepItem(2, "Nấu chè chuối cốt dừa", "Đun sôi chuối ướp đường với 400ml nước và bột báng 10 phút, tiếp tục đổ 80ml nước cốt dừa đun bùng nhẹ.", 10),
                    RecipeStepItem(3, "Múc chè thưởng thức", "Múc chè chuối dẻo thơm sánh mịn ra chén, rắc đậu phụng rang béo ngậy lên trên thưởng thức nóng lạnh.", 2)
                )
                val tip = "Ướp chuối sứ với đường trước khi nấu giúp miếng chuối giữ độ dẻo ngọt và không bị chát."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            // ---- BATCH 14 ----
            name.contains("Sữa tươi nguyên kem & bánh quy bơ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Sữa tươi nguyên kem", 300.0, "g", IngredientCalorieTable.calculateCalories("Sữa tươi nguyên kem", 300.0)),
                    IngredientItem("Bánh mì", 80.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì", 80.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Rót sữa tươi nguyên kem", "Rót 300ml sữa tươi nguyên kem thơm béo dồi dào dinh dưỡng ra ly thủy tinh lớn.", 2),
                    RecipeStepItem(2, "Sắp xếp bánh quy bơ", "Xếp 80g bánh quy bơ vàng rụm béo thơm ra dĩa nhỏ bên cạnh ly sữa tươi nguyên kem.", 2),
                    RecipeStepItem(3, "Thưởng thức bữa phụ năng lượng", "Chấm từng chiếc bánh quy bơ thơm ngậy vào ly sữa tươi nguyên kem thưởng thức bữa phụ bổ sung calo dồi dào.", 2)
                )
                val tip = "Bữa phụ nhanh gọn kết hợp sữa tươi nguyên kem và bánh quy bơ giúp nạp calo dồi dào tức thì."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sinh tố bơ dừa sáp", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Dừa sáp", 100.0, "g", IngredientCalorieTable.calculateCalories("Dừa sáp", 100.0)),
                    IngredientItem("Quả bơ sáp", 100.0, "g", IngredientCalorieTable.calculateCalories("Quả bơ sáp", 100.0)),
                    IngredientItem("Sữa đặc", 20.0, "g", IngredientCalorieTable.calculateCalories("Sữa đặc", 20.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Nạo bơ sáp và dừa sáp", "Nạo trọn 100g dừa sáp dẻo quánh và 100g quả bơ sáp xanh dẻo mịn bỏ hạt cho vào máy xay.", 3),
                    RecipeStepItem(2, "Xay sinh tố dẻo quánh", "Thêm 20g sữa đặc và đá xay vào máy, xay nhuyễn mịn hỗn hợp dừa sáp bơ sáp trong 1 phút.", 2),
                    RecipeStepItem(3, "Rót ly thưởng thức sinh tố", "Rót sinh tố bơ dừa sáp béo ngậy thơm nức ra ly cao, thưởng thức ly sinh tố giàu calo tuyệt phẩm.", 2)
                )
                val tip = "Dừa sáp dẻo quánh kết hợp bơ sáp chín ngậy tạo nên ly sinh tố siêu béo ngậy giàu chất béo tốt."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Chè bưởi An Giang", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cùi bưởi", 80.0, "g", IngredientCalorieTable.calculateCalories("Cùi bưởi", 80.0)),
                    IngredientItem("Đậu xanh", 60.0, "g", IngredientCalorieTable.calculateCalories("Đậu xanh", 60.0)),
                    IngredientItem("Nước cốt dừa", 60.0, "g", IngredientCalorieTable.calculateCalories("Nước cốt dừa", 60.0)),
                    IngredientItem("Đường thốt nốt", 12.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 12.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Sơ chế cùi bưởi giòn", "Cắt 80g cùi bưởi xắt hạt lựu luộc xả muối 5 lần hết đắng, áo bột năng luộc chín giòn trong.", 10),
                    RecipeStepItem(2, "Nấu chè bưởi đậu xanh", "Ninh 60g đậu xanh bở mềm, hòa 12g đường thốt nốt trút cùi bưởi giòn và bột năng tạo độ sánh.", 15),
                    RecipeStepItem(3, "Chan nước cốt dừa", "Múc chè bưởi sánh mịn ra ly, chan 60ml nước cốt dừa béo ngậy rắc đậu phụng rang thưởng thức.", 2)
                )
                val tip = "Luộc xả muối và ngâm cùi bưởi với đường trước khi áo bột năng giúp cùi bưởi giòn sật ngọt dịu hoàn toàn không đắng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh mì nướng bơ đường phô mai", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bơ lạt", 20.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 20.0)),
                    IngredientItem("Bánh mì", 60.0, "g", IngredientCalorieTable.calculateCalories("Bánh mì", 60.0)),
                    IngredientItem("Phô mai lát", 30.0, "g", IngredientCalorieTable.calculateCalories("Phô mai lát", 30.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Phết bơ lạt bánh mì", "Xẻ ổ 60g bánh mì, phết 20g bơ lạt lên hai mặt bánh mì cùng 1 thìa cà phê đường thốt nốt.", 3),
                    RecipeStepItem(2, "Nướng bánh mì phô mai", "Kẹp 30g phô mai lát vào giữa bánh mì, cho vào lò nướng 180 độ C trong 6 phút tới khi phô mai tan chảy.", 6),
                    RecipeStepItem(3, "Thưởng thức bánh mì nướng", "Cắt bánh mì nướng bơ đường phô mai thành các khúc giòn rụm béo thơm thưởng thức nóng bùng vị.", 2)
                )
                val tip = "Nướng bánh mì trên chảo hoặc nồi chiên không dầu tới khi phô mai kéo sợi thơm phức ngậy béo."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Sữa hạt óc chó mác ca cacao", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bột cacao", 15.0, "g", IngredientCalorieTable.calculateCalories("Bột cacao", 15.0)),
                    IngredientItem("Sữa hạt macca", 250.0, "g", IngredientCalorieTable.calculateCalories("Sữa hạt macca", 250.0)),
                    IngredientItem("Hạt óc chó", 30.0, "g", IngredientCalorieTable.calculateCalories("Hạt óc chó", 30.0)),
                    IngredientItem("Mật ong", 5.0, "g", IngredientCalorieTable.calculateCalories("Mật ong", 5.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Hòa bột cacao ấm", "Hòa 15g bột cacao nguyên chất và 5g mật ong vào 50ml nước ấm khuấy tan mịn hoàn toàn.", 3),
                    RecipeStepItem(2, "Xay sữa hạt óc chó", "Cho 250ml sữa hạt macca và 30g hạt óc chó bùi béo vào ly cacao ấm khuấy đều tay.", 2),
                    RecipeStepItem(3, "Thưởng thức ly sữa hạt", "Thưởng thức ly sữa hạt óc chó macca cacao béo thơm ngậy mùi socola đậm đà dinh dưỡng cao.", 2)
                )
                val tip = "Khuấy tan bột cacao với nước ấm trước khi cho sữa hạt giúp thức uống đậm đà dẻo mịn không vón cục."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Bánh su kem phô mai bơ", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bánh su kem", 100.0, "g", IngredientCalorieTable.calculateCalories("Bánh su kem", 100.0)),
                    IngredientItem("Bơ lạt", 6.0, "g", IngredientCalorieTable.calculateCalories("Bơ lạt", 6.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Chuẩn bị bánh su kem", "Sắp 100g bánh su kem vỏ xốp mềm nhân phô mai bơ thơm béo ra đĩa thủy tinh.", 2),
                    RecipeStepItem(2, "Bảo quản mát bánh su", "Đặt đĩa bánh su kem vào ngăn mát tủ lạnh 15 phút cho phần nhân phô mai bơ mát lạnh dẻo mịn.", 15),
                    RecipeStepItem(3, "Thưởng thức bánh su kem", "Thưởng thức từng chiếc bánh su kem phô mai bơ béo ngậy tan ngay trong miệng cho bữa phụ chiều.", 2)
                )
                val tip = "Bánh su kem ướp lạnh giúp phần nhân phô mai bơ ngậy thơm béo tan chảy cực bắt miệng."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            name.contains("Chè trôi nước đường mật gừng", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Bột nếp", 100.0, "g", IngredientCalorieTable.calculateCalories("Bột nếp", 100.0)),
                    IngredientItem("Đậu xanh", 50.0, "g", IngredientCalorieTable.calculateCalories("Đậu xanh", 50.0)),
                    IngredientItem("Nước cốt dừa", 35.0, "g", IngredientCalorieTable.calculateCalories("Nước cốt dừa", 35.0)),
                    IngredientItem("Đường thốt nốt", 70.0, "g", IngredientCalorieTable.calculateCalories("Đường thốt nốt", 70.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Vo viên chè trôi nước", "Nhào 100g bột nếp mềm dẻo, bọc nhân 50g đậu xanh sên đường vo viên tròn mượt.", 10),
                    RecipeStepItem(2, "Luộc viên chè trôi", "Luộc các viên chè trôi nước trong nồi nước sôi tới khi viên chè nổi lên mặt nước vớt ngâm nước lạnh.", 10),
                    RecipeStepItem(3, "Nấu nước đường gừng cốt dừa", "Thắng 70g đường thốt nốt với gừng thái sợi, trút viên chè vào rim 5 phút rồi múc ra 2 bát rưới 35ml cốt dừa.", 5)
                )
                val tip = "Ngâm viên chè trôi nước vào nước lạnh ngay khi vớt giúp vỏ bánh nếp dẻo giòn không dính vào nhau."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 2)
            }

            name.contains("Sinh tố sầu riêng bơ béo", ignoreCase = true) -> {
                val ings = listOf(
                    IngredientItem("Cơm sầu riêng", 80.0, "g", IngredientCalorieTable.calculateCalories("Cơm sầu riêng", 80.0)),
                    IngredientItem("Quả bơ sáp", 120.0, "g", IngredientCalorieTable.calculateCalories("Quả bơ sáp", 120.0)),
                    IngredientItem("Sữa đặc", 30.0, "g", IngredientCalorieTable.calculateCalories("Sữa đặc", 30.0)),
                    IngredientItem("Sữa tươi nguyên kem", 120.0, "g", IngredientCalorieTable.calculateCalories("Sữa tươi nguyên kem", 120.0))
                )
                val steps = listOf(
                    RecipeStepItem(1, "Tách cơm sầu riêng và bơ", "Tách 80g cơm sầu riêng vàng thơm béo ngậy và nạo 120g bơ chín dẻo mịn bỏ hạt cho vào máy xay.", 3),
                    RecipeStepItem(2, "Xay sinh tố sầu riêng bơ", "Thêm 30ml sữa đặc, 120ml sữa tươi nguyên kem và đá xay vào máy, xay nhuyễn mịn trong 1 phút.", 2),
                    RecipeStepItem(3, "Rót ly thưởng thức", "Rót sinh tố sầu riêng bơ béo ngậy vàng ươm thơm lừng ra ly, thưởng thức ly sinh tố siêu calo béo bổ.", 2)
                )
                val tip = "Cơm sầu riêng chín cây kết hợp bơ sáp là món sinh tố dồi dào calo nhất cho người muốn tăng cân."
                MealDetailResult(IngredientItem.toJsonArrayStr(ings), RecipeStepItem.toJsonArrayStr(steps), tip, servings = 1)
            }

            else -> null
        }
    }

    fun getIndividualWorkoutDetail(name: String): WorkoutDetailResult? {
        return when {
            // ---- BATCH 1 ----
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
                        modifications = "Bản dễ hơn: Thực hiện Squat thường không kiễng gót không bật nhảy khỏi sàn.",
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
                        modifications = "Giảm tốc độ đi bộ vừa phải nếu thấy nhịp tim quá nhanh.",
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
                        startingPosition = "Đứng thẳng người, hai tay cầm chắc đai hông, nét mặt tươi vui.",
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

            // ---- BATCH 2 ----
            name.contains("Giãn cơ cổ vai gáy", ignoreCase = true) -> {
                val musclesJson = """["Cơ cổ","Cơ vai","Cơ lưng trên"]"""
                val warmup = listOf(
                    SimpleSectionItem("Thở sâu xoay nhẹ vai", 2, "Thở sâu và xoay nhẹ khớp vai thả lỏng hai cánh tay.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Kéo giãn cổ nghiêng hai bên",
                        sets = null,
                        reps = "10 phút giãn cơ",
                        durationSeconds = 600,
                        restSeconds = 30,
                        startingPosition = "Giữ tư thế ngồi thẳng lưng trên ghế hoặc khoanh chân trên thảm, hai tay thả lỏng buông lơi.",
                        movementSteps = "1. Từ từ nghiêng đầu sang bên phải, dùng tay phải nghiêng kéo nhẹ đầu ngả sang phải.\n2. Giữ tư thế giãn cơ tĩnh trong 20 giây rồi đổi bên trái.\n3. Cúi gập đầu nhẹ về phía trước kéo giãn cơ gáy.",
                        breathing = "Hít sâu bằng mũi, thở ra chậm rãi thả lỏng vai gáy.",
                        commonMistakes = "Dùng lực tay kéo mạnh đột ngột gây vẹo cổ, rụt vai lên tai.",
                        modifications = "Thực hiện nhẹ nhàng không dùng tay kéo nếu vẹo cổ đau.",
                        caloriesEstimate = 50
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng hai tay", 3, "Vẩy nhẹ hai tay hít thở sâu phục hồi thả lỏng.")
                )
                val safety = "Lưu ý an toàn: Thao tác thật chậm rãi. Dừng ngay nếu thấy choáng váng hoặc đau buốt dây thần kinh cổ."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Đi dạo công viên", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi","Cơ bắp chân","Tinh thần"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp nhẹ nhàng", 3, "Xoay cổ chân hông 3 phút làm nóng nhẹ.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Đi dạo nhịp bước thong thả",
                        sets = null,
                        reps = "34 phút đi dạo",
                        durationSeconds = 2040,
                        restSeconds = 30,
                        startingPosition = "Thả lỏng toàn thân, mắt nhìn thẳng, hai tay vung vẩy tự nhiên.",
                        movementSteps = "1. Bước đi dạo nhẹ nhàng với vận tốc thong thả khoảng 3-4 km/h.\n2. Hít thở sâu không khí trong lành tại công viên.\n3. Thư giãn đầu óc và duy trì nhịp bước đều đặn trong 34 phút.",
                        breathing = "Hít vào sâu 3 nhịp bước, thở ra nhẹ nhàng 3 nhịp bước.",
                        commonMistakes = "Bước đi gượng gạo, đeo tai nghe quá to mất tập trung chướng ngại vật.",
                        modifications = "Nghỉ chân trên ghế công viên 1 phút nếu thấy mỏi gót.",
                        caloriesEstimate = 115
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng hít thở", 3, "Đứng ngửa tay hít thở sâu 3 phút.")
                )
                val safety = "Lưu ý an toàn: Chọn trang phục thoáng mát và giày đi bộ vừa vặn."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Làm nóng & xoay khớp", ignoreCase = true) -> {
                val musclesJson = """["Cơ toàn thân","Các khớp linh hoạt"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ tay cổ chân", 2, "Xoay tròn xoay kỹ các khớp ngón tay và cổ chân.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chuỗi xoay khớp toàn thân",
                        sets = null,
                        reps = "5 phút xoay khớp",
                        durationSeconds = 300,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng hai chân rộng bằng vai, hai tay chống hông thả lỏng.",
                        movementSteps = "1. Xoay tròn khớp vai từ trước ra sau và ngược lại.\n2. Xoay tròn khớp hông rộng hai chiều.\n3. Xoay tròn hai đầu gối nhẹ nhàng nhịp nhàng.",
                        breathing = "Hít thở tự nhiên theo chu kỳ xoay khớp.",
                        commonMistakes = "Xoay quá nhanh gây trật khớp hoặc chống tay không chắc.",
                        modifications = "Giảm biên độ xoay nếu nghe tiếng lách cách ở khớp.",
                        caloriesEstimate = 30
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Vươn vai hít thở", 3, "Vươn hai tay lên cao hít sâu thả lỏng.")
                )
                val safety = "Lưu ý an toàn: Món bài tập khởi động an toàn cho mọi lứa tuổi."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Giãn cơ với thảm", ignoreCase = true) -> {
                val musclesJson = """["Cơ lưng","Cơ đùi","Cơ hông"]"""
                val warmup = listOf(
                    SimpleSectionItem("Nằm ngửa hít thở", 2, "Nằm ngửa trên thảm hít thở thả lỏng 2 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chuỗi kéo giãn cơ trên thảm",
                        sets = null,
                        reps = "10 phút ép dẻo",
                        durationSeconds = 600,
                        restSeconds = 30,
                        startingPosition = "Nằm ngửa lưng phẳng trên thảm tập Yoga, hai tay buông dọc hông.",
                        movementSteps = "1. Co hai đầu gối kéo sát ngực, hai tay ôm gối duỗi lưng 30 giây.\n2. Dang rộng hai tay ngang vai, vặn hai đầu gối sang phải rồi sang trái.\n3. Duỗi thẳng hai chân nằm thả lỏng.",
                        breathing = "Thở ra khi ôm gối áp sát ngực, hít vào khi hạ chân.",
                        commonMistakes = "Gồng vai khỏi thảm khi vặn mình.",
                        modifications = "Kê gối nhỏ dưới lưng nếu bị võng thắt lưng.",
                        caloriesEstimate = 50
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng lưng thảm", 3, "Nằm yên thả lỏng toàn bộ các nhóm cơ trên thảm.")
                )
                val safety = "Lưu ý an toàn: Tập trên thảm mềm để tránh áp lực lên cột sống."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Cuộn bọt đùi", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ đùi sau","Cơ dải chậu chày"]"""
                val warmup = listOf(
                    SimpleSectionItem("Làm nóng cơ nhẹ", 2, "Xoay khớp gối và hông 2 phút trước khi lăn con lăn.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Massage cơ đùi với Foam Roller",
                        sets = null,
                        reps = "15 phút lăn cơ",
                        durationSeconds = 900,
                        restSeconds = 30,
                        startingPosition = "Nằm sấp đặt con lăn bọt ngay dưới đùi trước, hai chống tay khuỷu tay chịu lực.",
                        movementSteps = "1. Dùng lực tay trượt thân người lên xuống để con lăn di chuyển từ hông đến sát gối.\n2. Lăn chậm rãi 30 giây trên các điểm cơ căng tức.\n3. Đổi tư thế nằm nghiêng lăn cơ dải chậu chày và cơ đùi sau.",
                        breathing = "Duy trì nhịp thở sâu tự nhiên, thở ra khi lăn qua điểm đau tức.",
                        commonMistakes = "Lăn trực tiếp lên khớp gối hoặc xương hông gây chấn thương xương.",
                        modifications = "Dùng hai chân chịu bớt trọng lượng nếu quá đau tức.",
                        caloriesEstimate = 60
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng đôi chân", 3, "Nằm ngửa gác chân cao lên tường thả lỏng 3 phút.")
                )
                val safety = "Lưu ý an toàn: Không lăn con lăn trực tiếp lên các khớp xương hoặc vùng tổn thương."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Squat & Đùi thon gọn", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ mông","Cơ đùi sau"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp gối hông", 3, "Xoay tròn hai khớp gối và hông 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Squat hạ mông săn chắc đùi",
                        sets = 14,
                        reps = "40 giây squat / 20 giây nghỉ",
                        durationSeconds = 840,
                        restSeconds = 20,
                        startingPosition = "Đứng thẳng, hai chân rộng bằng vai, mũi chân hướng nhẹ ra ngoài 15 độ.",
                        movementSteps = "1. Đẩy hông ra sau hạ mông xuống như ngồi ghế đến khi đùi song song sàn.\n2. Giữ ngực nâng cao, lưng thẳng không gù.\n3. Dồn lực vào gót chân đứng dậy siết chặt cơ mông.",
                        breathing = "Hít vào khi hạ người xuống Squat, thở ra khi đẩy người đứng dậy.",
                        commonMistakes = "Đầu gối vượt quá mũi chân quá xa, gù lưng cúi đầu.",
                        modifications = "Bản dễ hơn: Squat ngồi xuống ghế tựa lưng.",
                        caloriesEstimate = 150
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ đùi mông", 3, "Đứng ép đùi và giãn cơ mông tĩnh 3 phút.")
                )
                val safety = "Lưu ý an toàn: Người đau khớp gối nên gập đùi 45 độ thay vì Squat sâu."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Bơi lội tự do", ignoreCase = true) -> {
                val musclesJson = """["Cơ vai","Cơ xô lưng","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động trên bờ", 3, "Xoay rộng hai khớp vai, cổ tay và ép dẻo cơ chân trên bờ 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Bơi tự do duy trì nhịp quạt tay",
                        sets = null,
                        reps = "24 phút bơi liên tục",
                        durationSeconds = 1440,
                        restSeconds = 30,
                        startingPosition = "Thân người nằm ngang duỗi thẳng trên mặt nước, hai tay vươn dài phía trước.",
                        movementSteps = "1. So le quạt tay rẽ nước về phía sau và đập chân nhịp nhàng.\n2. Xoay thân người nghiêng sang bên nghiêng đầu lấy hơi.\n3. Duy trì nhịp quạt tay 24 phút ngắt quãng thả lỏng.",
                        breathing = "Thở ra bằng mũi dưới nước, ngoi đầu lên lấy hơi nhanh bằng miệng.",
                        commonMistakes = "Ngẩng đầu quá cao khi lấy hơi làm chìm hông, gồng cứng cổ vai.",
                        modifications = "Dùng phao bơi kẹp đùi để tập trung luyện quạt tay.",
                        caloriesEstimate = 210
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng dưới nước", 3, "Thả floating ngửa trên mặt nước 3 phút.")
                )
                val safety = "Lưu ý an toàn: Khởi động kĩ trên bờ để tránh bị chuột rút dưới nước."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("HIIT cường độ cao bùng nổ", ignoreCase = true) -> {
                val musclesJson = """["Cơ toàn thân","Cơ tim mạch","Sức bền"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp toàn thân", 3, "Xoay tròn các khớp và nhảy nhẹ 3 phút làm nóng.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Tổ hợp HIIT bùng nổ calo",
                        sets = 14,
                        reps = "40 giây tập / 20 giây nghỉ",
                        durationSeconds = 840,
                        restSeconds = 20,
                        startingPosition = "Đứng tư thế sẵn sàng, siết cơ bụng nhịp đập tim tăng cao.",
                        movementSteps = "1. Chuyển đổi liên tục giữa Jumping Jacks, High Knees và Burpees.\n2. Vận động hết sức bộc phát trong 40 giây tập.\n3. Hít thở sâu đi lại thả lỏng trong 20 giây nghỉ.",
                        breathing = "Thở dứt khoát bằng miệng khi bộc phát năng lượng.",
                        commonMistakes = "Nín thở khi tập bùng nổ, bỏ qua thời gian nghỉ ngơi.",
                        modifications = "Giảm nhịp độ tập xuống 30 giây tập / 30 giây nghỉ.",
                        caloriesEstimate = 220
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng nhịp tim", 3, "Đi bộ chậm rãi hít thở sâu đưa nhịp tim về bình thường.")
                )
                val safety = "Lưu ý an toàn: Bài tập cường độ cao. Dừng ngay nếu thấy choáng váng hoa mắt."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            // ---- BATCH 3 ----
            name.contains("Tập cơ sàn chậu", ignoreCase = true) -> {
                val musclesJson = """["Cơ sàn chậu","Cơ hông","Cơ thắt lưng"]"""
                val warmup = listOf(
                    SimpleSectionItem("Hít thở bụng thả lỏng", 2, "Hít thở bụng nhẹ nhàng thả lỏng khung chậu 2 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Kegel siết thả cơ sàn chậu",
                        sets = null,
                        reps = "10 phút siết thả cơ",
                        durationSeconds = 600,
                        restSeconds = 30,
                        startingPosition = "Nằm ngửa gập hai đầu gối, bàn chân đặt phẳng trên thảm rộng bằng hông.",
                        movementSteps = "1. Tập trung cảm nhận và siết nhẹ nhóm cơ sàn chậu như nín tiểu.\n2. Giữ nguyên lực siết cơ trong 5 giây rồi thả lỏng hoàn toàn 5 giây.\n3. Lặp lại nhịp nhàng liên tục trong 10 phút.",
                        breathing = "Hít vào khi thả lỏng cơ, thở ra chậm rãi khi siết chặt cơ sàn chậu.",
                        commonMistakes = "Gồng siết lầm sang cơ mông hoặc cơ đùi, nín thở.",
                        modifications = "Ngồi thẳng trên ghế thực hiện nếu chưa quen nằm.",
                        caloriesEstimate = 55
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng hông thắt lưng", 3, "Xoay nhẹ hông thả lỏng hai đùi trên thảm.")
                )
                val safety = "Lưu ý an toàn: Thao tác siết cơ êm ái, tuyệt đối không dùng lực gồng mạnh thắt lưng."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Nâng gót chân & kiễng", ignoreCase = true) -> {
                val musclesJson = """["Cơ bắp chân","Cơ cổ chân"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay hai cổ chân", 2, "Xoay kỹ hai cổ chân và các ngón chân.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Kiễng gót chân đứng siết bắp chân",
                        sets = 12,
                        reps = "20 nhịp / 20 giây nghỉ",
                        durationSeconds = 480,
                        restSeconds = 20,
                        startingPosition = "Đứng thẳng người, hai chân rộng bằng hông, hai tay chống nhẹ hông.",
                        movementSteps = "1. Dồn lực lên mười ngón chân kiễng gót chân lên cao tối đa.\n2. Giữ ở điểm cao nhất 1 giây siết chặt cơ bắp chân.\n3. Từ từ hạ gót chân chạm thảm và lặp lại nhịp nhàng.",
                        breathing = "Hít vào khi hạ gót chân, thở ra khi kiễng gót chân lên cao.",
                        commonMistakes = "Nẩy gót chân quá nhanh mất kiểm soát cổ chân.",
                        modifications = "Vịnh nhẹ tay vào mép bàn hoặc bức tường để giữ thăng bằng.",
                        caloriesEstimate = 40
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Kéo giãn bắp chân", 2, "Đứng gác mũi chân lên cạnh thảm duỗi bắp chân.")
                )
                val safety = "Lưu ý an toàn: Giữ thăng bằng tốt tránh để vặn cổ chân."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Kéo giãn đùi sau", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi sau","Cơ thắt lưng","Cơ gân kheo"]"""
                val warmup = listOf(
                    SimpleSectionItem("Đứng lắc hông nhẹ", 2, "Xoay hông và lắc nhẹ hai chân 2 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Cúi gập kéo giãn đùi sau",
                        sets = null,
                        reps = "10 phút kéo giãn",
                        durationSeconds = 600,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng người, hai chân duỗi thẳng rộng bằng hông, hai tay buông lơi.",
                        movementSteps = "1. Từ từ gập hông cúi người về phía trước, hai tay vươn về hướng mũi chân.\n2. Cảm nhận thớ cơ đùi sau và thắt lưng được kéo giãn sâu.\n3. Giữ tư thế tĩnh 20 giây rồi chậm rãi đứng thẳng dậy.",
                        breathing = "Hít sâu khi đứng thẳng, thở ra chậm rãi khi cúi gập người.",
                        commonMistakes = "Cố gượng ép vươn tay chạm đất làm cong gù thắt lưng.",
                        modifications = "Trùng nhẹ hai đầu gối nếu cơ đùi sau quá căng đau.",
                        caloriesEstimate = 50
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng tay chân", 3, "Thả lỏng toàn thân hít thở sâu 3 phút.")
                )
                val safety = "Lưu ý an toàn: Cúi gập người từ khớp hông, giữ lưng thẳng tự nhiên."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Cúi gập người thư giãn", ignoreCase = true) -> {
                val musclesJson = """["Cơ cột sống","Cơ lưng","Cơ cổ"]"""
                val warmup = listOf(
                    SimpleSectionItem("Hít thở thả lỏng vai", 2, "Thả lỏng hai bờ vai và xoay cổ nhẹ nhàng.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Cúi gập người thả lỏng cột sống",
                        sets = null,
                        reps = "6 phút gập người",
                        durationSeconds = 360,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng thả lỏng hai vai, hai chân rộng bằng hông.",
                        movementSteps = "1. Thả lỏng đầu và hai tay cúi gập đung đưa người nhẹ nhàng.\n2. Cảm nhận trọng lực kéo giãn các đốt sống lưng tự nhiên.\n3. Cuộn tròn từng đốt sống đứng thẳng dậy.",
                        breathing = "Thở ra triệt để khi thả lỏng cúi gập người.",
                        commonMistakes = "Giật người đứng dậy đột ngột gây choáng váng.",
                        modifications = "Hơi chùng gối thả lỏng thắt lưng hoàn toàn.",
                        caloriesEstimate = 35
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Vươn vai hít thở", 2, "Vươn tay lên cao hít sâu thả lỏng.")
                )
                val safety = "Lưu ý an toàn: Người có huyết áp thấp nên đứng dậy thật chậm rãi."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Xoay tay & ngực mở rộng", ignoreCase = true) -> {
                val musclesJson = """["Cơ ngực","Cơ vai","Cơ lưng trên"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay nhẹ hai cổ tay", 2, "Xoay cổ tay và thả lỏng cánh tay.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Mở rộng lồng ngực xoay vai",
                        sets = null,
                        reps = "8 phút mở ngực",
                        durationSeconds = 480,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng người, hai tay dang rộng ngang vai, ngực mở rộng.",
                        movementSteps = "1. Dang hai tay sang ngang rồi ép nhẹ hai bả vai ra phía sau.\n2. Đan hai tay sau lưng kéo nhẹ tay xuống mở rộng lồng ngực.\n3. Xoay tròn cánh tay theo vòng tròn rộng nhẹ nhàng.",
                        breathing = "Hít sâu khi mở rộng lồng ngực, thở ra khi thu tay.",
                        commonMistakes = "Gù vai về phía trước, nín thở.",
                        modifications = "Thực hiện từng tay nếu khớp vai cấn đau.",
                        caloriesEstimate = 45
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng bờ vai", 2, "Vẩy nhẹ hai tay hít thở sâu thả lỏng vai.")
                )
                val safety = "Lưu ý an toàn: Mở rộng ngực nhẹ nhàng không gượng ép dây chằng vai."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Mông & đùi nhẹ nhàng", ignoreCase = true) -> {
                val musclesJson = """["Cơ mông","Cơ đùi"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay hông khởi động", 2, "Xoay tròn hông làm nóng nhóm cơ mông đùi.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Quỳ đá chân sau kích hoạt mông",
                        sets = null,
                        reps = "10 phút đá chân",
                        durationSeconds = 600,
                        restSeconds = 30,
                        startingPosition = "Tư thế chống bốn điểm quỳ gối và hai bàn tay trên thảm tập.",
                        movementSteps = "1. Giữ gối gập 90 độ, đá nâng chân trái lên cao siết chặt cơ mông.\n2. Chậm rãi hạ chân xuống không chạm thảm và đá tiếp nhịp mới.\n3. Đổi bên chân phải sau khi hoàn thành 15 nhịp.",
                        breathing = "Thở ra khi đá nâng chân lên, hít vào khi hạ chân xuống.",
                        commonMistakes = "Võng lưng khi đá chân lên cao gây mỏi thắt lưng.",
                        modifications = "Hạ cẳng tay xuống thảm để bớt áp lực cổ tay.",
                        caloriesEstimate = 60
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Tư thế em bé kéo mông", 3, "Lùi mông chạm gót chân thả lỏng cơ mông đùi.")
                )
                val safety = "Lưu ý an toàn: Siết cơ bụng giữ lưng thẳng không võng lưng."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Kéo dây kháng lực vai", ignoreCase = true) -> {
                val musclesJson = """["Cơ vai","Cơ lưng trên","Cơ tay"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay vai nhẹ nhàng", 2, "Xoay khớp vai làm nóng hai tay 2 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Kéo dây thun kháng lực sang hai bên",
                        sets = null,
                        reps = "10 phút kéo dây",
                        durationSeconds = 600,
                        restSeconds = 20,
                        startingPosition = "Đứng thẳng, hai tay cầm hai đầu dây thun kháng lực đưa thẳng ra trước ngực.",
                        movementSteps = "1. Dùng lực cơ vai kéo dang hai tay sang hai bên ngực.\n2. Cảm nhận hai bả vai siết chặt lại với nhau.\n3. Chậm rãi thu hai tay về vị trí ban đầu kiểm soát dây thun.",
                        breathing = "Thở ra khi kéo dang dây thun, hít vào khi thu tay về.",
                        commonMistakes = "Rụt vai lên gáy, thả tay về quá nhanh làm trượt dây.",
                        modifications = "Chọn dây thun có mức kháng lực nhẹ hơn.",
                        caloriesEstimate = 65
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ vai ngang", 3, "Kéo một tay ngang ngực ép nhẹ giãn cơ vai.")
                )
                val safety = "Lưu ý an toàn: Kiểm tra dây thun không bị rách xước trước khi tập."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Tập tạ nhẹ thả lỏng", ignoreCase = true) -> {
                val musclesJson = """["Cơ tay trước","Cơ tay sau","Cơ vai"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ tay và tay", 2, "Xoay tròn cổ tay thả lỏng cánh tay.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Cuộn tay tạ đơn 1kg nhẹ nhàng",
                        sets = null,
                        reps = "10 phút cuộn tạ",
                        durationSeconds = 600,
                        restSeconds = 20,
                        startingPosition = "Đứng thẳng, hai tay cầm hai quả tạ đơn 1kg thả lỏng áp sát hông.",
                        movementSteps = "1. Giữ khuỷu tay áp sát thân người, gập cẳng tay cuộn tạ lên sát vai.\n2. Siết nhẹ cơ tay trước trong 1 giây.\n3. Chậm rãi hạ tạ đơn xuống vị trí ban đầu.",
                        breathing = "Thở ra khi cuộn tạ lên, hít vào khi hạ tạ xuống.",
                        commonMistakes = "Vung vẩy đung đưa thân người lấy đà nâng tạ.",
                        modifications = "Thay tạ đơn bằng hai chai nước lọc 500ml.",
                        caloriesEstimate = 70
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ tay trước sau", 3, "Duỗi thẳng tay ấn nhẹ các ngón tay duỗi cẳng tay.")
                )
                val safety = "Lưu ý an toàn: Cầm tạ đơn chắc chắn tránh làm rơi tạ."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            // ---- BATCH 4 ----
            name.contains("Xoay vòng lắc hông", ignoreCase = true) -> {
                val musclesJson = """["Cơ eo","Cơ hông","Cơ bụng"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay hông khởi động", 3, "Xoay tròn hông theo hai chiều làm nóng eo hông 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Lắc vòng eo rèn luyện sự dẻo dai",
                        sets = null,
                        reps = "14 phút lắc vòng",
                        durationSeconds = 840,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng, hai chân dang rộng bằng vai, lồng vòng lắc quanh eo giữ ngang rốn.",
                        movementSteps = "1. Đẩy nhẹ vòng lấy đà xoay rồi đánh hông nhịp nhàng theo vòng tròn.\n2. Giữ vai và ngực cố định, chỉ di chuyển hông và eo lực vừa phải.\n3. Duy trì nhịp lắc vòng xoay đều đặn trong 14 phút liên tục.",
                        breathing = "Hít thở nhịp nhàng tự nhiên theo nhịp xoay vòng lắc.",
                        commonMistakes = "Lắc vai và ngực quá nhiều thay vì dùng lực eo hông.",
                        modifications = "Dùng vòng lắc mềm hoặc giảm thời gian lắc nếu mỏi thắt lưng.",
                        caloriesEstimate = 100
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng cơ eo hông", 3, "Đứng dang tay xoay nhẹ hông thả lỏng 3 phút.")
                )
                val safety = "Lưu ý an toàn: Lựa chọn vòng lắc có trọng lượng vừa phải với thể trạng."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Đạp xe trong nhà nhịp nhẹ", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi","Cơ bắp chân","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Thả lỏng khớp gối", 3, "Xoay khớp gối nhẹ nhàng và đạp chậm 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Đạp xe trong nhà tốc độ thả lỏng",
                        sets = null,
                        reps = "19 phút đạp nhẹ",
                        durationSeconds = 1140,
                        restSeconds = 30,
                        startingPosition = "Ngồi ngay ngắn trên xe đạp tập, điều chỉnh yên cao vừa tầm chân.",
                        movementSteps = "1. Đặt chân lên bàn đạp xoay chân nhịp nhàng với kháng lực nhẹ nhất.\n2. Giữ lưng thẳng, tay cầm lái thả lỏng vai.\n3. Duy trì nhịp đạp xe 19 phút thư thái phục hồi cơ thể.",
                        breathing = "Hít sâu đều đặn nhịp nhàng theo từng vòng đạp.",
                        commonMistakes = "Đạp xe rướn chân quá mức do yên xe quá cao.",
                        modifications = "Giảm tốc độ đạp nhẹ hơn nữa nếu thấy mỏi khớp gối.",
                        caloriesEstimate = 120
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ đùi thả lỏng", 3, "Đứng kéo gót chân chạm mông giãn đùi 3 phút.")
                )
                val safety = "Lưu ý an toàn: Điều chỉnh yên xe phù hợp chiều cao để bảo vệ khớp gối."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Ép dẻo với thảm Yoga", ignoreCase = true) -> {
                val musclesJson = """["Cơ cột sống","Cơ đùi","Cơ hông"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp vai cổ", 3, "Xoay tròn khớp vai và cổ nhẹ nhàng 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chuỗi tư thế ép dẻo toàn thân",
                        sets = null,
                        reps = "14 phút ép dẻo",
                        durationSeconds = 840,
                        restSeconds = 30,
                        startingPosition = "Quỳ gối hoặc ngồi thẳng trên thảm Yoga mềm mại.",
                        movementSteps = "1. Thực hiện tư thế con mèo uống cong cột sống kéo giãn lưng.\n2. Chuyển sang tư thế xà cạp ngửa ngực kéo giãn cơ bụng.\n3. Giữ tư thế em bé thả lỏng toàn bộ thắt lưng và vai.",
                        breathing = "Hít sâu khi ngửa ngực uốn lưng, thở ra khi gập người.",
                        commonMistakes = "Gồng ép duỗi cơ quá mức ngón chân tay bị căng giật.",
                        modifications = "Dùng gối kê dưới đùi nếu cơ gân kheo bị căng tức.",
                        caloriesEstimate = 85
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Nằm ngửa thư giãn", 3, "Nằm thả lỏng hít thở bụng sâu trên thảm 3 phút.")
                )
                val safety = "Lưu ý an toàn: Ép dẻo từ từ lắng nghe cơ thể tuyệt đối không nín thở."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Tập gậy gỗ linh hoạt", ignoreCase = true) -> {
                val musclesJson = """["Cơ vai","Cơ lưng trên","Cơ eo"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ tay cổ chân", 2, "Xoay cổ tay và hai khớp cổ chân 2 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Xoay gậy gỗ mở rộng khớp vai",
                        sets = null,
                        reps = "10 phút tập gậy",
                        durationSeconds = 600,
                        restSeconds = 30,
                        startingPosition = "Đứng thẳng người, hai tay cầm hai đầu gậy gỗ đưa thẳng trước ngực.",
                        movementSteps = "1. Từ từ nâng gậy gỗ đưa qua đầu rồi vòng ra sau lưng mở rộng vai.\n2. Chậm rãi đưa gậy gỗ trở lại vị trí trước ngực kiểm soát.\n3. Nghiêng người sang hai bên xoay gậy kéo giãn eo hông.",
                        breathing = "Hít vào khi vươn gậy lên cao, thở ra khi hạ gậy xuống.",
                        commonMistakes = "Dùng gậy gượng ép quá đà gây đau sụn vai.",
                        modifications = "Cầm gậy khoảng cách rộng hơn để xoay qua đầu dễ dàng.",
                        caloriesEstimate = 60
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ vai lưng", 3, "Thả lỏng hai tay vẩy nhẹ vai lưng 3 phút.")
                )
                val safety = "Lưu ý an toàn: Chọn gậy gỗ nhẹ tay cầm chống trơn trượt."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Bóng tập Yoga dẻo dai", ignoreCase = true) -> {
                val musclesJson = """["Cơ lõi (Core)","Cơ thắt lưng","Cơ đùi"]"""
                val warmup = listOf(
                    SimpleSectionItem("Ngồi nhún nhẹ trên bóng", 3, "Ngồi trên bóng Yoga nhún nhẹ hông 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Tập giữ cân bằng trên bóng Yoga",
                        sets = null,
                        reps = "14 phút tập bóng",
                        durationSeconds = 840,
                        restSeconds = 30,
                        startingPosition = "Ngồi cân bằng trên quả bóng tập Yoga lớn, hai chân đặt phẳng trên thảm.",
                        movementSteps = "1. Siết cơ bụng nhấc luân phiên một chân rời khỏi thảm thăng bằng.\n2. Ngửa lưng tựa trên quả bóng kéo giãn các đốt sống thắt lưng.\n3. Giữ nguyên tư thế thăng bằng siết chặt cơ lõi.",
                        breathing = "Hít thở sâu nhịp nhàng duy trì sự thăng bằng.",
                        commonMistakes = "Không siết cơ bụng làm trượt ngã khỏi quả bóng tập.",
                        modifications = "Đặt bóng tập sát bức tường để tựa thăng bằng an toàn.",
                        caloriesEstimate = 95
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Nằm ngửa gác chân bóng", 3, "Nằm ngửa gác hai bắp chân lên bóng thư giãn 3 phút.")
                )
                val safety = "Lưu ý an toàn: Chọn bóng tập có kích thước phù hợp và bơm đủ hơi."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Chạy nâng cao đùi & gót", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ đùi sau","Cơ bắp chân"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp gối cổ chân", 3, "Xoay kỹ khớp gối và cổ chân 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Tổ hợp nâng cao đùi và gót chạm mông",
                        sets = 14,
                        reps = "40 giây chạy / 20 giây nghỉ",
                        durationSeconds = 840,
                        restSeconds = 20,
                        startingPosition = "Đứng thẳng người, chân rộng bằng vai, hai tay chống hông sẵn sàng.",
                        movementSteps = "1. Chạy nâng cao đùi vuông góc 90 độ với thân người trong 20 giây.\n2. Chuyển ngay sang chạy gót chạm mông nhịp nhàng 20 giây tiếp theo.\n3. Đánh tay linh hoạt theo nhịp chân chạy bộc phát.",
                        breathing = "Hít vào bằng mũi 2 nhịp, thở ra bằng miệng 2 nhịp.",
                        commonMistakes = "Ngả người về phía sau quá nhiều khi nâng đùi.",
                        modifications = "Giảm biên độ nâng đùi thấp hơn nếu thấy mỏi khớp hông.",
                        caloriesEstimate = 180
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ đùi bắp chân", 3, "Ép gối giãn cơ đùi trước đùi sau 3 phút.")
                )
                val safety = "Lưu ý an toàn: Tiếp đất bằng nửa bàn chân trước để giảm chấn chấn cột sống."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Jumping Jacks nhịp đều", ignoreCase = true) -> {
                val musclesJson = """["Cơ toàn thân","Cơ tim mạch","Cơ bắp chân"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ chân khớp vai", 3, "Xoay khớp cổ chân và vung tay 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Jumping Jacks bật nhảy giơ tay",
                        sets = 9,
                        reps = "40 giây nhảy / 20 giây nghỉ",
                        durationSeconds = 540,
                        restSeconds = 20,
                        startingPosition = "Đứng thẳng, hai chân chụm sát, hai tay thả lỏng buông hông.",
                        movementSteps = "1. Bật nhảy dang hai chân sang hai bên rộng hơn vai.\n2. Đồng thời vung hai tay lên cao vỗ nhẹ tay qua đầu.\n3. Bật nhảy chụm chân thu hai tay về vị trí ban đầu nhịp nhàng.",
                        breathing = "Hít vào khi dang chân giơ tay, thở ra khi chụm chân thu tay.",
                        commonMistakes = "Tiếp đất bằng gót chân gây chấn động mạnh khớp gối.",
                        modifications = "Bước từng chân sang ngang không bật nhảy nếu đau khớp.",
                        caloriesEstimate = 160
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng vai bắp chân", 3, "Thả lỏng hai tay đi bộ chậm hít thở 3 phút.")
                )
                val safety = "Lưu ý an toàn: Mang giày thể thao êm ái khi bật nhảy."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Gập bụng Crunch", ignoreCase = true) -> {
                val musclesJson = """["Cơ bụng trên","Cơ bụng giữa"]"""
                val warmup = listOf(
                    SimpleSectionItem("Tư thế con mèo xoay lưng", 3, "Tư thế con mèo kéo giãn thắt lưng 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Gập bụng Crunch siết cơ bụng trên",
                        sets = 14,
                        reps = "40 giây gập / 20 giây nghỉ",
                        durationSeconds = 840,
                        restSeconds = 20,
                        startingPosition = "Nằm ngửa gập hai đầu gối 90 độ, hai bàn chân đặt phẳng trên thảm, hai tay đặt nhẹ sau tai.",
                        movementSteps = "1. Dùng lực cơ bụng cuộn ngực và vai nâng lên khỏi thảm hướng về phía gối.\n2. Cảm nhận cơ bụng trên siết chặt ở điểm cao nhất trong 1 giây.\n3. Chậm rãi hạ lưng vai xuống thảm giữ thắt lưng sát mặt thảm.",
                        breathing = "Thở ra khi gập người siết bụng, hít vào khi hạ lưng xuống.",
                        commonMistakes = "Dùng tay kéo dùng lực ghì cổ gây chấn thương đốt sống cổ.",
                        modifications = "Bản dễ hơn: Đặt hai tay xuôi theo thân người gập bụng.",
                        caloriesEstimate = 170
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Tư thế xà cạp giãn bụng", 3, "Nằm sấp chống tay ngửa ngực giãn cơ bụng 3 phút.")
                )
                val safety = "Lưu ý an toàn: Giữ thắt lưng sát thảm tập không nhấc thắt lưng võng cao."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            // ---- BATCH 5 ----
            name.contains("Lunge bước chân", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ mông","Cơ bắp chân"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp hông gối", 3, "Xoay hông và gối làm nóng 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Lunge bước chân gập gối săn chắc đùi",
                        sets = 12,
                        reps = "15 lần",
                        durationSeconds = 840,
                        restSeconds = 25,
                        startingPosition = "Đứng thẳng hai chân rộng bằng hông, hai tay chống hông giữ lưng thẳng.",
                        movementSteps = "1. Đứng thẳng hai chân rộng bằng hông, hai tay chống hông giữ lưng thẳng.\n2. Bước chân phải dài về phía trước, hạ thấp hông gập hai gối vuông góc 90 độ.\n3. Nhấn bàn chân phải gạt lực đẩy thân người trở về vị trí ban đầu rồi đổi bên.",
                        breathing = "Hít vào khi bước hạ hông, thở ra khi đẩy người đứng dậy.",
                        commonMistakes = "Để đầu gối chùng quá sâu vượt quá mũi bàn chân.",
                        modifications = "Bản dễ: Thực hiện bước ngắn hơn hoặc vịn tường.",
                        caloriesEstimate = 195
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ đùi mông", 3, "Kéo gối sát ngực đứng một chân giãn đùi 3 phút.")
                )
                val safety = "Lưu ý an toàn: Không để đầu gối chân trước bước vượt quá mũi bàn chân khi hạ xuống."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Chống đẩy nghiêng gối", ignoreCase = true) -> {
                val musclesJson = """["Cơ ngực","Cơ tay sau","Cơ vai"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp vai cổ tay", 3, "Xoay vai và cổ tay làm nóng 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chống đẩy quỳ gối rèn ngực tay",
                        sets = 9,
                        reps = "12 lần",
                        durationSeconds = 540,
                        restSeconds = 15,
                        startingPosition = "Quỳ hai gối trên thảm tập, hai tay chống rộng hơn vai đặt thẳng dưới vai.",
                        movementSteps = "1. Quỳ hai gối trên thảm tập, hai tay chống rộng hơn vai đặt thẳng dưới vai.\n2. Gập khuỷu tay hạ thấp ngực sát thảm tập giữ thân người từ đầu tới gối thẳng.\n3. Dùng lực cơ ngực đẩy thân người nâng lên trở lại vị trí ban đầu.",
                        breathing = "Hít vào khi hạ người xuống, thở ra khi chống đẩy nâng lên.",
                        commonMistakes = "Võng thắt lưng hoặc để hông nhô quá cao.",
                        modifications = "Bản dễ: Chống tay lên ghế hoặc mặt bàn cao.",
                        caloriesEstimate = 155
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ ngực vai", 3, "Đan tay sau lưng ngửa nhẹ ngực 3 phút.")
                )
                val safety = "Lưu ý an toàn: Giữ thẳng lưng và cột sống, không võng thắt lưng khi chống đẩy."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Đá chân sau & Mông đùi", ignoreCase = true) -> {
                val musclesJson = """["Cơ mông","Cơ đùi sau","Cơ lõi"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động hông quỳ", 3, "Quỳ xoay nhẹ khớp hông 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Đá chân sau củng cố cơ mông",
                        sets = 14,
                        reps = "15 lần",
                        durationSeconds = 840,
                        restSeconds = 15,
                        startingPosition = "Quỳ chống hai tay và hai gối trên thảm giữ thắt lưng song song mặt thảm.",
                        movementSteps = "1. Quỳ chống hai tay và hai gối trên thảm giữ thắt lưng song song mặt thảm.\n2. Siết chặt cơ mông đá một bên chân thẳng ra phía sau lên cao vừa tầm.\n3. Từ từ hạ chân xuống sát thảm không chạm đất rồi lặp lại động tác.",
                        breathing = "Thở ra khi đá chân lên cao, hít vào khi hạ chân xuống.",
                        commonMistakes = "Võng thắt lưng quá nhiều khi nâng chân lên.",
                        modifications = "Bản dẻo hơn: Đeo thêm tạ đeo cổ chân.",
                        caloriesEstimate = 175
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Tư thế Em bé giãn mông", 3, "Quỳ gập người tư thế Em bé 3 phút.")
                )
                val safety = "Lưu ý an toàn: Giữ thắt lưng cố định, không võng lưng quá mức khi đá chân cao."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Tập tạ tay săn chắc", ignoreCase = true) -> {
                val musclesJson = """["Cơ tay trước","Cơ vai","Cơ tay sau"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp cẳng tay vai", 3, "Xoay khuỷu tay và vai làm nóng 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Cuộn tạ đơn săn chắc tay trước",
                        sets = 12,
                        reps = "12 lần",
                        durationSeconds = 840,
                        restSeconds = 25,
                        startingPosition = "Đứng thẳng hai chân rộng bằng vai, cầm hai quả tạ đơn buông dọc hai bên đùi.",
                        movementSteps = "1. Đứng thẳng hai chân rộng bằng vai, cầm hai quả tạ đơn buông dọc hai bên đùi.\n2. Gập cẳng tay nâng tạ hướng về phía vai siết chặt cơ tay trước ở đỉnh.\n3. Chậm rãi hạ tạ duỗi thẳng tay trở về vị trí ban đầu có kiểm soát.",
                        breathing = "Thở ra khi cuốn tạ lên, hít vào khi hạ tạ xuống.",
                        commonMistakes = "Đung đưa lưng lấy đà để nâng tạ nặng.",
                        modifications = "Ngồi trên ghế thực hiện cuốn tạ đơn.",
                        caloriesEstimate = 180
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ cánh tay", 3, "Duỗi tay ấn nhẹ ngón tay giãn tay trước 3 phút.")
                )
                val safety = "Lưu ý an toàn: Giữ thân người cố định không đung đưa lưng lấy đà khi nâng tạ."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Tập tạ ấm (Kettlebell) toàn thân", ignoreCase = true) -> {
                val musclesJson = """["Cơ mông","Cơ đùi sau","Cơ vai","Cơ lưng"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay toàn thân với tạ ấm", 5, "Khởi động hông và vai 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Vung tạ ấm Kettlebell Swing toàn thân",
                        sets = 15,
                        reps = "15 lần",
                        durationSeconds = 900,
                        restSeconds = 15,
                        startingPosition = "Đứng dang chân rộng hơn vai, hai tay cầm quai tạ ấm đung đưa giữa hai đùi.",
                        movementSteps = "1. Đứng dang chân rộng hơn vai, hai tay cầm quai tạ ấm đung đưa giữa hai đùi.\n2. Đẩy hông ra sau cúi nhẹ người rồi dùng lực hông siết mông vung tạ lên ngang vai.\n3. Để tạ rơi tự do về giữa hai đùi rồi tiếp tục nhịp vung hông tiếp theo.",
                        breathing = "Thở ra dứt khoát khi vung tạ lên, hít vào khi hạ tạ.",
                        commonMistakes = "Dùng lực tay kéo tạ thay vì lực bộc phát từ hông.",
                        modifications = "Dùng tạ đơn cầm hai tay nếu không có tạ ấm.",
                        caloriesEstimate = 230
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ lưng và đùi sau", 5, "Cúi gập người giãn lưng và đùi sau 5 phút.")
                )
                val safety = "Lưu ý an toàn: Sử dụng lực bộc phát từ hông mông chứ không kéo tạ bằng lực tay."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Nhảy dây nhịp độ vừa", ignoreCase = true) -> {
                val musclesJson = """["Cơ bắp chân","Cơ đùi","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay cổ chân cổ tay", 3, "Xoay khớp cổ chân cổ tay 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Nhảy dây hai chân nhịp nhàng",
                        sets = 12,
                        reps = "100 cái",
                        durationSeconds = 840,
                        restSeconds = 25,
                        startingPosition = "Đứng thẳng cầm hai tay cầm dây nhảy, hai khuỷu tay khép sát sườn.",
                        movementSteps = "1. Đứng thẳng cầm hai tay cầm dây nhảy, hai khuỷu tay khép sát sườn.\n2. Quay cổ tay xoay dây qua đầu rồi nhún mũi chân bật nhảy nhẹ nhàng qua dây.\n3. Thắt chặt cơ bụng giữ nhịp nhảy đều đặn bằng mũi chân trên thảm tập.",
                        breathing = "Hít thở nhịp nhàng đều đặn theo nhịp bật nhảy.",
                        commonMistakes = "Co gối quá cao hoặc nhảy tiếp đất bằng cả bàn chân.",
                        modifications = "Nhảy dây không dây tại chỗ tập nhịp điệu.",
                        caloriesEstimate = 200
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn bắp chân thảm", 3, "Đứng ép gót chân sau giãn bắp chân 3 phút.")
                )
                val safety = "Lưu ý an toàn: Tiếp đất bằng nửa bàn chân trước mũi chân để giảm chấn thương gối."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Chèo thuyền máy", ignoreCase = true) -> {
                val musclesJson = """["Cơ lưng xô","Cơ tay trước","Cơ đùi","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Chèo thuyền khởi động nhịp nhẹ", 5, "Khởi động kéo nhẹ 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Kéo chèo thuyền máy tăng cơ xô lưng",
                        sets = 15,
                        reps = "20 nhịp",
                        durationSeconds = 900,
                        restSeconds = 15,
                        startingPosition = "Ngồi chắc trên yên xe đạp máy chèo thuyền, hai chân đặt chắc vào bàn đạp.",
                        movementSteps = "1. Ngồi chắc trên yên xe đạp máy chèo thuyền, hai chân đặt chắc vào bàn đạp.\n2. Nhấn mạnh hai chân đạp ra sau đồng thời ngả nhẹ người kéo tay cầm sát bụng.\n3. Từ từ duỗi tay và gập gối đưa người trượt trở lại vị trí xuất phát.",
                        breathing = "Thở ra khi đạp chân kéo tay cầm, hít vào khi trượt người trở lại.",
                        commonMistakes = "Cuộn tròn thắt lưng hoặc kéo tay trước khi đạp chân.",
                        modifications = "Kéo dây thun ngồi trên sàn giả lập chèo thuyền.",
                        caloriesEstimate = 240
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ lưng và cánh tay", 5, "Vươn hai tay lên cao duỗi lưng xô 5 phút.")
                )
                val safety = "Lưu ý an toàn: Giữ thẳng thắt lưng khi kéo, không cuộn tròn lưng làm chấn thương cột sống."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Tập cơ tay với dây thun", ignoreCase = true) -> {
                val musclesJson = """["Cơ tay sau","Cơ tay trước","Cơ cẳng tay"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khuỷu tay cổ tay", 3, "Khởi động cẳng tay 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Kéo dây thun kháng lực duỗi tay sau",
                        sets = 14,
                        reps = "15 lần",
                        durationSeconds = 840,
                        restSeconds = 15,
                        startingPosition = "Đứng dẫm một đầu dây thun kháng lực, hai tay cầm đầu dây còn lại.",
                        movementSteps = "1. Đứng dẫm một đầu dây thun kháng lực, hai tay cầm đầu dây còn lại.\n2. Co khuỷu tay duỗi thẳng tay lên cao qua đầu siết cơ tay sau.\n3. Chậm rãi gập khuỷu tay hạ dây xuống sau đầu có kiểm soát lực đàn hồi.",
                        breathing = "Thở ra khi duỗi tay lên cao, hít vào khi hạ dây xuống.",
                        commonMistakes = "Mở rộng khuỷu tay sang hai bên khi thực hiện.",
                        modifications = "Ngồi trên ghế dẫm dây thun duỗi tay sau.",
                        caloriesEstimate = 165
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn tay sau đầu", 3, "Gập tay sau đầu kéo nhẹ khuỷu tay 3 phút.")
                )
                val safety = "Lưu ý an toàn: Kiểm tra dây thun kháng lực tránh bị sờn đứt gây va đập."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Gập bụng trên ghế dốc", ignoreCase = true) -> {
                val musclesJson = """["Cơ bụng trên","Cơ bụng dưới","Cơ thắt lưng"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay lưng thắt lưng", 3, "Xoay nhẹ lưng khởi động 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Gập bụng nâng cao trên ghế dốc",
                        sets = 12,
                        reps = "15 lần",
                        durationSeconds = 840,
                        restSeconds = 25,
                        startingPosition = "Cài hai chân vào mút tựa ghế dốc, nằm ngửa hai tay đặt nhẹ hai bên tai.",
                        movementSteps = "1. Cài hai chân vào mút tựa ghế dốc, nằm ngửa hai tay đặt nhẹ hai bên tai.\n2. Dùng lực cơ bụng cuộn người nâng thân trên lên phía trước hướng về đùi.\n3. Hạ chậm thân người xuống ghế dốc giữ cơ bụng luôn gồng siết.",
                        breathing = "Thở ra khi cuộn người gập lên, hít vào khi hạ lưng xuống.",
                        commonMistakes = "Dùng lực cổ ghì kéo người lên trên.",
                        modifications = "Giảm độ dốc ghế hoặc gập bụng trên thảm phẳng.",
                        caloriesEstimate = 185
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Tư thế con rắn giãn bụng", 3, "Nằm sấp chống tay rướn ngực 3 phút.")
                )
                val safety = "Lưu ý an toàn: Không dùng tay kéo mạnh cổ khi gập người lên."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Ép ngực với tạ đơn", ignoreCase = true) -> {
                val musclesJson = """["Cơ ngực lớn","Cơ vai trước","Cơ tay sau"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động khớp vai ngực", 3, "Xoay khớp vai mở rộng ngực 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Nằm đệm ép tạ đơn phát triển cơ ngực",
                        sets = 14,
                        reps = "12 lần",
                        durationSeconds = 840,
                        restSeconds = 15,
                        startingPosition = "Nằm ngửa trên thảm tập hoặc ghế phẳng, hai tay cầm tạ đơn đẩy lên cao trên ngực.",
                        movementSteps = "1. Nằm ngửa trên thảm tập hoặc ghế phẳng, hai tay cầm tạ đơn đẩy lên cao trên ngực.\n2. Mở rộng hai tay sang hai bên hạ tạ xuống vuông góc khuỷu tay cảm nhận căng ngực.\n3. Dùng lực cơ ngực ép hai tạ đơn đẩy ngược trở lại vị trí ban đầu.",
                        breathing = "Hít vào khi mở tay hạ tạ, thở ra khi ép tạ đẩy lên.",
                        commonMistakes = "Hạ tạ quá sâu làm căng giãn khớp vai quá mức.",
                        modifications = "Ép ngực không tạ hoặc dùng dây kháng lực.",
                        caloriesEstimate = 190
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Mở rộng ngực thả lỏng", 3, "Đan tay sau lưng rướn ngực 3 phút.")
                )
                val safety = "Lưu ý an toàn: Lựa chọn trọng lượng tạ đơn vừa sức kiểm soát góc hạ tạ."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            // ---- BATCH 6 ----
            name.contains("Đẩy tạ vai đứng", ignoreCase = true) -> {
                val musclesJson = """["Cơ vai giữa","Cơ vai trước","Cơ tay sau"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay vai nhẹ với tạ", 3, "Xoay khớp vai khởi động 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Đẩy tạ đơn đứng vai (Overhead Press)",
                        sets = 14,
                        reps = "12 lần",
                        durationSeconds = 840,
                        restSeconds = 15,
                        startingPosition = "Đứng thẳng hai chân rộng bằng vai, cầm hai quả tạ đơn nâng ngang vai.",
                        movementSteps = "1. Đứng thẳng hai chân rộng bằng vai, cầm hai quả tạ đơn nâng ngang vai.\n2. Đẩy hai quả tạ qua đầu tới khi hai tay duỗi thẳng gần chạm nhau.\n3. Chậm rãi hạ tạ về vị trí ngang vai có kiểm soát trọng lượng.",
                        breathing = "Thở ra khi đẩy tạ qua đầu, hít vào khi hạ tạ xuống.",
                        commonMistakes = "Ưỡn lưng thắt lưng quá mức khi đẩy tạ nặng.",
                        modifications = "Ngồi trên ghế có tựa lưng đẩy tạ vai.",
                        caloriesEstimate = 195
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ vai sau", 3, "Vắt tay ngang ngực ép nhẹ giãn vai 3 phút.")
                )
                val safety = "Lưu ý an toàn: Thắt chặt cơ bụng thắt lưng để không bị ưỡn lưng quá đà."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Tập đùi với bóng rèn luyện", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trong","Cơ mông","Cơ đùi trước"]"""
                val warmup = listOf(
                    SimpleSectionItem("Kẹp bóng xoay hông", 5, "Khởi động hông kẹp bóng nhẹ 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Squat kẹp bóng tập đùi trong",
                        sets = 15,
                        reps = "15 lần",
                        durationSeconds = 900,
                        restSeconds = 15,
                        startingPosition = "Đứng dựa lưng vào tường, kẹp quả bóng Yoga giữa hai đầu gối.",
                        movementSteps = "1. Đứng dựa lưng vào tường, kẹp quả bóng Yoga giữa hai đầu gối.\n2. Từ từ hạ hông xuống tư thế Squat vuông góc 90 độ đồng thời siết bóng.\n3. Giữ siết bóng 2 giây rồi đẩy chân đứng thẳng trở lại vị trí ban đầu.",
                        breathing = "Hít vào khi hạ hông Squat, thở ra khi đẩy người đứng dậy.",
                        commonMistakes = "Thả lỏng lực kẹp bóng khi nâng người đứng lên.",
                        modifications = "Kẹp gối đệm hoặc gạch Yoga thay bóng.",
                        caloriesEstimate = 210
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn đùi trong thảm", 5, "Ngồi mở rộng chân áp thảm giãn đùi 5 phút.")
                )
                val safety = "Lưu ý an toàn: Đảm bảo bóng Yoga không bị trượt khi thực hiện Squat."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Cardio tiêu hao mỡ toàn thân", ignoreCase = true) -> {
                val musclesJson = """["Cơ toàn thân","Cơ tim mạch","Cơ đùi","Cơ bụng"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động nhảy nhịp nhẹ", 5, "Bật nhảy và chạy tại chỗ 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chuỗi Cardio tiêu mỡ cường độ bùng nổ",
                        sets = 20,
                        reps = "20 lần",
                        durationSeconds = 1200,
                        restSeconds = 15,
                        startingPosition = "Đứng thẳng thoải mái sẵn sàng di chuyển bùng nổ trên thảm tập.",
                        movementSteps = "1. Kết hợp bật nhảy Jumping Jacks và chạy nâng cao đùi liên hoàn.\n2. Thực hiện các nhịp Burpees bùng nổ tiêu hao mỡ thừa tối đa.\n3. Giữ nhịp thở đều và chuyển đổi liên tục giữa các bài cardio.",
                        breathing = "Hít thở nhịp nhàng chủ động theo từng động tác bật nhảy.",
                        commonMistakes = "Nín thở khi thực hiện các bài cardio cường độ cao.",
                        modifications = "Giảm nhịp độ nhảy hoặc bỏ bước bật nhảy cao.",
                        caloriesEstimate = 320
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ toàn thân", 5, "Hít thở sâu đi bộ nhẹ nhàng thả lỏng 5 phút.")
                )
                val safety = "Lưu ý an toàn: Uống đủ nước và dừng lại nếu thấy chóng mặt hoa mắt."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Chạy nước rút nhịp độ cao", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ bắp chân","Cơ mông","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động khớp cổ chân đùi", 5, "Xoay cổ chân hông và chạy bước nhỏ 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chạy nước rút quãng ngắn (Sprint HIIT)",
                        sets = 10,
                        reps = "30 giây",
                        durationSeconds = 600,
                        restSeconds = 30,
                        startingPosition = "Đứng tư thế xuất phát cúi nhẹ người mắt nhìn về phía trước.",
                        movementSteps = "1. Đứng tư thế xuất phát cúi nhẹ người mắt nhìn về phía trước.\n2. Tăng tốc chạy hết sức với tốc độ tối đa trong quãng 30 giây.\n3. Đi bộ thả lỏng 30 giây phục hồi nhịp tim rồi lặp lại đợt chạy.",
                        breathing = "Thở gấp tự nhiên khi bứt tốc, hít sâu khi đi bộ thả lỏng.",
                        commonMistakes = "Dừng khựng lại đột ngột sau khi vừa chạy nước rút.",
                        modifications = "Giảm tốc độ chạy thành đi bộ nhanh.",
                        caloriesEstimate = 290
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ bắp chân đùi", 5, "Đi bộ chậm và duỗi giãn cơ đùi 5 phút.")
                )
                val safety = "Lưu ý an toàn: Khởi động kĩ cơ đùi sau và gân kheo trước khi chạy nước rút."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Chống đẩy bùng nổ", ignoreCase = true) -> {
                val musclesJson = """["Cơ ngực bùng nổ","Cơ tay sau","Cơ vai"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động khớp cổ tay vai", 3, "Xoay cổ tay và vai 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chống đẩy bật tay khỏi thảm",
                        sets = 9,
                        reps = "10 lần",
                        durationSeconds = 540,
                        restSeconds = 15,
                        startingPosition = "Đặt hai tay chống trên thảm tập, giữ thân người thẳng như chống đẩy.",
                        movementSteps = "1. Đặt hai tay chống trên thảm tập, giữ thân người thẳng như chống đẩy.\n2. Hạ thấp ngực sát mặt thảm rồi dùng lực bùng nổ đẩy mạnh nâng tay rời thảm.\n3. Tiếp đất nhẹ nhàng bằng hai bàn tay có kiểm soát rồi lặp lại liên tục.",
                        breathing = "Hít vào khi hạ ngực xuống, thở ra dứt khoát khi bật người lên.",
                        commonMistakes = "Tiếp đất bằng tay cứng đờ làm chấn thương cổ tay.",
                        modifications = "Chống đẩy nghiêng gối bật tay nhẹ.",
                        caloriesEstimate = 220
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ ngực vai", 3, "Đan tay sau lưng ép ngực 3 phút.")
                )
                val safety = "Lưu ý an toàn: Tiếp đất bằng tay tiếp xúc nhẹ nhàng tránh tổn thương cổ tay."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Mountain Climbers leo núi", ignoreCase = true) -> {
                val musclesJson = """["Cơ bụng dưới","Cơ đùi","Cơ vai","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động cổ tay vai", 3, "Xoay cổ tay và hai vai 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chạy leo núi tại chỗ siêu tốc",
                        sets = 9,
                        reps = "45 giây",
                        durationSeconds = 540,
                        restSeconds = 15,
                        startingPosition = "Tạo tư thế Plank cao tay chống thẳng hai tay vuông góc vai trên thảm.",
                        movementSteps = "1. Tạo tư thế Plank cao tay chống thẳng hai tay vuông góc vai trên thảm.\n2. Nhanh chóng kéo một bên đầu gối hướng về phía ngực rồi thu về.\n3. Đổi chân luân phiên tốc độ cao như đang chạy leo núi tại chỗ.",
                        breathing = "Hít thở dồn dập nhịp nhàng theo từng nhịp co chân.",
                        commonMistakes = "Nhô mông quá cao hoặc để hông võng sâu.",
                        modifications = "Bản dễ hơn: Co chân chậm rãi từng bên một.",
                        caloriesEstimate = 225
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Tư thế Em bé thả lỏng", 3, "Nằm ngửa giãn lưng và thắt lưng 3 phút.")
                )
                val safety = "Lưu ý an toàn: Giữ hông cố định không nhô hông quá cao hay võng thắt lưng."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("High Knees nâng cao đùi", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ bụng dưới","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động khớp gối hông", 3, "Xoay gối và hông nhún nhảy 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Nâng cao đùi tốc độ tối đa",
                        sets = 9,
                        reps = "45 giây",
                        durationSeconds = 540,
                        restSeconds = 15,
                        startingPosition = "Đứng thẳng hai chân, hai tay gập khuỷu nâng ngang hông.",
                        movementSteps = "1. Đứng thẳng hai chân, hai tay gập khuỷu nâng ngang hông.\n2. Bật nhảy chạy tại chỗ nâng từng đầu gối lên cao chạm lòng bàn tay.\n3. Duy trì nhịp đánh tay nâng đùi siêu tốc liên tục trong 45 giây.",
                        breathing = "Hít thở nhịp nhàng bằng mũi và miệng theo tốc độ chạy.",
                        commonMistakes = "Ngả người về phía sau quá nhiều khi nâng đùi.",
                        modifications = "Nâng đùi không bật nhảy nhẹ nhàng hơn.",
                        caloriesEstimate = 230
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Thả lỏng đôi chân", 3, "Rung thả lỏng bắp chân và đùi 3 phút.")
                )
                val safety = "Lưu ý an toàn: Tiếp đất bằng nửa bàn chân trước để tránh dồn chấn động vào cột sống."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Tập cơ bụng Tabata 4 phút", ignoreCase = true) -> {
                val musclesJson = """["Cơ bụng toàn diện","Cơ lõi","Cơ liên sườn"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động cơ bụng thắt lưng", 4, "Khởi động lưng thắt lưng 4 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chuỗi Tabata siết cơ bụng 4 phút",
                        sets = 12,
                        reps = "20 giây",
                        durationSeconds = 720,
                        restSeconds = 40,
                        startingPosition = "Nằm ngửa thắt lưng dán chặt xuống thảm tập chuẩn bị gập bụng.",
                        movementSteps = "1. Thực hiện gập bụng Crunch liên tục 20 giây tối đa tốc độ.\n2. Nghỉ ngắn 10 giây rồi chuyển ngay sang bài đạp xe gập bụng liên sườn.\n3. Lặp lại 8 chu kỳ Tabata bùng nổ thiêu đốt mỡ bụng hiệu quả.",
                        breathing = "Thở ra khi siết cơ bụng, hít vào khi nhả cơ nhẹ.",
                        commonMistakes = "Thả lỏng cơ bụng trong lúc thực hiện.",
                        modifications = "Nghỉ giữa các chu kỳ dài hơn 20 giây.",
                        caloriesEstimate = 250
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Tư thế xà cạp giãn bụng", 4, "Nằm sấp vươn ngực giãn cơ bụng 4 phút.")
                )
                val safety = "Lưu ý an toàn: Luôn siết chặt cơ bụng và giữ thắt lưng áp sát thảm tập."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Tập xà đơn tăng cơ lưng", ignoreCase = true) -> {
                val musclesJson = """["Cơ lưng xô","Cơ tay trước","Cơ cẳng tay"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động khớp vai vai xô", 4, "Xoay khớp vai tay 4 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Kéo xà đơn Pull-ups phát triển lưng xô",
                        sets = 12,
                        reps = "10 lần",
                        durationSeconds = 720,
                        restSeconds = 15,
                        startingPosition = "Hai tay nắm chắc thanh xà đơn rộng hơn vai, lòng bàn tay hướng về phía trước.",
                        movementSteps = "1. Hai tay nắm chắc thanh xà đơn rộng hơn vai, lòng bàn tay hướng về phía trước.\n2. Dùng lực cơ lưng xô kéo toàn bộ thân người lên tới khi cằm vượt quá thanh xà.\n3. Chậm rãi hạ người xuống tư thế ban đầu tay duỗi thẳng có kiểm soát.",
                        breathing = "Thở ra khi kéo người lên xà, hít vào khi hạ người xuống.",
                        commonMistakes = "Vẩy chân và đung đưa thân người lấy đà kéo.",
                        modifications = "Dùng dây thun kháng lực hỗ trợ kéo xà.",
                        caloriesEstimate = 260
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Treo người giãn lưng", 4, "Thả lỏng treo người trên xà đơn 4 phút.")
                )
                val safety = "Lưu ý an toàn: Không vẩy người lấy đà swing khi kéo xà đơn."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Nâng tạ gánh đùi", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ mông","Cơ thắt lưng"]"""
                val warmup = listOf(
                    SimpleSectionItem("Squats không tạ khởi động", 5, "Khởi động khớp gối hông 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Gánh tạ đòn Squat xây dựng đùi mông",
                        sets = 20,
                        reps = "10 lần",
                        durationSeconds = 1200,
                        restSeconds = 15,
                        startingPosition = "Đặt thanh tạ đòn trên cơ cầu vai, hai tay nắm chắc thanh tạ đứng thẳng.",
                        movementSteps = "1. Đặt thanh tạ đòn trên cơ cầu vai, hai tay nắm chắc thanh tạ đứng thẳng.\n2. Đẩy hông ra sau hạ thấp người tới khi đùi song song mặt thảm.\n3. Nhấn mạnh hai bàn chân đẩy người đứng thẳng trở lại vị trí ban đầu.",
                        breathing = "Hít vào khi hạ hông xuống, thở ra dứt khoát khi đứng dậy.",
                        commonMistakes = "Để hai đầu gối chụm vào nhau khi đẩy người lên.",
                        modifications = "Tập Squat với tạ đơn cầm trước ngực.",
                        caloriesEstimate = 350
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn đùi và thắt lưng", 5, "Cúi gập người giãn cơ đùi mông 5 phút.")
                )
                val safety = "Lưu ý an toàn: Sử dụng đai lưng bảo vệ và luôn giữ thắt lưng thẳng khi gánh tạ."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            // ---- BATCH 7 ----
            name.contains("Đập dây thừng thể lực", ignoreCase = true) -> {
                val musclesJson = """["Cơ vai","Cơ tay trước","Cơ lõi","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay khớp vai tay", 3, "Xoay khớp vai tay 3 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Quật dây thừng thể lực bùng nổ",
                        sets = 9,
                        reps = "30 giây",
                        durationSeconds = 540,
                        restSeconds = 30,
                        startingPosition = "Đứng hơi hạ gối tư thế Squat nhẹ, hai tay cầm hai đầu dây thừng thể lực.",
                        movementSteps = "1. Đứng hơi hạ gối tư thế Squat nhẹ, hai tay cầm hai đầu dây thừng thể lực.\n2. Đánh hai tay lên xuống luân phiên tạo sóng dây thừng bùng nổ.\n3. Duy trì lực quật dây mạnh mẽ trong 30 giây liên tục mỗi hiệp.",
                        breathing = "Hít thở dồn dập tự nhiên theo nhịp đập dây.",
                        commonMistakes = "Đứng thẳng chân và thả lỏng cơ lõi bụng.",
                        modifications = "Quật dây đơn một tay luân phiên nhẹ hơn.",
                        caloriesEstimate = 240
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ vai cánh tay", 3, "Vắt tay qua ngực giãn vai 3 phút.")
                )
                val safety = "Lưu ý an toàn: Siết chặt cơ bụng lõi để giữ tư thế đứng vững chãi."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Đẩy tạ đĩa nằm", ignoreCase = true) -> {
                val musclesJson = """["Cơ ngực lớn","Cơ vai trước","Cơ tay sau"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động khớp vai ngực", 5, "Xoay khớp vai khởi động 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Nằm ghế đẩy tạ đòn Bench Press",
                        sets = 15,
                        reps = "10 lần",
                        durationSeconds = 900,
                        restSeconds = 15,
                        startingPosition = "Nằm ngửa trên ghế tập phẳng, hai tay nắm thanh tạ đòn rộng hơn vai.",
                        movementSteps = "1. Nằm ngửa trên ghế tập phẳng, hai tay nắm thanh tạ đòn rộng hơn vai.\n2. Nhấc tạ ra khỏi giá, từ từ hạ tạ đòn xuống chạm nhẹ giữa ngực.\n3. Dùng lực cơ ngực đẩy thanh tạ dứt khoát thẳng lên vị trí ban đầu.",
                        breathing = "Hít vào khi hạ tạ xuống ngực, thở ra khi đẩy tạ lên.",
                        commonMistakes = "Nẩy tạ bật lên từ ngực hoặc nín thở đẩy tạ.",
                        modifications = "Nằm đẩy tạ đơn nhẹ hơn trên thảm.",
                        caloriesEstimate = 310
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn ngực trên thảm", 5, "Đan tay ngửa ngực kéo giãn 5 phút.")
                )
                val safety = "Lưu ý an toàn: Nhờ người đỡ tạ khi tập luyện với mức tạ đòn nặng."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Kéo tạ lưng", ignoreCase = true) -> {
                val musclesJson = """["Cơ lưng dưới","Cơ đùi sau","Cơ mông","Cơ toàn thân"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động khớp lưng hông", 5, "Cúi gập người xoay hông 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Deadlift kéo tạ đòn tăng sức mạnh toàn thân",
                        sets = 20,
                        reps = "10 lần",
                        durationSeconds = 1200,
                        restSeconds = 15,
                        startingPosition = "Đứng áp sát thanh tạ đòn, hai chân rộng bằng hông cúi người nắm tạ.",
                        movementSteps = "1. Đứng áp sát thanh tạ đòn, hai chân rộng bằng hông cúi người nắm tạ.\n2. Gồng chặt cơ lưng siết mông đẩy hông kéo thanh tạ đứng thẳng lên.\n3. Từ từ hạ tạ theo đường đùi xuống sát đất có kiểm soát trọng lượng.",
                        breathing = "Hít sâu trước khi kéo, thở ra ở đỉnh động tác đứng thẳng.",
                        commonMistakes = "Cong tròn lưng khi nhấc tạ từ mặt đất lên.",
                        modifications = "Kéo tạ đơn Deadlift hai tay nhẹ hơn.",
                        caloriesEstimate = 360
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ lưng và đùi sau", 5, "Tư thế em bé kéo giãn thắt lưng 5 phút.")
                )
                val safety = "Lưu ý an toàn: Tuyệt đối không cong lưng tròn lưng khi thực hiện Deadlift."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Quật tạ ấm", ignoreCase = true) -> {
                val musclesJson = """["Cơ vai bùng nổ","Cơ lưng","Cơ mông","Cơ toàn thân"]"""
                val warmup = listOf(
                    SimpleSectionItem("Xoay vai hông tạ ấm", 4, "Khởi động vai hông tạ ấm 4 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Quật tạ ấm một tay Kettlebell Snatch",
                        sets = 12,
                        reps = "12 lần",
                        durationSeconds = 720,
                        restSeconds = 15,
                        startingPosition = "Cầm tạ ấm một tay giữa hai chân, nhún hông lấy đà vung tạ lên.",
                        movementSteps = "1. Cầm tạ ấm một tay giữa hai chân, nhún hông lấy đà vung tạ lên.\n2. Dùng lực bộc phát từ hông kéo tạ ấm thẳng lên cao qua đầu.\n3. Khóa chắc khớp vai ở vị trí đỉnh rồi hạ tạ về lại tư thế ban đầu.",
                        breathing = "Thở ra bùng nổ khi quật tạ lên qua đầu, hít vào khi hạ tạ.",
                        commonMistakes = "Để tạ lật đập mạnh vào cẳng tay khi lên đỉnh.",
                        modifications = "Quật tạ ấm hai tay vung ngang vai.",
                        caloriesEstimate = 270
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn vai và đùi sau", 4, "Gập người kéo giãn vai đùi 4 phút.")
                )
                val safety = "Lưu ý an toàn: Kiểm soát quai tạ ấm tránh làm lật cổ tay khi tạ lên cao."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Chạy máy dốc cường độ cao", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi","Cơ bắp chân","Cơ mông","Cơ tim mạch"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động đi bộ dốc", 5, "Đi bộ trên máy dốc nhẹ 5 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Chạy máy nâng độ dốc tối đa",
                        sets = 15,
                        reps = "1 phút",
                        durationSeconds = 900,
                        restSeconds = 0,
                        startingPosition = "Đứng trên thảm chạy máy, chỉnh độ dốc nâng cao sẵn sàng.",
                        movementSteps = "1. Điều chỉnh độ dốc máy chạy lên mức 8 tới 12 phần trăm độ dốc.\n2. Duy trì bước chạy dốc mạnh mẽ cuộn cơ đùi và bắp chân liên tục.\n3. Thắt chặt cơ bụng giữ người hơi nghiêng về phía trước theo độ dốc.",
                        breathing = "Hít thở nhịp nhàng đều đặn theo từng bước chạy.",
                        commonMistakes = "Vịn hai tay chắc vào tay cầm làm giảm hiệu quả.",
                        modifications = "Đi bộ dốc nhanh thay vì chạy dốc.",
                        caloriesEstimate = 330
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Đi bộ thả lỏng dốc", 5, "Giảm độ dốc đi bộ chậm thả lỏng 5 phút.")
                )
                val safety = "Lưu ý an toàn: Gài dây khóa an toàn máy chạy vào áo trong quá trình chạy dốc."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Đẩy xe tạ thể lực", ignoreCase = true) -> {
                val musclesJson = """["Cơ đùi trước","Cơ bắp chân","Cơ mông","Cơ core"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động khớp gối cổ chân", 4, "Khởi động gối cổ chân 4 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Đẩy xe tạ thể lực Sled Push bùng nổ",
                        sets = 12,
                        reps = "30 giây",
                        durationSeconds = 720,
                        restSeconds = 30,
                        startingPosition = "Hai tay nắm chắc tay cầm xe tạ, người nghiêng 45 độ so với mặt đất.",
                        movementSteps = "1. Hai tay nắm chắc tay cầm xe tạ, người nghiêng 45 độ so với mặt đất.\n2. Dùng lực hai chân miết mạnh xuống sàn đẩy xe tạ lao về phía trước.\n3. Giữ nhịp bước chân bùng nổ liên tục đẩy xe tạ theo chiều dài phòng tập.",
                        breathing = "Thở mạnh dồn dập theo từng bước miết đùi đẩy xe tạ.",
                        commonMistakes = "Võng thắt lưng hoặc gập khuỷu tay khi đẩy.",
                        modifications = "Giảm bớt đĩa tạ trên xe đẩy.",
                        caloriesEstimate = 290
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Giãn cơ chân đùi", 4, "Cúi gập người giãn bắp chân đùi 4 phút.")
                )
                val safety = "Lưu ý an toàn: Giữ thẳng cột sống lưng không bị ưỡn võng lưng khi đẩy nặng."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            name.contains("Đánh xà đơn đu người quay", ignoreCase = true) -> {
                val musclesJson = """["Cơ lưng xô","Cơ ngực","Cơ tay sau","Cơ vai"]"""
                val warmup = listOf(
                    SimpleSectionItem("Khởi động vai khớp cổ tay", 4, "Khởi động vai và cổ tay 4 phút.")
                )
                val exercises = listOf(
                    ExerciseDetailItem(
                        name = "Đánh xà đơn đu người nâng cao Muscle-ups",
                        sets = 12,
                        reps = "8 lần",
                        durationSeconds = 720,
                        restSeconds = 15,
                        startingPosition = "Đu người trên xà đơn, nhún người lấy đà kéo xà mạnh bùng nổ.",
                        movementSteps = "1. Đu người trên xà đơn, nhún người lấy đà kéo xà mạnh bùng nổ.\n2. Chuyển khớp cổ tay vọt người lên trên thanh xà thành tư thế chống đẩy.\n3. Đẩy thẳng hai tay trên xà rồi chậm rãi hạ người xuống tư thế đu xà.",
                        breathing = "Thở ra bùng nổ khi vọt người lên trên xà, hít vào khi hạ xuống.",
                        commonMistakes = "Thiếu lực giật vai và lật cổ tay không kịp thời.",
                        modifications = "Tập kipping pull-ups kết hợp chống đẩy xà đơn.",
                        caloriesEstimate = 285
                    )
                )
                val cooldown = listOf(
                    SimpleSectionItem("Treo người kéo giãn", 4, "Treo người thả lỏng trên xà đơn 4 phút.")
                )
                val safety = "Lưu ý an toàn: Đảm bảo khớp vai và cổ tay đã được làm nóng thật kỹ."

                WorkoutDetailResult(musclesJson, SimpleSectionItem.toJsonArrayStr(warmup), ExerciseDetailItem.toJsonArrayStr(exercises), SimpleSectionItem.toJsonArrayStr(cooldown), safety)
            }

            else -> null
        }
    }
}
