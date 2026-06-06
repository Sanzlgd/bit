package com.example.ui.models

import androidx.compose.ui.graphics.Color

data class Chapter(
    val id: String,
    val title: String,
    val duration: String,
    val rating: String,
    val highlight: String,
    val summary: String,
    val formulas: List<String>,
    val quizes: List<QuizQuestion>
)

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

data class Subject(
    val id: String,
    val title: String,
    val description: String,
    val iconRes: String, // String identifier to choose graphics dynamically
    val accentColor: Color,
    val totalChapters: Int,
    val isInitiallyLocked: Boolean,
    val chapters: List<Chapter>
)
