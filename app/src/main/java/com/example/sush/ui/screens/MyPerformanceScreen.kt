package com.example.sush.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sush.data.PerformanceReview
import com.example.sush.data.PerformanceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyPerformanceScreen(
    viewModel: PerformanceViewModel = viewModel(factory = PerformanceViewModel.provideFactory())
) {
    val reviews by viewModel.allReviews.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Performance") }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(reviews) { review ->
                PerformanceReviewCard(review = review)
            }
        }
    }
}

@Composable
fun PerformanceReviewCard(review: PerformanceReview) {
    val averageRating = (review.communication + review.teamwork + review.problemSolving + review.punctuality + review.qualityOfWork) / 5.0

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Review Date: ${review.reviewDate}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Overall Rating: %.1f".format(averageRating))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Remarks: ${review.remarks}")
        }
    }
}
