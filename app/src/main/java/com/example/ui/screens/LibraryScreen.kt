package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.GlassCard
import com.example.ui.components.appleSpringClick
import com.example.ui.models.Subject
import com.example.ui.viewmodel.StudyViewModel

@Composable
fun LibraryScreen(
    viewModel: StudyViewModel,
    onSubjectClick: (Subject) -> Unit
) {
    val unlockedSet by viewModel.unlockedSubjects.collectAsState()
    val allSubjects = viewModel.subjects
    val unlockedList = allSubjects.filter { unlockedSet.contains(it.id) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Library headers
        item {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text(
                    text = "MY STUDY VAULT",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 4.sp,
                    fontFamily = FontFamily.SansSerif
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Unlocked High-Yield Curriculum Modules",
                    color = Color.White.copy(alpha = 0.5f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.sp
                )
            }
        }

        if (unlockedList.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 64.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No folders unlocked yet. Go to Dashboard and unlock with Ad!",
                        color = Color.White.copy(alpha = 0.4f),
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            items(unlockedList) { subject ->
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .appleSpringClick {
                            viewModel.selectSubject(subject)
                            onSubjectClick(subject)
                        },
                    frostedOpacity = 0.12f
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Digital atomic model icons
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(
                                    brush = Brush.radialGradient(
                                        colors = listOf(
                                            subject.accentColor.copy(alpha = 0.2f),
                                            subject.accentColor.copy(alpha = 0.01f)
                                        )
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .border(
                                    1.dp,
                                    subject.accentColor.copy(alpha = 0.3f),
                                    RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            RenderSubjectCustomIcon(
                                type = subject.iconRes,
                                accentColor = subject.accentColor,
                                isUnlocked = true
                            )
                        }

                        Spacer(modifier = Modifier.width(18.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = subject.title,
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "All ${subject.totalChapters} chapters are fully ready for review.",
                                color = Color.White.copy(alpha = 0.5f),
                                fontSize = 11.sp
                            )
                        }

                        // Right pointing dynamic visual arrow symbol
                        Canvas(modifier = Modifier.size(12.dp)) {
                            val p = size.width
                            drawLine(
                                color = subject.accentColor,
                                start = Offset(p * 0.2f, p * 0.2f),
                                end = Offset(p * 0.8f, p * 0.5f),
                                strokeWidth = 5f
                            )
                            drawLine(
                                color = subject.accentColor,
                                start = Offset(p * 0.8f, p * 0.5f),
                                end = Offset(p * 0.2f, p * 0.8f),
                                strokeWidth = 5f
                            )
                        }
                    }
                }
            }
        }
    }
}
