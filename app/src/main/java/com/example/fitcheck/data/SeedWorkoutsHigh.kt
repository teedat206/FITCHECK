package com.example.fitcheck.data

import com.example.fitcheck.data.entity.WorkoutEntity

object SeedWorkoutsHigh {
    fun getWorkouts(): List<WorkoutEntity> {
        val intensity = SeedData.INTENSITY_HIGH

        fun createWorkout(
            name: String,
            durationMinutes: Int,
            hasEquipment: Boolean,
            caloriesBurned: Int,
            description: String,
            steps: String
        ): WorkoutEntity {
            val detail = SeedDetailDataHelper.getIndividualWorkoutDetail(name)
            return if (detail != null) {
                WorkoutEntity(
                    name = name,
                    intensity = intensity,
                    durationMinutes = durationMinutes,
                    hasEquipment = hasEquipment,
                    caloriesBurned = caloriesBurned,
                    description = description,
                    steps = steps,
                    muscleGroupsJson = detail.muscleGroupsJson,
                    warmupJson = detail.warmupJson,
                    structuredExercisesJson = detail.exercisesJson,
                    cooldownJson = detail.cooldownJson,
                    safetyNotes = detail.safetyNotes,
                    hasDetail = true
                )
            } else {
                WorkoutEntity(
                    name = name,
                    intensity = intensity,
                    durationMinutes = durationMinutes,
                    hasEquipment = hasEquipment,
                    caloriesBurned = caloriesBurned,
                    description = description,
                    steps = steps,
                    muscleGroupsJson = null,
                    warmupJson = null,
                    structuredExercisesJson = null,
                    cooldownJson = null,
                    safetyNotes = null,
                    hasDetail = false
                )
            }
        }

        return listOf(
            // ---- Không dụng cụ (10 bài) ----
            createWorkout("Cardio tiêu hao mỡ toàn thân", 30, false, 320, "Bài tập cường độ cao. Lưu ý an toàn: Dừng lại nếu thấy chóng mặt hoặc kiệt sức.", "1. Khởi động 5 phút\n2. Burpees & Jumping Jacks 20 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Plank & Sức mạnh cơ lõi", 15, false, 230, "Tăng cường cơ bụng 6 múi và cột sống. Lưu ý an toàn: Dừng lại nếu thấy đau thắt lưng.", "1. Khởi động 3 phút\n2. Plank 60s x 4 hiệp 9 phút\n3. Thả lỏng 3 phút"),
            createWorkout("HIIT cường độ cao bùng nổ", 20, false, 280, "Tăng tốc trao đổi chất. Lưu ý an toàn: Dừng lại nếu chóng mặt.", "1. Khởi động 4 phút\n2. 40s tập 20s nghỉ x 12 hiệp 12 phút\n3. Thả lỏng 4 phút"),
            createWorkout("Burpees liên hoàn đốt năng lượng", 20, false, 300, "Tập luyện sức bền bùng nổ. Lưu ý an toàn: Dừng lại nếu thấy chóng mặt.", "1. Khởi động 4 phút\n2. Burpees 12 phút\n3. Thả lỏng 4 phút"),
            createWorkout("Chạy nước rút nhịp độ cao", 20, false, 290, "Chạy tốc độ tối đa theo quãng ngắn. Lưu ý an toàn: Dừng lại nếu thấy đau cơ gân.", "1. Khởi động 5 phút\n2. Chạy nước rút 10 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Chống đẩy bùng nổ (Plyometric Push-ups)", 15, false, 220, "Phát triển sức mạnh cơ ngực tối đa. Lưu ý an toàn: Dừng lại nếu đau cổ tay.", "1. Khởi động cổ tay 3 phút\n2. Chống đẩy bật tay 9 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Jump Squat bật nhảy cao", 20, false, 270, "Bật nhảy phát triển sức mạnh đùi mông. Lưu ý an toàn: Dừng lại nếu đau khớp gối.", "1. Khởi động gối 4 phút\n2. Bật nhảy squat 12 phút\n3. Thả lỏng 4 phút"),
            createWorkout("Mountain Climbers leo núi siêu tốc", 15, false, 225, "Siết cơ bụng và đốt calo nhanh. Lưu ý an toàn: Dừng lại nếu chóng mặt.", "1. Khởi động 3 phút\n2. Leo núi tại chỗ 9 phút\n3. Thả lỏng 3 phút"),
            createWorkout("High Knees nâng cao đùi tốc độ", 15, false, 230, "Tăng nhịp tim bùng nổ. Lưu ý an toàn: Dừng lại nếu mệt dốc.", "1. Khởi động 3 phút\n2. Nâng cao đùi siêu tốc 9 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Tập cơ bụng Tabata 4 phút bùng nổ", 20, false, 250, "Tabata cơ bụng săn chắc. Lưu ý an toàn: Dừng lại nếu đau thắt lưng.", "1. Khởi động 4 phút\n2. Tabata bụng 12 phút\n3. Thả lỏng 4 phút"),

            // ---- Có dụng cụ (10 bài) ----
            createWorkout("Nhảy dây gia tăng thể lực", 15, true, 225, "Tăng nhịp tim bùng nổ. Lưu ý an toàn: Dừng lại nếu chóng mặt.", "1. Khởi động cổ chân 3 phút\n2. Nhảy dây tốc độ 9 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Tập xà đơn tăng cơ lưng", 20, true, 260, "Kéo xà phát triển cơ xô và lưng. Lưu ý an toàn: Dừng lại nếu đau vai.", "1. Khởi động vai 4 phút\n2. Kéo xà đơn 12 phút\n3. Thả lỏng 4 phút"),
            createWorkout("Nâng tạ gánh đùi (Barbell Squat)", 30, true, 350, "Sức mạnh cơ đùi mông tối đa. Lưu ý an toàn: Dừng lại nếu đau cột sống.", "1. Khởi động 5 phút\n2. Gánh tạ 20 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Đập dây thừng thể lực (Battle Ropes)", 15, true, 240, "Vận động tay vai cường độ bùng nổ. Lưu ý an toàn: Dừng lại nếu chóng mặt.", "1. Khởi động 3 phút\n2. Đập dây thừng 9 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Đẩy tạ đĩa nằm (Bench Press)", 25, true, 310, "Tập ngực nặng với tạ đòn. Lưu ý an toàn: Dừng lại nếu đau khớp vai.", "1. Khởi động vai 5 phút\n2. Nằm đẩy tạ đòn 15 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Kéo tạ lưng (Deadlift)", 30, true, 360, "Bài tập sức mạnh toàn thân kinh điển. Lưu ý an toàn: Dừng lại nếu đau thắt lưng.", "1. Khởi động lưng 5 phút\n2. Deadlift chuẩn phom 20 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Quật tạ ấm (Kettlebell Snatch)", 20, true, 270, "Tốc độ và sức mạnh toàn thân. Lưu ý an toàn: Dừng lại nếu mỏi cổ tay.", "1. Khởi động 4 phút\n2. Quật tạ ấm 12 phút\n3. Thả lỏng 4 phút"),
            createWorkout("Chạy máy dốc cường độ cao", 25, true, 330, "Chạy dốc đốt calo tối đa. Lưu ý an toàn: Dừng lại nếu chóng mặt.", "1. Khởi động 5 phút\n2. Chạy máy nâng dốc 15 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Đẩy xe tạ thể lực (Sled Push)", 20, true, 290, "Tăng sức bộc phát cơ chân. Lưu ý an toàn: Dừng lại nếu thở dốc kiệt sức.", "1. Khởi động 4 phút\n2. Đẩy xe tạ 12 phút\n3. Thả lỏng 4 phút"),
            createWorkout("Đánh xà đơn đu người quay (Muscle-ups)", 20, true, 285, "Kỹ thuật kéo xà nâng cao. Lưu ý an toàn: Dừng lại nếu đau khuỷu tay.", "1. Khởi động 4 phút\n2. Muscle-ups 12 phút\n3. Thả lỏng 4 phút")
        )
    }
}
