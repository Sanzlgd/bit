package com.example.ui.screens

import android.view.HapticFeedbackConstants
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.components.GlassCard
import com.example.ui.components.appleSpringClick
import com.example.ui.components.shimmerMetallicSheen
import com.example.ui.models.Subject
import com.example.ui.viewmodel.StudyViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

// High-fidelity Particle Model for Magical Particle Explosions
data class SparkleParticle(
    val x: Float,
    val y: Float,
    val vx: Float,
    val vy: Float,
    val color: Color,
    val size: Float,
    val alpha: Float,
    val rotation: Float,
    val rotationSpeed: Float,
    val maxAge: Int,
    val age: Int = 0
)

@Composable
fun DashboardScreen(
    viewModel: StudyViewModel,
    onSubjectClick: (Subject) -> Unit
) {
    val unlockedSet by viewModel.unlockedSubjects.collectAsState()
    val adSubjectState by viewModel.currentAdSubject.collectAsState()
    val scope = rememberCoroutineScope()
    val view = LocalView.current

    // Local Particle Explosion coordinates
    var particleExplosionCenter by remember { mutableStateOf<Offset?>(null) }
    var fireworksList by remember { mutableStateOf<List<SparkleParticle>>(emptyList()) }

    // Floating dialog for confirming "Unlock Chapter"
    var showUnlockDialogFor by remember { mutableStateOf<Subject?>(null) }

    // Simulated Ad countdown values
    var isSimulatingAdVideo by remember { mutableStateOf(false) }
    var adCountdownSecs by remember { mutableStateOf(3) }
    var targetSubjectForAdUnlock by remember { mutableStateOf<Subject?>(null) }

    // Trigger local particle tick updates
    LaunchedEffect(fireworksList) {
        if (fireworksList.isNotEmpty()) {
            delay(16) // ~60 FPS update tick loop
            fireworksList = fireworksList.mapNotNull { p ->
                if (p.age >= p.maxAge || p.alpha <= 0.05f) {
                    null
                } else {
                    p.copy(
                        x = p.x + p.vx,
                        y = p.y + p.vy,
                        vy = p.vy + 0.15f, // Realistic gravity physics pull down
                        vx = p.vx * 0.95f, // Realistic velocity damping
                        alpha = (p.alpha * 0.94f).coerceIn(0f, 1f),
                        rotation = p.rotation + p.rotationSpeed,
                        age = p.age + 1
                    )
                }
            }
        }
    }

    // Secondary function to shoot sparkles when ad completes
    fun launchParticleBlast(x: Float, y: Float, baseColor: Color) {
        val count = 45
        val pList = ArrayList<SparkleParticle>()
        val rnd = Random(System.currentTimeMillis())
        for (i in 0 until count) {
            val angle = rnd.nextDouble() * 2 * Math.PI
            val speed = 4f + rnd.nextFloat() * 12f
            val px = x + (rnd.nextFloat() - 0.5f) * 60f
            val py = y + (rnd.nextFloat() - 0.5f) * 60f
            val pColor = when (rnd.nextInt(4)) {
                0 -> baseColor
                1 -> Color(0xFFFFF768) // Magical golden highlight sparkle
                2 -> Color(0xFF00F0FF) // Cyber neon teal/blue
                else -> Color.White
            }
            pList.add(
                SparkleParticle(
                    x = px,
                    y = py,
                    vx = (speed * cos(angle)).toFloat(),
                    vy = (speed * sin(angle)).toFloat() - 4f, // upward physics bias
                    color = pColor,
                    size = 6f + rnd.nextFloat() * 12f,
                    alpha = 1.0f,
                    rotation = rnd.nextFloat() * 360f,
                    rotationSpeed = -8f + rnd.nextFloat() * 16f,
                    maxAge = 40 + rnd.nextInt(25)
                )
            )
        }
        fireworksList = pList
        view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Futuristic Header Section
            item {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    Text(
                        text = "AURA STUDY",
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 4.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "12th Grade Advanced Curriculum · Science Track",
                        color = Color.White.copy(alpha = 0.5f),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 1.sp
                    )
                }
            }

            // High-End Frosted Glass Academic Banner
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    frostedOpacity = 0.12f
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "E-LEARNING SYSTEM",
                                color = Color(0xFF00F0FF),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Learn from high-yield visual modules with micro-quizzes.",
                                color = Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Completed Syllabus: ${unlockedSet.size}/4 Unlocked",
                                color = Color.White.copy(alpha = 0.6f),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Normal
                            )
                        }
                        // Circular glowing progress asset
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(Color.White.copy(alpha = 0.03f), CircleShape)
                                .border(2.dp, Color.White.copy(alpha = 0.08f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                drawArc(
                                    brush = Brush.linearGradient(
                                        colors = listOf(Color(0xFF00F0FF), Color(0xFF8F00FF))
                                    ),
                                    startAngle = -90f,
                                    sweepAngle = (unlockedSet.size.toFloat() / 4f) * 360f,
                                    useCenter = false,
                                    style = Stroke(width = 6f)
                                )
                            }
                            Text(
                                text = "${((unlockedSet.size.toFloat() / 4f) * 100f).toInt()}%",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "SUBJECT FOLDERS",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // Subject Folders Cards
            items(viewModel.subjects) { subject ->
                val isUnlocked = unlockedSet.contains(subject.id)

                // Spring scale interactions on subject cards
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .appleSpringClick {
                            if (isUnlocked) {
                                viewModel.selectSubject(subject)
                                onSubjectClick(subject)
                            } else {
                                showUnlockDialogFor = subject
                            }
                        },
                    frostedOpacity = 0.08f
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 18.dp, horizontal = 22.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Digital geometric science icons drawn custom
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(
                                    brush = Brush.radialGradient(
                                        colors = listOf(
                                            subject.accentColor.copy(alpha = 0.25f),
                                            subject.accentColor.copy(alpha = 0.02f)
                                        )
                                    ),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .border(
                                    width = 1.dp,
                                    color = subject.accentColor.copy(alpha = 0.4f),
                                    shape = RoundedCornerShape(16.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            RenderSubjectCustomIcon(
                                type = subject.iconRes,
                                accentColor = subject.accentColor,
                                isUnlocked = isUnlocked
                            )
                        }

                        Spacer(modifier = Modifier.width(20.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = subject.title,
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = subject.description,
                                color = Color.White.copy(alpha = 0.55f),
                                fontSize = 12.sp,
                                lineHeight = 16.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .background(
                                            color = subject.accentColor.copy(alpha = 0.15f),
                                            shape = RoundedCornerShape(6.dp)
                                        )
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "${subject.totalChapters} MODULES",
                                        color = subject.accentColor,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 0.5.sp
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isUnlocked) "● ACCESS GRANTED" else "○ LOCKED",
                                    color = if (isUnlocked) Color(0xFF00FF87) else Color.White.copy(alpha = 0.35f),
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp
                                )
                            }
                        }

                        // Right-hand transition arrow or secure padlock icon
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(alpha = 0.03f), CircleShape)
                                .border(1.dp, Color.White.copy(alpha = 0.08f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isUnlocked) {
                                // Right-pointing arrow drawn programmatically
                                Canvas(modifier = Modifier.size(12.dp)) {
                                    val p = size.width
                                    drawLine(
                                        color = Color.White.copy(alpha = 0.7f),
                                        start = Offset(p * 0.2f, p * 0.2f),
                                        end = Offset(p * 0.8f, p * 0.5f),
                                        strokeWidth = 4f
                                    )
                                    drawLine(
                                        color = Color.White.copy(alpha = 0.7f),
                                        start = Offset(p * 0.8f, p * 0.5f),
                                        end = Offset(p * 0.2f, p * 0.8f),
                                        strokeWidth = 4f
                                    )
                                }
                            } else {
                                // Locked icon drawn programmatically
                                Canvas(modifier = Modifier.size(16.dp)) {
                                    val w = size.width
                                    val h = size.height
                                    // Lock body
                                    drawRoundRect(
                                        color = Color.White.copy(alpha = 0.4f),
                                        topLeft = Offset(w * 0.2f, h * 0.45f),
                                        size = androidx.compose.ui.geometry.Size(w * 0.6f, h * 0.45f),
                                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f)
                                    )
                                    // Lock shackle
                                    drawArc(
                                        color = Color.White.copy(alpha = 0.4f),
                                        startAngle = 180f,
                                        sweepAngle = 180f,
                                        useCenter = false,
                                        topLeft = Offset(w * 0.32f, h * 0.20f),
                                        size = androidx.compose.ui.geometry.Size(w * 0.36f, h * 0.5f),
                                        style = Stroke(width = 3.5f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- Simulated Particle Overlay Canvas covering items ---
        if (fireworksList.isNotEmpty()) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                fireworksList.forEach { p ->
                    translate(p.x, p.y) {
                        rotate(p.rotation) {
                            // Draw sparkling cross stars
                            val sizeHalf = p.size / 2f
                            // Glowing point
                            drawCircle(
                                color = p.color.copy(alpha = p.alpha * 0.4f),
                                radius = p.size * 1.5f,
                                center = Offset.Zero
                            )
                            // Solid core
                            drawCircle(
                                color = Color.White.copy(alpha = p.alpha),
                                radius = p.size * 0.4f,
                                center = Offset.Zero
                            )
                            // Elegant cross wings
                            drawLine(
                                color = p.color.copy(alpha = p.alpha),
                                start = Offset(-sizeHalf, 0f),
                                end = Offset(sizeHalf, 0f),
                                strokeWidth = p.size * 0.2f
                            )
                            drawLine(
                                color = p.color.copy(alpha = p.alpha),
                                start = Offset(0f, -sizeHalf),
                                end = Offset(0f, sizeHalf),
                                strokeWidth = p.size * 0.2f
                            )
                        }
                    }
                }
            }
        }

        // --- Holographic Apple-style Dialog: Unlock Folder with Ad ---
        showUnlockDialogFor?.let { subject ->
            Dialog(
                onDismissRequest = { showUnlockDialogFor = null },
                properties = DialogProperties(usePlatformDefaultWidth = false)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.5f))
                        .clickable { showUnlockDialogFor = null },
                    contentAlignment = Alignment.Center
                ) {
                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth(0.88f)
                            .clickable(enabled = false) {}, // Intercept clicks
                        frostedOpacity = 0.15f
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "UNLOCK ACCESS",
                                color = Color.White.copy(alpha = 0.6f),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = subject.title,
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = "To unlock full study chapters, high-yield summaries, formulas, and self-evaluation tests, watch a quick 3-second sponsor ad.",
                                color = Color.White.copy(alpha = 0.7f),
                                fontSize = 13.sp,
                                lineHeight = 18.sp,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(28.dp))

                            // Ad Launch Button with Shining Metallic Sheen
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .clip(RoundedCornerShape(27.dp))
                                    .background(
                                        brush = Brush.horizontalGradient(
                                            colors = listOf(
                                                subject.accentColor,
                                                Color(0xFF8F00FF)
                                            )
                                        )
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = Color.White.copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(27.dp)
                                    )
                                    .shimmerMetallicSheen() // Sweep metallic sheen across button as requested
                                    .clickable {
                                        targetSubjectForAdUnlock = subject
                                        showUnlockDialogFor = null
                                        // Initiate Simulated high definition overlay
                                        isSimulatingAdVideo = true
                                        adCountdownSecs = 3
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Unlock with Ad",
                                    color = Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "Never pay · Secure & Free",
                                color = Color.White.copy(alpha = 0.4f),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }

        // --- FULL SCREEN AD SIMULATOR OVERLAY ---
        if (isSimulatingAdVideo && targetSubjectForAdUnlock != null) {
            val adSub = targetSubjectForAdUnlock!!

            // Run seconds ticker
            LaunchedEffect(Unit) {
                while (adCountdownSecs > 0) {
                    delay(1000)
                    adCountdownSecs -= 1
                }
                // Ad Finished! Morph lock, play explosions, and unlock
                isSimulatingAdVideo = false
                viewModel.unlockSubject(adSub.id)

                // Launch particle explosion in the center of the viewport
                particleExplosionCenter = Offset(500f, 900f)
                launchParticleBlast(500f, 900f, adSub.accentColor)

                targetSubjectForAdUnlock = null
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF060911)) // Immersive pitch black digital theater
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Futuristic rotating technology core
                    val infiniteRotRef = rememberInfiniteTransition(label = "adRot")
                    val adRotAngle by infiniteRotRef.animateFloat(
                        initialValue = 0f,
                        targetValue = 360f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(4000, easing = LinearEasing)
                        ),
                        label = "adRotAngle"
                    )

                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .scale(1.1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            rotate(adRotAngle) {
                                drawCircle(
                                    color = adSub.accentColor.copy(alpha = 0.15f),
                                    radius = size.width * 0.45f
                                )
                                drawArc(
                                    brush = Brush.sweepGradient(
                                        colors = listOf(adSub.accentColor, Color(0xFF8F00FF), adSub.accentColor)
                                    ),
                                    startAngle = 0f,
                                    sweepAngle = 270f,
                                    useCenter = false,
                                    style = Stroke(width = 8f)
                                )
                            }
                        }
                        Text(
                            text = "$adCountdownSecs",
                            color = Color.White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Spacer(modifier = Modifier.height(48.dp))

                    Text(
                        text = "Sponsor Stream Active",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Loading fully animated content for ${adSub.title}...",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(40.dp))

                    // Simulated high quality interactive ad visual banner
                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        frostedOpacity = 0.15f
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = "Security Alert",
                                tint = adSub.accentColor,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = "SECURE VERIFICATION",
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Authorized school sync engine on standby.",
                                    color = Color.White.copy(alpha = 0.6f),
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Draws custom high fidelity study symbols/vectors dynamically inside are UI.
 */
@Composable
fun RenderSubjectCustomIcon(
    type: String,
    accentColor: Color,
    isUnlocked: Boolean
) {
    Canvas(modifier = Modifier.fillMaxSize().padding(14.dp)) {
        val w = size.width
        val h = size.height

        when (type) {
            "math" -> {
                // Draw math integration symbol is standard math sign
                val brush = Brush.linearGradient(colors = listOf(accentColor, Color.White))
                // Beautiful root and plus integrations
                drawLine(
                    brush = brush,
                    start = Offset(w * 0.2f, h * 0.5f),
                    end = Offset(w * 0.8f, h * 0.5f),
                    strokeWidth = 6f
                )
                drawLine(
                    brush = brush,
                    start = Offset(w * 0.5f, h * 0.2f),
                    end = Offset(w * 0.5f, h * 0.8f),
                    strokeWidth = 6f
                )
                // Diagonal cross math
                drawLine(
                    brush = brush,
                    start = Offset(w * 0.3f, h * 0.3f),
                    end = Offset(w * 0.7f, h * 0.7f),
                    strokeWidth = 3f
                )
            }
            "physics" -> {
                // Physics atom nucleus model
                drawCircle(
                    color = accentColor,
                    radius = w * 0.15f,
                    center = Offset(w * 0.5f, h * 0.5f)
                )
                // Draw elliptical orbital paths representation
                drawOval(
                    color = accentColor.copy(alpha = 0.6f),
                    topLeft = Offset(w * 0.1f, h * 0.35f),
                    size = androidx.compose.ui.geometry.Size(w * 0.8f, h * 0.3f),
                    style = Stroke(width = 3f)
                )
                drawOval(
                    color = accentColor.copy(alpha = 0.6f),
                    topLeft = Offset(w * 0.35f, h * 0.1f),
                    size = androidx.compose.ui.geometry.Size(w * 0.3f, h * 0.8f),
                    style = Stroke(width = 3f)
                )
            }
            "chemistry" -> {
                // Organic Benzene molecular ring structure
                val points = listOf(
                    Offset(w * 0.5f, h * 0.15f),
                    Offset(w * 0.85f, h * 0.35f),
                    Offset(w * 0.85f, h * 0.7f),
                    Offset(w * 0.5f, h * 0.88f),
                    Offset(w * 0.15f, h * 0.7f),
                    Offset(w * 0.15f, h * 0.35f)
                )
                for (i in points.indices) {
                    val p1 = points[i]
                    val p2 = points[(i + 1) % points.size]
                    drawLine(
                        color = accentColor,
                        start = p1,
                        end = p2,
                        strokeWidth = 4f
                    )
                }
                // Double bonds
                drawLine(
                    color = accentColor,
                    start = Offset(w * 0.46f, h * 0.23f),
                    end = Offset(w * 0.76f, h * 0.40f),
                    strokeWidth = 2f
                )
                drawLine(
                    color = accentColor,
                    start = Offset(w * 0.8f, h * 0.67f),
                    end = Offset(w * 0.52f, h * 0.83f),
                    strokeWidth = 2f
                )
            }
            "biology" -> {
                // DNA Double Helix curve indicators
                val segments = 8
                val padding = w * 0.15f
                val spacing = (w - (padding * 2)) / segments

                for (i in 0..segments) {
                    val x = padding + (i * spacing)
                    val offsetVal = (i * 0.7f).toFloat()

                    val y1 = h * 0.5f + (sin(offsetVal) * h * 0.3f).toFloat()
                    val y2 = h * 0.5f - (sin(offsetVal) * h * 0.3f).toFloat()

                    // Draw connecting ladder base pair vertical lines
                    if (i % 2 == 0) {
                        drawLine(
                            color = accentColor.copy(alpha = 0.5f),
                            start = Offset(x, y1),
                            end = Offset(x, y2),
                            strokeWidth = 3f
                        )
                    }

                    // Helix strands circles
                    drawCircle(color = accentColor, radius = 5f, center = Offset(x, y1))
                    drawCircle(color = Color.White, radius = 4f, center = Offset(x, y2))
                }
            }
        }

        // Overlaid glowing open book icon indicator overlay if unlocked!
        if (isUnlocked) {
            // Drawn as dynamic geometric mini-book on top
            val bWidth = w * 0.4f
            val bHeight = h * 0.3f
            val ox = w * 0.65f
            val oy = h * 0.65f

            // Draw bounding glowing backing circle for microbook
            drawCircle(
                color = Color.White,
                radius = w * 0.25f,
                center = Offset(ox, oy)
            )
            drawCircle(
                color = Color(0xFF00FF87), // Rich open success book neon green highlight
                radius = w * 0.22f,
                center = Offset(ox, oy)
            )

            // Book pages open wings paths representation
            val pColor = Color(0xFF050B12)
            // Left book page segment
            drawLine(
                color = pColor,
                start = Offset(ox - 8f, oy - 4f),
                end = Offset(ox - 18f, oy - 14f),
                strokeWidth = 3f
            )
            drawLine(
                color = pColor,
                start = Offset(ox - 18f, oy - 14f),
                end = Offset(ox - 18f, oy + 4f),
                strokeWidth = 3f
            )
            drawLine(
                color = pColor,
                start = Offset(ox - 18f, oy + 4f),
                end = Offset(ox - 8f, oy + 10f),
                strokeWidth = 3f
            )
            drawLine(
                color = pColor,
                start = Offset(ox - 8f, oy + 10f),
                end = Offset(ox - 8f, oy - 4f),
                strokeWidth = 3f
            )

            // Right book page segment
            drawLine(
                color = pColor,
                start = Offset(ox + 8f, oy - 4f),
                end = Offset(ox + 18f, oy - 14f),
                strokeWidth = 3f
            )
            drawLine(
                color = pColor,
                start = Offset(ox + 18f, oy - 14f),
                end = Offset(ox + 18f, oy + 4f),
                strokeWidth = 3f
            )
            drawLine(
                color = pColor,
                start = Offset(ox + 18f, oy + 4f),
                end = Offset(ox + 8f, oy + 10f),
                strokeWidth = 3f
            )
            drawLine(
                color = pColor,
                start = Offset(ox + 8f, oy + 10f),
                end = Offset(ox + 8f, oy - 4f),
                strokeWidth = 3f
            )
        }
    }
}
