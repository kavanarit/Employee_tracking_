package com.example.sush.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sush.data.PerformanceReview

@Composable
fun EmployeePerformanceReviewScreen(review: PerformanceReview) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Performance Review on ${review.reviewDate}")
        Text("Communication: ${review.communication}/10")
        Text("Teamwork: ${review.teamwork}/10")
        Text("Problem Solving: ${review.problemSolving}/10")
        Text("Punctuality: ${review.punctuality}/10")
        Text("Quality of Work: ${review.qualityOfWork}/10")
        Text("Remarks: ${review.remarks}")
    }
}
