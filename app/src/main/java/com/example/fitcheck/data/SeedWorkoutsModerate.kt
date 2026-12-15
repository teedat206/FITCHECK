package com.example.fitcheck.data

import com.example.fitcheck.data.entity.WorkoutEntity

object SeedWorkoutsModerate {
    fun getWorkouts(): List<WorkoutEntity> {
        val intensity = SeedData.INTENSITY_MODERATE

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
            createWorkout("Chạy bộ tại chỗ", 25, false, 220, "Tăng nhịp tim và đốt calo toàn thân hiệu quả.", "1. Khởi động 3 phút\n2. Nâng cao đùi vừa phải 20 phút\n3. Thả lỏng 2 phút"),
            createWorkout("Squat & Đùi thon gọn", 20, false, 190, "Tập trung nhóm cơ chân và vòng 3.", "1. Khởi động khớp gối 3 phút\n2. Hạ mông vuông góc 14 phút\n3. Thả lỏng đùi 3 phút"),
            createWorkout("Bơi lội tự do", 30, false, 260, "Sức bền toàn thân dưới nước.", "1. Khởi động trên bờ 5 phút\n2. Bơi nhịp nhàng 20 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Aerobic sôi động tại nhà", 25, false, 210, "Nhảy theo nhịp nhạc tăng dẻo dai.", "1. Khởi động nhẹ 5 phút\n2. Nhảy aerobic 15 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Chạy nâng cao đùi & gót chạm mông", 20, false, 180, "Tăng sự linh hoạt đôi chân.", "1. Khởi động 3 phút\n2. Chạy luân phiên 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Jumping Jacks nhịp đều", 15, false, 160, "Bật nhảy toàn thân gia tăng trao đổi chất.", "1. Khởi động 3 phút\n2. Bật nhảy 3 hiệp 9 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Gập bụng Crunch săn chắc", 20, false, 170, "Tập trung vào nhóm cơ bụng trên.", "1. Khởi động lưng 3 phút\n2. Gập bụng 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Lunge bước chân gập gối", 20, false, 195, "Tăng sức mạnh đùi và cân bằng bắp chân.", "1. Khởi động khớp hông 3 phút\n2. Bước lunge luân phiên 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Chống đẩy nghiêng gối (Knee Push-ups)", 15, false, 155, "Tập ngực và tay sau nhẹ nhàng.", "1. Khởi động vai 3 phút\n2. Chống đẩy quỳ gối 9 phút\n3. Thả lỏng vai 3 phút"),
            createWorkout("Đá chân sau & Mông đùi", 20, false, 175, "Củng cố cơ mông săn chắc.", "1. Khởi động hông 3 phút\n2. Quỳ đá chân sau 14 phút\n3. Thả lỏng 3 phút"),

            // ---- Có dụng cụ (10 bài) ----
            createWorkout("Đạp xe thể thao", 30, true, 250, "Săn chắc cơ đùi và tăng sức bền tim mạch.", "1. Khởi động 5 phút\n2. Đạp xe nhịp nhàng 20 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Tập tạ tay săn chắc", 20, true, 180, "Phát triển cơ bắp tay và vai gọn gàng.", "1. Khởi động tay 3 phút\n2. Nâng tạ 2-4kg 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Tập tạ ấm (Kettlebell) toàn thân", 25, true, 230, "Sức mạnh bùng nổ với tạ ấm.", "1. Khởi động 5 phút\n2. Vung tạ ấm 15 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Nhảy dây nhịp độ vừa", 20, true, 200, "Gia tăng nhịp tim và sức bền đôi chân.", "1. Khởi động cổ chân 3 phút\n2. Nhảy dây nhịp đều 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Chèo thuyền máy (Rowing Machine)", 25, true, 240, "Tăng cường sức mạnh lưng và tay.", "1. Khởi động 5 phút\n2. Chèo thuyền nhịp nhàng 15 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Tập cơ tay với dây thun", 20, true, 165, "Săn chắc tay sau và cẳng tay.", "1. Khởi động 3 phút\n2. Kéo dây thun 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Gập bụng trên ghế dốc", 20, true, 185, "Tác động sâu nhóm cơ bụng.", "1. Khởi động lưng 3 phút\n2. Gập bụng trên ghế 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Ép ngực với tạ đơn", 20, true, 190, "Săn chắc cơ ngực trên thảm tập.", "1. Khởi động vai 3 phút\n2. Nằm ép tạ đơn 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Đẩy tạ vai đứng", 20, true, 195, "Phát triển nhóm cơ vai toàn diện.", "1. Khởi động khớp vai 3 phút\n2. Đẩy tạ qua đầu 14 phút\n3. Thả lỏng 3 phút"),
            createWorkout("Tập đùi với bóng rèn luyện", 25, true, 210, "Củng cố cơ đùi trong và mông.", "1. Khởi động 5 phút\n2. Kẹp bóng squat 15 phút\n3. Thả lỏng 5 phút")
        )
    }
}
