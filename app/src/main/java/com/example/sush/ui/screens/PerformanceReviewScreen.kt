package com.example.sush.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.sush.data.PerformanceReview
import com.example.sush.ui.employeetheme.EmployeeTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PerformanceReviewScreen(onReviewSubmitted: (PerformanceReview) -> Unit) {
    var communication by remember { mutableIntStateOf(0) }
    var teamwork by remember { mutableIntStateOf(0) }
    var problemSolving by remember { mutableIntStateOf(0) }
    var punctuality by remember { mutableIntStateOf(0) }
    var qualityOfWork by remember { mutableIntStateOf(0) }
    var remarks by remember { mutableStateOf("") }
    val employeeName = "John Doe" // In a real app, you'd get this from the user's session or pass it as an argument.

    Scaffold(
        topBar = {
            Box(modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)) {
                Text("Performance Review", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
            }
        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.05f),
                            Color.White
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                RatingSlider(title = "Communication", value = communication, onValueChange = { communication = it })
                RatingSlider(title = "Teamwork", value = teamwork, onValueChange = { teamwork = it })
                RatingSlider(title = "Problem Solving", value = problemSolving, onValueChange = { problemSolving = it })
                RatingSlider(title = "Punctuality", value = punctuality, onValueChange = { punctuality = it })
                RatingSlider(title = "Quality of Work", value = qualityOfWork, onValueChange = { qualityOfWork = it })
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = remarks,
                    onValueChange = { remarks = it },
                    label = { Text("Remarks") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                    )
                )
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = {
                        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        val currentDate = sdf.format(Date())
                        val review = PerformanceReview(
                            employeeName = employeeName,
                            reviewDate = currentDate,
                            communication = communication,
                            teamwork = teamwork,
                            problemSolving = problemSolving,
                            punctuality = punctuality,
                            qualityOfWork = qualityOfWork,
                            remarks = remarks
                        )
                        onReviewSubmitted(review)
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("Submit Review", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Composable
fun RatingSlider(title: String, value: Int, onValueChange: (Int) -> Unit) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text("$title: $value/10", style = MaterialTheme.typography.titleMedium)
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = 0f..10f,
            steps = 9
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PerformanceReviewScreenPreview() {
    EmployeeTheme {
        PerformanceReviewScreen(onReviewSubmitted = {})
    }
}
