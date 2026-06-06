package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.alpha
import com.example.ui.components.GlassCard
import com.example.ui.viewmodel.StudyViewModel

@Composable
fun AchievementsScreen(viewModel: StudyViewModel) {
    val unlockedSet by viewModel.unlockedSubjects.collectAsState()
    val rightAnswers by viewModel.correctAnswersCount.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Achievements header title
        item {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text(
                    text = "ACADEMIC MILESTONES",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 4.sp,
                    fontFamily = FontFamily.SansSerif
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Track your scientific study metrics",
                    color = Color.White.copy(alpha = 0.5f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.sp
                )
            }
        }

        // Streak status indicator box
        item {
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                frostedOpacity = 0.15f
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(Color(0xFFFF8B00).copy(alpha = 0.12f), CircleShape)
                            .border(1.dp, Color(0xFFFF8B00), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🔥", fontSize = 28.sp)
                    }

                    Spacer(modifier = Modifier.width(20.dp))

                    Column {
                        Text(
                            text = "3-DAY STUDY STREAK",
                            color = Color(0xFFFF8B00),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "Keep completing quizzes each day to secure the chain!",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // Metrics grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Left metrics: Quizzes completed
                GlassCard(
                    modifier = Modifier.weight(1f),
                    frostedOpacity = 0.08f
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)
                    ) {
                        Text(
                            text = "QUIZ SCORE",
                            color = Color.White.copy(alpha = 0.45f),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$rightAnswers",
                            color = Color(0xFF00FF87),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Points credited",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 11.sp
                        )
                    }
                }

                // Right metrics: Study time stats
                GlassCard(
                    modifier = Modifier.weight(1f),
                    frostedOpacity = 0.08f
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)
                    ) {
                        Text(
                            text = "STUDY TIME",
                            color = Color.White.copy(alpha = 0.45f),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "4.5 hrs",
                            color = Color(0xFF00F0FF),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Active revision",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = "EARNED SCIENTIFIC BADGES",
                color = Color.White.copy(alpha = 0.6f),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Render dynamic Earned badges based on subject unlocking state!
        item {
            val hasMath = unlockedSet.contains("math")
            val hasPhysics = unlockedSet.contains("physics")
            val hasChemistry = unlockedSet.contains("chemistry")
            val hasBiology = unlockedSet.contains("biology")

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                BadgeCard(
                    badgeIcon = "📐",
                    badgeName = "Calculus Wizard",
                    badgeDesc = "Awarded for exploring Higher Mathematics advanced vectors and limits.",
                    isActive = hasMath,
                    activeColor = Color(0xFF00F0FF)
                )

                BadgeCard(
                    badgeIcon = "🌀",
                    badgeName = "Quantum Pioneer",
                    badgeDesc = "Awarded for unlocking Physics Wave Optics and AC Resonant Impedance.",
                    isActive = hasPhysics,
                    activeColor = Color(0xFFC121FF)
                )

                BadgeCard(
                    badgeIcon = "🧪",
                    badgeName = "Synthesis Chemist",
                    badgeDesc = "Awarded for analyzing organic reactants and Chemical Kinetics.",
                    isActive = hasChemistry,
                    activeColor = Color(0xFFFF0D87)
                )

                BadgeCard(
                    badgeIcon = "🧬",
                    badgeName = "Genomics Designer",
                    badgeDesc = "Awarded for studying recombinant DNA splices and PCR markers.",
                    isActive = hasBiology,
                    activeColor = Color(0xFF4EEF21)
                )
            }
        }
    }
}

@Composable
fun BadgeCard(
    badgeIcon: String,
    badgeName: String,
    badgeDesc: String,
    isActive: Boolean,
    activeColor: Color
) {
    val opacityValue = if (isActive) 0.15f else 0.04f
    val strokeColor = if (isActive) activeColor else Color.White.copy(alpha = 0.05f)
    val nameColor = if (isActive) Color.White else Color.White.copy(alpha = 0.35f)
    val descColor = if (isActive) Color.White.copy(alpha = 0.6f) else Color.White.copy(alpha = 0.25f)

    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        frostedOpacity = opacityValue
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.White.copy(alpha = if (isActive) 0.05f else 0.01f), circleShapeForBadge(isActive))
                    .border(1.dp, strokeColor, circleShapeForBadge(isActive)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = badgeIcon,
                    fontSize = 22.sp,
                    modifier = Modifier.alpha(if (isActive) 1f else 0.25f)
                )
            }

            Spacer(modifier = Modifier.width(18.dp))

            Column {
                Text(
                    text = badgeName,
                    color = nameColor,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = badgeDesc,
                    color = descColor,
                    fontSize = 11.sp,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

private fun circleShapeForBadge(isActive: Boolean) = if (isActive) CircleShape else RoundedCornerShape(12.dp)
