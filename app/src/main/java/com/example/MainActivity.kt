package com.example

import android.os.Bundle
import android.view.HapticFeedbackConstants
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.HolographicAuroraBackground
import com.example.ui.components.GlassCard
import com.example.ui.components.appleSpringClick
import com.example.ui.screens.AchievementsScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.StudyViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val studyViewModel: StudyViewModel = viewModel()
        
        // Root scaffold with edge to edge transparent styling
        Scaffold(
          modifier = Modifier.fillMaxSize(),
          containerColor = Color.Transparent
        ) { innerPadding ->
          // Animated Aura Background flowing infinitely behind screen
          HolographicAuroraBackground {
            MainAppLayout(
              viewModel = studyViewModel,
              modifier = Modifier.fillMaxSize()
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun MainAppLayout(
  viewModel: StudyViewModel,
  modifier: Modifier = Modifier
) {
  val activeTab by viewModel.currentTab.collectAsState()
  val activeSubject by viewModel.selectedSubject.collectAsState()

  Box(modifier = modifier) {
    // --- MAIN PAGES RENDER FRAME WITH CORRESPONDING NAVIGATION TABS ---
    // If a subject is currently selected and opened, load details detail screen as an overlay, else standard tab views.
    AnimatedContent(
      targetState = activeSubject,
      transitionSpec = {
        slideInVertically(
          initialOffsetY = { it },
          animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow)
        ) + fadeIn() with slideOutVertically(
          targetOffsetY = { it },
          animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMedium)
        ) + fadeOut()
      },
      label = "screenNavigator"
    ) { currentSub ->
      if (currentSub != null) {
        SubjectDetailScreen(
          viewModel = viewModel,
          onBack = { viewModel.selectSubject(null) }
        )
      } else {
        // Render Active Navigation Tab Screen
        when (activeTab) {
          0 -> DashboardScreen(
            viewModel = viewModel,
            onSubjectClick = { sub -> viewModel.selectSubject(sub) }
          )
          1 -> LibraryScreen(
            viewModel = viewModel,
            onSubjectClick = { sub -> viewModel.selectSubject(sub) }
          )
          2 -> AchievementsScreen(
            viewModel = viewModel
          )
        }
      }
    }

    // --- FLOATING TRANSLUCENT GLASS NAVIGATION BAR ---
    // Only overlay the bottom bar if the detailed lecture notes view is NOT open!
    if (activeSubject == null) {
      Box(
        modifier = Modifier
          .align(Alignment.BottomCenter)
          .navigationBarsPadding() // Proper notch/nav bar padding safety in Android
          .padding(bottom = 24.dp)
      ) {
        FloatingGlassTabBar(
          selectedIndex = activeTab,
          onTabSelected = { idx -> viewModel.selectTab(idx) }
        )
      }
    }
  }
}

data class TabItem(val id: Int, val label: String, val icon: String)

@Composable
fun FloatingGlassTabBar(
  selectedIndex: Int,
  onTabSelected: (Int) -> Unit
) {
  val view = LocalView.current
  val items = listOf(
    TabItem(0, "Dashboard", "⚡"),
    TabItem(1, "Vault", "📚"),
    TabItem(2, "Milestones", "🏆")
  )

  // Floating Bar Container with Apple frosted-glass elements
  GlassCard(
    modifier = Modifier
      .fillMaxWidth(0.85f)
      .height(68.dp),
    shape = RoundedCornerShape(34.dp),
    frostedOpacity = 0.15f
  ) {
    Box(modifier = Modifier.fillMaxSize()) {
      // Bouncy Spring slider back plate highlighting the active item
      val targetOffsetMultiplier = when (selectedIndex) {
        0 -> 0f
        1 -> 1f
        else -> 2f
      }

      // Spring active selection indicator
      val springOffset by animateFloatAsState(
        targetValue = targetOffsetMultiplier,
        animationSpec = spring(
          dampingRatio = Spring.DampingRatioMediumBouncy,
          stiffness = Spring.StiffnessMedium
        ),
        label = "activeTabSpring"
      )

      // Background Highlight active fluid bubble pill
      BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val barWidth = maxWidth
        val activePillWidth = barWidth / 3f

        Box(
          modifier = Modifier
            .width(activePillWidth)
            .fillMaxHeight()
            .padding(6.dp)
            .offset(x = activePillWidth * springOffset)
            .background(
              color = Color.White.copy(alpha = 0.08f),
              shape = RoundedCornerShape(28.dp)
            )
            .border(
              width = 1.dp,
              color = Color.White.copy(alpha = 0.25f),
              shape = RoundedCornerShape(28.dp)
            )
            .shadow(
              elevation = 4.dp,
              shape = RoundedCornerShape(28.dp),
              ambientColor = Color.White.copy(alpha = 0.3f),
              spotColor = Color.Transparent
            )
        )
      }

      // Render Row of Interactive Tab Buttons
      Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        items.forEach { tab ->
          val isSelected = selectedIndex == tab.id

          Column(
            modifier = Modifier
              .weight(1f)
              .fillMaxHeight()
              .clickable(
                interactionSource = null,
                indication = null
              ) {
                if (selectedIndex != tab.id) {
                  view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                  onTabSelected(tab.id)
                }
              },
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            // Animated spring Scale for icon
            val iconScale by animateFloatAsState(
              targetValue = if (isSelected) 1.25f else 1.0f,
              animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
              ),
              label = "iconScale"
            )

            Text(
              text = tab.icon,
              fontSize = 20.sp,
              modifier = Modifier.scale(iconScale)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = tab.label,
              color = if (isSelected) Color.White else Color.White.copy(alpha = 0.45f),
              fontSize = 9.sp,
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
              letterSpacing = 0.5.sp
            )
          }
        }
      }
    }
  }
}
