package com.example.fitcheck.ui.detail

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Typeface
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.example.fitcheck.data.entity.MealEntity
import com.example.fitcheck.data.entity.WorkoutEntity
import com.example.fitcheck.data.model.ExerciseDetailItem
import com.example.fitcheck.data.model.IngredientItem
import com.example.fitcheck.data.model.RecipeStepItem
import com.example.fitcheck.data.model.SimpleSectionItem
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import org.json.JSONArray

object DetailBottomSheetDialogs {

    fun showMealDetail(
        context: Context,
        meal: MealEntity,
        onBookmarkToggle: ((MealEntity) -> Unit)? = null
    ) {
        val dialog = BottomSheetDialog(context)
        val density = context.resources.displayMetrics.density

        val scrollView = ScrollView(context).apply {
            isFillViewport = true
            setBackgroundColor(Color.parseColor("#F9FAFB"))
        }

        val container = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding((20 * density).toInt(), (20 * density).toInt(), (20 * density).toInt(), (24 * density).toInt())
        }

        // Title & Header info
        val tvTitle = TextView(context).apply {
            text = meal.name
            textSize = 22f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#111827"))
        }

        val servingsText = if (meal.servings > 1) " · Khẩu phần: ${meal.servings} người" else ""
        val tvSubHeader = TextView(context).apply {
            text = "Loại bữa: ${meal.mealType} · ${meal.calories} kcal/khẩu phần · ${meal.prepTimeMinutes} phút$servingsText"
            textSize = 13f
            setTextColor(Color.parseColor("#1B6B45"))
            setPadding(0, (4 * density).toInt(), 0, (12 * density).toInt())
        }

        val tvDesc = TextView(context).apply {
            text = meal.description
            textSize = 14f
            setTextColor(Color.parseColor("#4B5563"))
            setPadding(0, 0, 0, (16 * density).toInt())
        }

        container.addView(tvTitle)
        container.addView(tvSubHeader)
        container.addView(tvDesc)

        if (meal.hasDetail) {
            // Parse structured ingredients
            val structuredIngs = IngredientItem.parseListJson(meal.structuredIngredientsJson)
            if (structuredIngs.isNotEmpty()) {
                val cardIngs = MaterialCardView(context).apply {
                    radius = 16 * density
                    setCardBackgroundColor(Color.WHITE)
                    strokeColor = Color.parseColor("#E5E7EB")
                    strokeWidth = (1 * density).toInt()
                    elevation = 0f
                    layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                        bottomMargin = (16 * density).toInt()
                    }
                }

                val ingsLayout = LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding((16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt())
                }

                val tvIngsHeader = TextView(context).apply {
                    text = "NGUYÊN LIỆU CHI TIẾT (${structuredIngs.size} mục)"
                    textSize = 14f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.parseColor("#1B6B45"))
                    setPadding(0, 0, 0, (12 * density).toInt())
                }
                ingsLayout.addView(tvIngsHeader)

                var sumKcal = 0
                structuredIngs.forEach { item ->
                    sumKcal += item.calories
                    val row = LinearLayout(context).apply {
                        orientation = LinearLayout.HORIZONTAL
                        setPadding(0, (4 * density).toInt(), 0, (4 * density).toInt())
                    }
                    val tvIngName = TextView(context).apply {
                        text = "• ${item.name} (${item.quantity.toInt()} ${item.unit})"
                        textSize = 14f
                        setTextColor(Color.parseColor("#1F2937"))
                        layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
                    }
                    val tvIngKcal = TextView(context).apply {
                        text = "${item.calories} kcal"
                        textSize = 13f
                        setTypeface(null, Typeface.BOLD)
                        setTextColor(Color.parseColor("#6B7280"))
                    }
                    row.addView(tvIngName)
                    row.addView(tvIngKcal)
                    ingsLayout.addView(row)
                }

                val avgPerServing = (sumKcal.toDouble() / meal.servings).toInt()
                val tvTotalSum = TextView(context).apply {
                    text = "Tổng nguyên liệu: ${sumKcal} kcal (~${avgPerServing} kcal/khẩu phần)"
                    textSize = 12f
                    setTypeface(null, Typeface.ITALIC)
                    setTextColor(Color.parseColor("#1B6B45"))
                    setPadding(0, (8 * density).toInt(), 0, 0)
                }
                ingsLayout.addView(tvTotalSum)
                cardIngs.addView(ingsLayout)
                container.addView(cardIngs)
            }

            // Parse Recipe Steps
            val recipeSteps = RecipeStepItem.parseListJson(meal.recipeStepsJson)
            if (recipeSteps.isNotEmpty()) {
                val cardSteps = MaterialCardView(context).apply {
                    radius = 16 * density
                    setCardBackgroundColor(Color.WHITE)
                    strokeColor = Color.parseColor("#E5E7EB")
                    strokeWidth = (1 * density).toInt()
                    elevation = 0f
                    layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                        bottomMargin = (16 * density).toInt()
                    }
                }

                val stepsLayout = LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding((16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt())
                }

                val tvStepsHeader = TextView(context).apply {
                    text = "HƯỚNG DẪN CÁC BƯỚC NẤU"
                    textSize = 14f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.parseColor("#1B6B45"))
                    setPadding(0, 0, 0, (12 * density).toInt())
                }
                stepsLayout.addView(tvStepsHeader)

                recipeSteps.forEach { step ->
                    val stepHeader = TextView(context).apply {
                        val timeStr = if (step.durationMinutes != null) " (${step.durationMinutes} phút)" else ""
                        text = "Bước ${step.order}: ${step.title}$timeStr"
                        textSize = 14f
                        setTypeface(null, Typeface.BOLD)
                        setTextColor(Color.parseColor("#111827"))
                        setPadding(0, (6 * density).toInt(), 0, (2 * density).toInt())
                    }
                    val stepBody = TextView(context).apply {
                        text = step.description
                        textSize = 13.5f
                        setTextColor(Color.parseColor("#4B5563"))
                        setPadding(0, 0, 0, (8 * density).toInt())
                    }
                    stepsLayout.addView(stepHeader)
                    stepsLayout.addView(stepBody)
                }
                cardSteps.addView(stepsLayout)
                container.addView(cardSteps)
            }

            // Tips
            if (!meal.tips.isNullOrBlank()) {
                val cardTip = MaterialCardView(context).apply {
                    radius = 12 * density
                    setCardBackgroundColor(Color.parseColor("#FEF3C7"))
                    strokeWidth = 0
                    elevation = 0f
                    layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                        bottomMargin = (16 * density).toInt()
                    }
                }
                val tipLayout = LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding((14 * density).toInt(), (12 * density).toInt(), (14 * density).toInt(), (12 * density).toInt())
                }
                val tvTipTitle = TextView(context).apply {
                    text = "💡 MẸO NẤU NGON"
                    textSize = 13f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.parseColor("#92400E"))
                }
                val tvTipBody = TextView(context).apply {
                    text = meal.tips
                    textSize = 13f
                    setTextColor(Color.parseColor("#78350F"))
                    setPadding(0, (4 * density).toInt(), 0, 0)
                }
                tipLayout.addView(tvTipTitle)
                tipLayout.addView(tvTipBody)
                cardTip.addView(tipLayout)
                container.addView(cardTip)
            }
        } else {
            // General overview for meals without rich detail yet
            val cardGeneral = MaterialCardView(context).apply {
                radius = 16 * density
                setCardBackgroundColor(Color.WHITE)
                strokeColor = Color.parseColor("#E5E7EB")
                strokeWidth = (1 * density).toInt()
                elevation = 0f
                layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    bottomMargin = (16 * density).toInt()
                }
            }
            val genLayout = LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                setPadding((16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt())
            }
            val tvPendingNotice = TextView(context).apply {
                text = "💡 Hướng dẫn chi tiết đang được cập nhật"
                textSize = 12.5f
                setTypeface(null, Typeface.ITALIC)
                setTextColor(Color.parseColor("#6B7280"))
                setPadding(0, 0, 0, (8 * density).toInt())
            }
            val tvIngsTitle = TextView(context).apply {
                text = "THÀNH PHẦN NGUYÊN LIỆU"
                textSize = 14f
                setTypeface(null, Typeface.BOLD)
                setTextColor(Color.parseColor("#1B6B45"))
                setPadding(0, 0, 0, (6 * density).toInt())
            }
            val tvIngsBody = TextView(context).apply {
                text = meal.ingredients
                textSize = 14f
                setTextColor(Color.parseColor("#1F2937"))
            }
            genLayout.addView(tvPendingNotice)
            genLayout.addView(tvIngsTitle)
            genLayout.addView(tvIngsBody)
            cardGeneral.addView(genLayout)
            container.addView(cardGeneral)
        }

        // Bottom Action Bar
        val btnBar = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.END
            setPadding(0, (12 * density).toInt(), 0, 0)
        }

        val btnClose = MaterialButton(context).apply {
            text = "ĐÓNG"
            setTextColor(Color.parseColor("#6B7280"))
            setBackgroundColor(Color.TRANSPARENT)
            setOnClickListener { dialog.dismiss() }
        }

        val btnBookmark = MaterialButton(context).apply {
            text = if (meal.isBookmarked) "BỎ LƯU MÓN" else "LƯU MÓN ĂN"
            setBackgroundColor(Color.parseColor("#1B6B45"))
            cornerRadius = (20 * density).toInt()
            setOnClickListener {
                onBookmarkToggle?.invoke(meal)
                dialog.dismiss()
            }
        }

        btnBar.addView(btnClose)
        btnBar.addView(btnBookmark)
        container.addView(btnBar)

        scrollView.addView(container)
        dialog.setContentView(scrollView)
        dialog.show()
    }

    fun showWorkoutDetail(
        context: Context,
        workout: WorkoutEntity,
        onCompletedToggle: ((WorkoutEntity) -> Unit)? = null
    ) {
        val dialog = BottomSheetDialog(context)
        val density = context.resources.displayMetrics.density

        val scrollView = ScrollView(context).apply {
            isFillViewport = true
            setBackgroundColor(Color.parseColor("#F9FAFB"))
        }

        val container = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding((20 * density).toInt(), (20 * density).toInt(), (20 * density).toInt(), (24 * density).toInt())
        }

        // Title & Header info
        val tvTitle = TextView(context).apply {
            text = workout.name
            textSize = 22f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#111827"))
        }

        val equipStr = if (workout.hasEquipment) "Có dụng cụ" else "Không dụng cụ"
        val tvSubHeader = TextView(context).apply {
            text = "Cường độ: ${workout.intensity} · ${workout.durationMinutes} phút · ${workout.caloriesBurned} kcal tiêu hao · $equipStr"
            textSize = 13f
            setTextColor(Color.parseColor("#1B6B45"))
            setPadding(0, (4 * density).toInt(), 0, (12 * density).toInt())
        }

        val tvDesc = TextView(context).apply {
            text = workout.description
            textSize = 14f
            setTextColor(Color.parseColor("#4B5563"))
            setPadding(0, 0, 0, (16 * density).toInt())
        }

        container.addView(tvTitle)
        container.addView(tvSubHeader)
        container.addView(tvDesc)

        if (workout.hasDetail) {
            // Muscle Groups Chips
            try {
                if (!workout.muscleGroupsJson.isNullOrBlank()) {
                    val array = JSONArray(workout.muscleGroupsJson)
                    if (array.length() > 0) {
                        val tvMuscleLabel = TextView(context).apply {
                            text = "NHÓM CƠ TÁC ĐỘNG CHÍNH"
                            textSize = 13f
                            setTypeface(null, Typeface.BOLD)
                            setTextColor(Color.parseColor("#1B6B45"))
                            setPadding(0, 0, 0, (6 * density).toInt())
                        }
                        container.addView(tvMuscleLabel)

                        val chipGroup = ChipGroup(context).apply {
                            setPadding(0, 0, 0, (16 * density).toInt())
                        }
                        for (i in 0 until array.length()) {
                            val chip = Chip(context).apply {
                                text = array.getString(i)
                                chipBackgroundColor = ColorStateList.valueOf(Color.parseColor("#E3F1E8"))
                                setTextColor(Color.parseColor("#1B6B45"))
                                chipStrokeWidth = 0f
                                isClickable = false
                            }
                            chipGroup.addView(chip)
                        }
                        container.addView(chipGroup)
                    }
                }
            } catch (e: Exception) {
                // Ignore
            }

            // 1. WARMUP
            val warmupList = SimpleSectionItem.parseListJson(workout.warmupJson)
            if (warmupList.isNotEmpty()) {
                val cardWarmup = MaterialCardView(context).apply {
                    radius = 16 * density
                    setCardBackgroundColor(Color.WHITE)
                    strokeColor = Color.parseColor("#E5E7EB")
                    strokeWidth = (1 * density).toInt()
                    elevation = 0f
                    layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                        bottomMargin = (16 * density).toInt()
                    }
                }
                val warmupLayout = LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding((16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt())
                }
                val tvWarmupHeader = TextView(context).apply {
                    text = "1. KHỞI ĐỘNG (WARM-UP)"
                    textSize = 14f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.parseColor("#1B6B45"))
                    setPadding(0, 0, 0, (8 * density).toInt())
                }
                warmupLayout.addView(tvWarmupHeader)

                warmupList.forEach { item ->
                    val tvItem = TextView(context).apply {
                        text = "• ${item.title} (${item.durationMinutes} phút): ${item.description}"
                        textSize = 13.5f
                        setTextColor(Color.parseColor("#374151"))
                        setPadding(0, (2 * density).toInt(), 0, (4 * density).toInt())
                    }
                    warmupLayout.addView(tvItem)
                }
                cardWarmup.addView(warmupLayout)
                container.addView(cardWarmup)
            }

            // 2. MAIN EXERCISES
            val exercisesList = ExerciseDetailItem.parseListJson(workout.structuredExercisesJson)
            if (exercisesList.isNotEmpty()) {
                val cardExercises = MaterialCardView(context).apply {
                    radius = 16 * density
                    setCardBackgroundColor(Color.WHITE)
                    strokeColor = Color.parseColor("#E5E7EB")
                    strokeWidth = (1 * density).toInt()
                    elevation = 0f
                    layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                        bottomMargin = (16 * density).toInt()
                    }
                }
                val exLayout = LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding((16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt())
                }
                val tvExHeader = TextView(context).apply {
                    text = "2. BÀI TẬP CHÍNH (MAIN EXERCISES)"
                    textSize = 14f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.parseColor("#1B6B45"))
                    setPadding(0, 0, 0, (10 * density).toInt())
                }
                exLayout.addView(tvExHeader)

                exercisesList.forEach { ex ->
                    val tvExName = TextView(context).apply {
                        text = "• ${ex.name}"
                        textSize = 15f
                        setTypeface(null, Typeface.BOLD)
                        setTextColor(Color.parseColor("#111827"))
                        setPadding(0, (4 * density).toInt(), 0, (2 * density).toInt())
                    }
                    exLayout.addView(tvExName)

                    val infoStr = StringBuilder()
                    if (ex.sets != null) infoStr.append("Số hiệp: ${ex.sets} hiệp · ")
                    if (!ex.reps.isNullOrBlank()) infoStr.append("Nhịp: ${ex.reps} · ")
                    infoStr.append("Nghỉ: ${ex.restSeconds}s · ~${ex.caloriesEstimate} kcal")

                    val tvExSub = TextView(context).apply {
                        text = infoStr.toString()
                        textSize = 12.5f
                        setTypeface(null, Typeface.BOLD)
                        setTextColor(Color.parseColor("#1B6B45"))
                        setPadding(0, 0, 0, (6 * density).toInt())
                    }
                    exLayout.addView(tvExSub)

                    if (ex.startingPosition.isNotBlank()) {
                        val tvPos = TextView(context).apply {
                            text = "Tư thế bắt đầu: ${ex.startingPosition}"
                            textSize = 13f
                            setTextColor(Color.parseColor("#4B5563"))
                            setPadding(0, 0, 0, (4 * density).toInt())
                        }
                        exLayout.addView(tvPos)
                    }

                    if (ex.movementSteps.isNotBlank()) {
                        val tvSteps = TextView(context).apply {
                            text = "Các bước thực hiện:\n${ex.movementSteps}"
                            textSize = 13f
                            setTextColor(Color.parseColor("#374151"))
                            setPadding(0, 0, 0, (4 * density).toInt())
                        }
                        exLayout.addView(tvSteps)
                    }

                    if (ex.breathing.isNotBlank()) {
                        val tvBreath = TextView(context).apply {
                            text = "Nhịp thở: ${ex.breathing}"
                            textSize = 13f
                            setTextColor(Color.parseColor("#4B5563"))
                            setPadding(0, 0, 0, (4 * density).toInt())
                        }
                        exLayout.addView(tvBreath)
                    }

                    if (ex.commonMistakes.isNotBlank()) {
                        val tvMistake = TextView(context).apply {
                            text = "⚠️ Lỗi thường gặp: ${ex.commonMistakes}"
                            textSize = 12.5f
                            setTextColor(Color.parseColor("#DC2626"))
                            setPadding(0, 0, 0, (4 * density).toInt())
                        }
                        exLayout.addView(tvMistake)
                    }

                    if (ex.modifications.isNotBlank()) {
                        val tvMod = TextView(context).apply {
                            text = "🔄 Biến thể: ${ex.modifications}"
                            textSize = 12.5f
                            setTextColor(Color.parseColor("#2563EB"))
                            setPadding(0, 0, 0, (8 * density).toInt())
                        }
                        exLayout.addView(tvMod)
                    }
                }
                cardExercises.addView(exLayout)
                container.addView(cardExercises)
            }

            // 3. COOLDOWN
            val cooldownList = SimpleSectionItem.parseListJson(workout.cooldownJson)
            if (cooldownList.isNotEmpty()) {
                val cardCooldown = MaterialCardView(context).apply {
                    radius = 16 * density
                    setCardBackgroundColor(Color.WHITE)
                    strokeColor = Color.parseColor("#E5E7EB")
                    strokeWidth = (1 * density).toInt()
                    elevation = 0f
                    layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                        bottomMargin = (16 * density).toInt()
                    }
                }
                val cooldownLayout = LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding((16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt())
                }
                val tvCoolHeader = TextView(context).apply {
                    text = "3. THẢ LỎNG (COOL-DOWN)"
                    textSize = 14f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.parseColor("#1B6B45"))
                    setPadding(0, 0, 0, (8 * density).toInt())
                }
                cooldownLayout.addView(tvCoolHeader)

                cooldownList.forEach { item ->
                    val tvItem = TextView(context).apply {
                        text = "• ${item.title} (${item.durationMinutes} phút): ${item.description}"
                        textSize = 13.5f
                        setTextColor(Color.parseColor("#374151"))
                        setPadding(0, (2 * density).toInt(), 0, (4 * density).toInt())
                    }
                    cooldownLayout.addView(tvItem)
                }
                cardCooldown.addView(cooldownLayout)
                container.addView(cardCooldown)
            }

            // Safety Notes
            if (!workout.safetyNotes.isNullOrBlank()) {
                val cardSafety = MaterialCardView(context).apply {
                    radius = 12 * density
                    setCardBackgroundColor(Color.parseColor("#FEE2E2"))
                    strokeWidth = 0
                    elevation = 0f
                    layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                        bottomMargin = (16 * density).toInt()
                    }
                }
                val safeLayout = LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding((14 * density).toInt(), (12 * density).toInt(), (14 * density).toInt(), (12 * density).toInt())
                }
                val tvSafeTitle = TextView(context).apply {
                    text = "🚨 LƯU Ý AN TOÀN"
                    textSize = 13f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.parseColor("#991B1B"))
                }
                val tvSafeBody = TextView(context).apply {
                    text = workout.safetyNotes
                    textSize = 13f
                    setTextColor(Color.parseColor("#7F1D1D"))
                    setPadding(0, (4 * density).toInt(), 0, 0)
                }
                safeLayout.addView(tvSafeTitle)
                safeLayout.addView(tvSafeBody)
                cardSafety.addView(safeLayout)
                container.addView(cardSafety)
            }
        } else {
            // General overview for workouts without rich detail yet
            val cardGeneral = MaterialCardView(context).apply {
                radius = 16 * density
                setCardBackgroundColor(Color.WHITE)
                strokeColor = Color.parseColor("#E5E7EB")
                strokeWidth = (1 * density).toInt()
                elevation = 0f
                layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    bottomMargin = (16 * density).toInt()
                }
            }
            val genLayout = LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                setPadding((16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt(), (16 * density).toInt())
            }
            val tvPendingNotice = TextView(context).apply {
                text = "💡 Hướng dẫn chi tiết đang được cập nhật"
                textSize = 12.5f
                setTypeface(null, Typeface.ITALIC)
                setTextColor(Color.parseColor("#6B7280"))
                setPadding(0, 0, 0, (8 * density).toInt())
            }
            val tvStepsTitle = TextView(context).apply {
                text = "HƯỚNG DẪN THỰC HIỆN BÀI TẬP"
                textSize = 14f
                setTypeface(null, Typeface.BOLD)
                setTextColor(Color.parseColor("#1B6B45"))
                setPadding(0, 0, 0, (6 * density).toInt())
            }
            val tvStepsBody = TextView(context).apply {
                text = workout.steps
                textSize = 14f
                setTextColor(Color.parseColor("#1F2937"))
            }
            genLayout.addView(tvPendingNotice)
            genLayout.addView(tvStepsTitle)
            genLayout.addView(tvStepsBody)
            cardGeneral.addView(genLayout)
            container.addView(cardGeneral)
        }

        // Bottom Action Bar
        val btnBar = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.END
            setPadding(0, (12 * density).toInt(), 0, 0)
        }

        val btnClose = MaterialButton(context).apply {
            text = "ĐÓNG"
            setTextColor(Color.parseColor("#6B7280"))
            setBackgroundColor(Color.TRANSPARENT)
            setOnClickListener { dialog.dismiss() }
        }

        val btnComplete = MaterialButton(context).apply {
            text = if (workout.isCompleted) "BỎ HOÀN THÀNH" else "ĐÁNH DẤU HOÀN THÀNH"
            setBackgroundColor(Color.parseColor("#1B6B45"))
            cornerRadius = (20 * density).toInt()
            setOnClickListener {
                onCompletedToggle?.invoke(workout)
                dialog.dismiss()
            }
        }

        btnBar.addView(btnClose)
        btnBar.addView(btnComplete)
        container.addView(btnBar)

        scrollView.addView(container)
        dialog.setContentView(scrollView)
        dialog.show()
    }
}
