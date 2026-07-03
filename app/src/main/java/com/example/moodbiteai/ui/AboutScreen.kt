package com.example.moodbiteai.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.example.moodbiteai.ui.theme.*

@Composable
fun AboutScreen(onBack: () -> Unit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBackground)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 25.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Row 1: Logo
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 60.dp),
                horizontalArrangement = Arrangement.Start
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(CardBackground)
                ) {
                    AsyncImage(
                        model = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSI5fVWzbt7DX-zwQ2iKCj9T0Krxx8iOtEM5A&s",
                        contentDescription = "Logo",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            // Row 2: Navigation Links
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    text = "Home",
                    color = TextSecondary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onBack() }
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "About",
                    color = AccentColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Header Title
            Text(
                text = "MoodBite.Ai",
                color = AccentColor,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Tell me how you're feeling...",
                color = TextSecondary,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
            Text(
                text = "v3.0",
                color = TextSecondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(40.dp))









            Text(
                text = "Understanding MoodBite.Ai",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "MoodBite is an Offline-First Expert System designed to regulate emotions through culinary intervention. Unlike generic AI wrappers, it uses a deterministic Emotional Vector Machine (EVM) to map linguistic signals to 28 specific emotional states, providing scientifically grounded food recommendations.",
                color = TextSecondary,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Disclaimer Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Red.copy(alpha = 0.1f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "⚠️", fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(text = "Disclaimer", color = Color.Red, fontWeight = FontWeight.Bold)
                        Text(
                            text = "No Mood Detection is Perfect. This system analyzes linguistic patterns and keyword intensity. It is not a clinical diagnostic tool and should not replace professional medical advice.",
                            color = TextSecondary,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // System Architecture Section
            Text(
                text = "🛠️ System Architecture",
                color = TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            ArchitectureStep("User Input", "\"I am furious\"")
            ArchitectureStep("Expert Panel", "• Direct Matcher\n• Conflict Physics\n• Lexicon Scorer\n• Context Analyst")
            ArchitectureStep("The Judge", "EVM Vector Engine: ANGER")
            ArchitectureStep("Food Engine", "\"Spicy Release\": Spicy Chaat")

            Spacer(modifier = Modifier.height(40.dp))

            // Test Cases Section
            Text(
                text = "🧪 Verified Test Cases",
                color = TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            TestCasesTable()

            Spacer(modifier = Modifier.height(60.dp))

            // Footer
            Text(
                text = "© 2026 MoodBite.Ai Project.",
                color = TextSecondary,
                fontSize = 12.sp
            )
            Text(
                text = "github.com/singhcod3r",
                color = AccentColor,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
            Text(
                text = "MoodBite.Ai",
                color = AccentColor,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = CardBackground),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Back to Home", color = TextPrimary)
            }
        }
}

@Composable
fun ArchitectureStep(title: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .background(CardBackground, RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text(text = title, color = AccentColor, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(text = description, color = TextPrimary, fontSize = 15.sp, modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable
fun TestCasesTable() {
    val items = listOf(
        listOf("I am absolutely furious!", "Anger", "Spicy Release", "Spicy Chaat"),
        listOf("I have a huge exam tomorrow.", "Stress", "Calming Warmth", "Masala Chai"),
        listOf("I just won the competition!", "Joy", "Celebration", "Vegetable Biryani"),
        listOf("I miss my grandmother.", "Grief", "Comfort", "Gajar Ka Halwa"),
        listOf("I'm completely lost in life.", "Confusion", "Grounding", "Oats Porridge")
    )

    Column(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
        Row(modifier = Modifier.background(CardBackground).padding(8.dp)) {
            listOf("Input", "Mood", "Strategy", "Suggestion").forEach {
                Text(text = it, color = TextSecondary, fontWeight = FontWeight.Bold, modifier = Modifier.width(120.dp), fontSize = 12.sp)
            }
        }
        items.forEach { row ->
            Row(modifier = Modifier.padding(8.dp)) {
                row.forEach { cell ->
                    Text(text = cell, color = TextPrimary, modifier = Modifier.width(120.dp), fontSize = 12.sp)
                }
            }
            Divider(color = Color.White.copy(alpha = 0.05f))
        }
    }
}
