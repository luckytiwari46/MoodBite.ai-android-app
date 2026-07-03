package com.example.moodbiteai.ui

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.moodbiteai.data.FoodItem
import com.example.moodbiteai.data.MoodData
import com.example.moodbiteai.data.MoodRepository
import com.example.moodbiteai.ui.theme.*

@Composable
fun MainScreen() {
    var searchText by remember { mutableStateOf("") }
    var detectedMood by remember { mutableStateOf<MoodData?>(null) }
    var currentScreen by remember { mutableStateOf("Home") }
    var showErrorDialog by remember { mutableStateOf(false) }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spokenText = data?.get(0) ?: ""
            searchText = spokenText
            val mood = MoodRepository.getMoodForText(spokenText)
            if (mood != null) {
                detectedMood = mood
            } else {
                showErrorDialog = true
            }
        }
    }

    if (currentScreen == "About") {
        AboutScreen(onBack = { currentScreen = "Home" })
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBackground)
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            // Scrollable Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Row 1: Logo
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 60.dp, start = 25.dp, end = 25.dp),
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
                        .padding(top = 20.dp, start = 25.dp, end = 25.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = "Home",
                        color = if (currentScreen == "Home") AccentColor else TextSecondary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { currentScreen = "Home" }
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "About",
                        color = if (currentScreen == "About") AccentColor else TextSecondary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { currentScreen = "About" }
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

                Spacer(modifier = Modifier.height(40.dp))

                if (detectedMood == null) {
                    // Initial State - Welcome Text
                    Column(
                        modifier = Modifier.padding(top = 60.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "How are you feeling?",
                            color = TextPrimary,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Light,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    // Results State
                    ResultScreen(
                        mood = detectedMood!!,
                        onReset = {
                            detectedMood = null
                            searchText = ""
                        }
                    )
                }

                Spacer(modifier = Modifier.height(180.dp)) // Padding for bottom search bar
            }

            // Pinned Search Bar at Bottom
            if (detectedMood == null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 60.dp) // Adjusted for reachability
                ) {
                    SearchInputArea(
                        text = searchText,
                        onTextChange = { searchText = it },
                        onSearch = {
                            val mood = MoodRepository.getMoodForText(searchText)
                            if (mood != null) {
                                detectedMood = mood
                            } else if (searchText.isNotBlank()) {
                                showErrorDialog = true
                            }
                        },
                        onMicClick = {
                            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                                putExtra(RecognizerIntent.EXTRA_PROMPT, "How are you feeling?")
                            }
                            speechLauncher.launch(intent)
                        }
                    )
                }
            }

            // Error Dialog
            if (showErrorDialog) {
                AlertDialog(
                    onDismissRequest = { showErrorDialog = false },
                    title = { Text("Unrecognized Mood", color = Color.Red) },
                    text = {
                        Text(
                            "We couldn't detect your mood. Please try inputs like:\n• 'I am happy'\n• 'Feeling sad and low'\n• 'Angry and frustrated'\n• 'I am stressed'",
                            color = TextPrimary
                        )
                    },
                    confirmButton = {
                        TextButton(onClick = { showErrorDialog = false }) {
                            Text("Try Again", color = AccentColor)
                        }
                    },
                    containerColor = CardBackground,
                    shape = RoundedCornerShape(16.dp)
                )
            }
        }
    }
}

@Composable
fun SearchInputArea(
    text: String,
    onTextChange: (String) -> Unit,
    onSearch: () -> Unit,
    onMicClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .height(120.dp),
        color = CardBackground,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            TextField(
                value = text,
                onValueChange = onTextChange,
                placeholder = { Text("Tell me how you're feeling...", color = TextSecondary) },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row {
                    IconButton(onClick = { /* Img picker placeholder */ }) {
                        Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = TextSecondary)
                    }
                    IconButton(onClick = onMicClick) {
                        Icon(imageVector = Icons.Default.Mic, contentDescription = null, tint = TextSecondary)
                    }
                }

                IconButton(
                    onClick = onSearch,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(ButtonColor)
                ) {
                    Icon(imageVector = Icons.Default.Send, contentDescription = null, tint = Color.White)
                }
            }
        }
    }
}

@Composable
fun ResultScreen(mood: MoodData, onReset: () -> Unit) {
    val mainFood = mood.foods.first()

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Main Recommendation Card
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(450.dp),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = CardBackground)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = mainFood.imageUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Overlay for text readability
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f)),
                                startY = 300f
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(24.dp)
                ) {
                    Text(
                        text = "80% Match",
                        color = Color.White,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${mainFood.name} || ${mainFood.price}",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = mood.moodName.uppercase(),
                        color = TextSecondary,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Chef's Logic Section
        Surface(
            modifier = Modifier.fillMaxWidth(0.9f),
            color = Color.Transparent
        ) {
            Column {
                Text(
                    text = "\"The Chef's Logic\"",
                    color = TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = mood.description,
                    color = TextSecondary,
                    fontSize = 16.sp,
                    lineHeight = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Alternatives Section
        Text(
            text = "ALTERNATIVES",
            color = TextSecondary,
            fontSize = 12.sp,
            modifier = Modifier.fillMaxWidth(0.9f),
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(mood.foods.drop(1)) { food ->
                AlternativeFoodItem(food)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onReset,
            colors = ButtonDefaults.buttonColors(containerColor = CardBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(0.6f)
        ) {
            Text("← Start New Analysis", color = TextPrimary)
        }
    }
}

@Composable
fun AlternativeFoodItem(food: FoodItem) {
    Card(
        modifier = Modifier.size(120.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Box {
            AsyncImage(
                model = food.imageUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Text(
                text = food.price,
                color = Color.White,
                fontSize = 10.sp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
                    .background(AccentColor, RoundedCornerShape(4.dp))
                    .padding(horizontal = 4.dp)
            )
            Text(
                text = food.name,
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp)
            )
        }
    }
}
