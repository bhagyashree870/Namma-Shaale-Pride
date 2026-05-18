package com.example.nammashaalepride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var currentScreen by remember { mutableStateOf("home") }

            when (currentScreen) {

                "home" -> HomeScreen(
                    onDailyMealClick = { currentScreen = "meal" },
                    onFacilitiesClick = { currentScreen = "facilities" },
                    onStudentStarsClick = { currentScreen = "stars" },
                    onFeedbackClick = { currentScreen = "feedback" }
                )

                "meal" -> DailyMealScreen()
                "facilities" -> FacilitiesScreen()
                "stars" -> StudentStarsScreen()
                "feedback" -> FeedbackScreen()
            }
        }
    }
}

@Composable
fun DailyMealScreen() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Today's Meal",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Rice, Sambar, Egg",
            fontSize = 22.sp
        )
    }
}

@Composable
fun FacilitiesScreen() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "School Facilities",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Library")
        Text("Computer Lab")
        Text("Playground")
    }
}

@Composable
fun StudentStarsScreen() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Top Students",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Rahul")
        Text("Sneha")
        Text("Arjun")
    }
}

@Composable
fun FeedbackScreen() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Feedback Page",
            fontSize = 28.sp
        )
    }
}

@Composable
fun HomeScreen(
    onDailyMealClick: () -> Unit,
    onFacilitiesClick: () -> Unit,
    onStudentStarsClick: () -> Unit,
    onFeedbackClick: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Namma Shaale Pride",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = onDailyMealClick) {
            Text("Daily Meal")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onFacilitiesClick) {
            Text("Facilities")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onStudentStarsClick) {S
            Text("Student Stars")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onFeedbackClick) {
            Text("Feedback")
        }
    }
}
