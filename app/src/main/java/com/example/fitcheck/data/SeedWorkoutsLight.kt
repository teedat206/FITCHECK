package com.example.fitcheck.data

import com.example.fitcheck.data.entity.WorkoutEntity

object SeedWorkoutsLight {
    fun getWorkouts(): List<WorkoutEntity> {
        val intensity = SeedData.INTENSITY_LIGHT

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
            createWorkout("Đi bộ nhanh buổi sáng", 30, false, 150, "Cardio nhẹ nhàng, phù hợp người mới bắt đầu.", "1. Khởi động 3 phút\n2. Đi bộ nhanh 25 phút\n3. Thả lỏng 2 phút"),
            createWorkout("Giãn cơ cổ vai gáy", 15, false, 60, "Thả lỏng cơ bắp sau khi ngồi làm việc lâu.", "1. Xoay cổ nhẹ nhàng 3 phút\n2. Kéo giãn tay vai 7 phút\n3. Thở sâu 5 phút"),
            createWorkout("Đi dạo công viên", 40, false, 145, "Vận động nhẹ nhàng thư thái tinh thần.", "1. Khởi động khớp 5 phút\n2. Bước đều nhịp 30 phút\n3. Hít thở sâu thả lỏng 5 phút"),
            createWorkout("Làm nóng & xoay khớp nhẹ", 10, false, 40, "Bài tập khởi động nhẹ nhàng đầu ngày.", "1. Xoay cổ tay cổ chân 3 phút\n2. Vươn vai hít thở 4 phút\n3. Thả lỏng toàn thân 3 phút"),
            createWorkout("Tập cơ sàn chậu & hông", 15, false, 70, "Tăng sự linh hoạt cơ hông và thắt lưng.", "1. Xoay hông nhẹ nhàng 3 phút\n2. Nghiêng người hai bên 7 phút\n3. Thả lỏng thắt lưng 5 phút"),
            createWorkout("Nâng gót chân & kiễng chân", 12, false, 50, "Tăng cường sức bền bắp chân.", "1. Đứng thẳng người 2 phút\n2. Kiễng gót 20 lần x 3 hiệp 7 phút\n3. Thả lỏng bắp chân 3 phút"),
            createWorkout("Kéo giãn đùi sau & lưng", 15, false, 65, "Giảm căng cơ đùi sau và thắt lưng.", "1. Đứng cúi người nhẹ 3 phút\n2. Kéo giãn chân trái phải 7 phút\n3. Thả lỏng đùi 5 phút"),
            createWorkout("Cúi gập người thư giãn", 10, false, 45, "Giảm áp lực cột sống sau giờ làm.", "1. Đứng thẳng hít sâu 2 phút\n2. Thả lỏng tay cúi gập 5 phút\n3. Đứng dậy hít thở 3 phút"),
            createWorkout("Xoay tay & ngực mở rộng", 12, false, 55, "Mở rộng lồng ngực và linh hoạt vai.", "1. Xoay khớp vai 3 phút\n2. Mở rộng tay ngang 6 phút\n3. Thả lỏng cánh tay 3 phút"),
            createWorkout("Mông & đùi nhẹ nhàng", 15, false, 75, "Kích hoạt cơ mông nhẹ nhàng.", "1. Đá chân sau nhẹ 3 phút\n2. Đứng nâng đùi 7 phút\n3. Thả lỏng cơ chân 5 phút"),

            // ---- Có dụng cụ (10 bài) ----
            createWorkout("Yoga thư giãn cơ bản", 20, true, 90, "Giãn cơ, tăng linh hoạt và giảm căng thẳng.", "1. Chào mặt trời 5 phút\n2. Tư thế chó úp mặt 10 phút\n3. Tư thế em bé 5 phút"),
            createWorkout("Giãn cơ với thảm tập", 15, true, 65, "Thả lỏng toàn thân trên thảm.", "1. Nằm ngửa hít thở 3 phút\n2. Kéo gối sát ngực 7 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Kéo dây kháng lực vai", 15, true, 80, "Mở rộng vai với dây kháng lực nhẹ.", "1. Cầm dây rộng bằng vai 3 phút\n2. Kéo sang hai bên 7 phút\n3. Thả lỏng vai 5 phút"),
            createWorkout("Cuộn bọt đùi & lưng (Foam Roller)", 20, true, 75, "Massage thả lỏng cơ đùi và lưng bằng con lăn.", "1. Lăn cơ đùi trước 5 phút\n2. Lăn cơ lưng 10 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Tập tạ nhẹ thả lỏng tay", 15, true, 85, "Vận động tay nhẹ nhàng với tạ 1kg.", "1. Khởi động cổ tay 3 phút\n2. Nâng tạ nhẹ 7 phút\n3. Thả lỏng cánh tay 5 phút"),
            createWorkout("Xoay vòng lắc hông (Hula Hoop)", 20, true, 100, "Vận động hông nhẹ nhàng với vòng.", "1. Xoay hông nhẹ 3 phút\n2. Lắc vòng nhịp nhàng 12 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Đạp xe trong nhà nhịp nhẹ", 25, true, 120, "Thả lỏng khớp gối với xe đạp tập.", "1. Đạp chậm 5 phút\n2. Đạp nhịp nhàng 15 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Ép dẻo với thảm Yoga", 20, true, 85, "Tăng độ dẻo dai cột sống.", "1. Tư thế con mèo 5 phút\n2. Tư thế xà cạp 10 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Tập gậy gỗ linh hoạt vai", 15, true, 60, "Giảm mỏi vai với gậy tập.", "1. Đưa gậy qua đầu 3 phút\n2. Xoay gậy hai bên 7 phút\n3. Thả lỏng 5 phút"),
            createWorkout("Bóng tập Yoga dẻo dai", 20, true, 95, "Tập cân bằng trên bóng Yoga.", "1. Ngồi cân bằng 5 phút\n2. Ngửa lưng trên bóng 10 phút\n3. Thả lỏng 5 phút")
        )
    }
}
