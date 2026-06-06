package com.example.ui.screens

import android.view.HapticFeedbackConstants
import androidx.compose.animation.*
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.GlassCard
import com.example.ui.components.appleSpringClick
import com.example.ui.models.Chapter
import com.example.ui.models.Subject
import com.example.ui.viewmodel.StudyViewModel

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun SubjectDetailScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit
) {
    val subject by viewModel.selectedSubject.collectAsState()
    val activeChapter by viewModel.selectedChapter.collectAsState()
    val view = LocalView.current

    if (subject == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No subject selected", color = Color.White)
        }
        return
    }

    val activeSub = subject!!

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Elegant Back Header Navigation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                        onBack()
                    },
                    modifier = Modifier
                        .size(44.dp)
                        .background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = activeSub.title.uppercase(),
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.5.sp
                    )
                    Text(
                        text = "Interactive Lesson Modules",
                        color = Color.White.copy(alpha = 0.45f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 120.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Interactive Chapter Selector list
                items(activeSub.chapters) { idxChapter ->
                    val isChapterSelected = activeChapter?.id == idxChapter.id
                    val borderHighlightColor = if (isChapterSelected) activeSub.accentColor else Color.White.copy(alpha = 0.12f)

                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .appleSpringClick {
                                viewModel.selectChapter(idxChapter)
                            },
                        borderWidth = if (isChapterSelected) 1.5.dp else 1.dp,
                        frostedOpacity = if (isChapterSelected) 0.18f else 0.08f
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = idxChapter.title,
                                    color = if (isChapterSelected) activeSub.accentColor else Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = idxChapter.duration,
                                        color = Color.White.copy(alpha = 0.5f),
                                        fontSize = 11.sp
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = idxChapter.rating,
                                        color = Color(0xFFFFF685),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            // Glowing Selection indicator
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .border(1.5.dp, borderHighlightColor, RoundedCornerShape(6.dp))
                                    .background(
                                        if (isChapterSelected) activeSub.accentColor.copy(alpha = 0.25f) else Color.Transparent,
                                        RoundedCornerShape(6.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isChapterSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Selected",
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Render dynamic detailed content for single highlighted chapter
                item {
                    AnimatedContent(
                        targetState = activeChapter,
                        transitionSpec = {
                            fadeIn(animationSpec = spring(stiffness = Spring.StiffnessLow)) with
                                    fadeOut(animationSpec = spring(stiffness = Spring.StiffnessLow))
                        },
                        label = "chapterContent"
                    ) { chapter ->
                        if (chapter == null) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 40.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .background(Color.White.copy(alpha = 0.02f), RoundedCornerShape(16.dp))
                                        .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "⚡",
                                        fontSize = 24.sp,
                                        color = activeSub.accentColor.copy(alpha = 0.8f)
                                    )
                                }
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "Select a module chapter core above to begin premium studies.",
                                    color = Color.White.copy(alpha = 0.45f),
                                    fontSize = 13.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                        } else {
                            RenderChapterStudyContent(
                                chapter = chapter,
                                accentColor = activeSub.accentColor,
                                onQuizCorrect = {
                                    viewModel.incrementScore()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Renders high-end studying tools: High-Yield Summary block, Cheat Formula Sheet cards,
 * and an interactive Self-Evaluation Micro-Quiz.
 */
@Composable
fun RenderChapterStudyContent(
    chapter: Chapter,
    accentColor: Color,
    onQuizCorrect: () -> Unit
) {
    val haptic = LocalView.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // SUMMARY PANEL
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            frostedOpacity = 0.12f
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "HIGH-YIELD SUMMARY",
                        color = accentColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.5.sp
                    )
                    IconButton(
                        onClick = {},
                        modifier = Modifier.size(24.dp)
                    ) {
                        Text(
                            text = "💡",
                            fontSize = 12.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = chapter.summary,
                    color = Color.White.copy(alpha = 0.82f),
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    textAlign = TextAlign.Justify
                )
            }
        }

        // FORMULA CHEAT SHEET CARD
        if (chapter.formulas.isNotEmpty()) {
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                frostedOpacity = 0.08f
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp)
                ) {
                    Text(
                        text = "FORMULA LATEX CHEAT SHEET",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    chapter.formulas.forEach { formula ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color.Black.copy(alpha = 0.25f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                        ) {
                            Text(
                                text = formula,
                                color = Color(0xFF00FFC2), // glowing formula green-teal color
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Monospace,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }
        }

        // MICRO QUIZ FRAME
        if (chapter.quizes.isNotEmpty()) {
            Text(
                text = "SELF EVALUATION",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp,
                modifier = Modifier.padding(top = 8.dp)
            )

            chapter.quizes.forEachIndexed { qIdx, quiz ->
                var selectedAnswerIndex by remember(chapter.id) { mutableStateOf<Int?>(null) }
                val isAnswerCorrect = selectedAnswerIndex == quiz.correctAnswerIndex

                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    frostedOpacity = 0.1f
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp)
                    ) {
                        Text(
                            text = "QUESTION ${qIdx + 1}",
                            color = accentColor,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = quiz.question,
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        quiz.options.forEachIndexed { optIdx, option ->
                            val isThisSelected = selectedAnswerIndex == optIdx
                            val optionBaseColor = when {
                                isThisSelected && isAnswerCorrect -> Color(0xFF00FF87).copy(alpha = 0.2f) // Glowing Success
                                isThisSelected && !isAnswerCorrect -> Color(0xFFFF3054).copy(alpha = 0.2f) // Glowing Failure
                                else -> Color.White.copy(alpha = 0.03f)
                            }

                            val optionStrokeColor = when {
                                isThisSelected && isAnswerCorrect -> Color(0xFF00FF87)
                                isThisSelected && !isAnswerCorrect -> Color(0xFFFF3054)
                                else -> Color.White.copy(alpha = 0.1f)
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 5.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(optionBaseColor)
                                    .border(1.dp, optionStrokeColor, RoundedCornerShape(12.dp))
                                    .clickable {
                                        if (selectedAnswerIndex == null) {
                                            selectedAnswerIndex = optIdx
                                            if (optIdx == quiz.correctAnswerIndex) {
                                                haptic.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
                                                onQuizCorrect()
                                            } else {
                                                haptic.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                                            }
                                        }
                                    }
                                    .padding(horizontal = 16.dp, vertical = 12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = option,
                                        color = Color.White.copy(alpha = if (isThisSelected) 1f else 0.85f),
                                        fontSize = 13.sp,
                                        fontWeight = if (isThisSelected) FontWeight.Bold else FontWeight.Normal
                                    )

                                    if (isThisSelected) {
                                        Icon(
                                            imageVector = if (isAnswerCorrect) Icons.Default.Check else Icons.Default.Close,
                                            contentDescription = if (isAnswerCorrect) "Correct" else "Wrong",
                                            tint = if (isAnswerCorrect) Color(0xFF00FF87) else Color(0xFFFF3054),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Success motivational glass banner
                        AnimatedVisibility(
                            visible = selectedAnswerIndex != null,
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Column(modifier = Modifier.padding(top = 14.dp)) {
                                val textFeedback = if (isAnswerCorrect) {
                                    "✨ Correct Answer! High-Yield points credited to credentials."
                                } else {
                                    "📚 Incorrect. Review the Summary formulas sheet above."
                                }
                                val textFeedbackColor = if (isAnswerCorrect) Color(0xFF00FF87) else Color(0xFFFF3054)

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(textFeedbackColor.copy(alpha = 0.08f), RoundedCornerShape(8.dp))
                                        .border(1.dp, textFeedbackColor.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                        .padding(12.dp)
                                ) {
                                    Text(
                                        text = textFeedback,
                                        color = textFeedbackColor,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
