package com.example.sush.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.sush.R
import com.example.sush.ui.employeetheme.EmployeeTheme
import kotlinx.coroutines.launch

data class OnboardingPage(
    val title: String,
    val description: String,
    val imageResId: Int
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingPagerScreen(onFinish: () -> Unit) {
    val pages = listOf(
        OnboardingPage(
            title = "Track Performance Seamlessly",
            description = "Monitor employee performance with intuitive charts and real-time data.",
            imageResId = R.drawable.track // Replace with your image
        ),
        OnboardingPage(
            title = "Manage Tasks Efficiently",
            description = "Assign, track, and manage tasks to ensure projects are completed on time.",
            imageResId = R.drawable.task// Replace with your image
        ),
        OnboardingPage(
            title = "Streamline HR Processes",
            description = "Simplify employee management, from onboarding to performance reviews.",
            imageResId = R.drawable.proces// Replace with your image
        )
    )

    val pagerState = rememberPagerState(pageCount = { pages.size })
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize()) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            OnboardingScreen(
                title = pages[page].title,
                description = pages[page].description,
                imageResId = pages[page].imageResId
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Show Skip button if not on the last page
            if (pagerState.currentPage < pages.size - 1) {
                TextButton(onClick = onFinish) {
                    Text("Skip")
                }
            } else {
                // Add a spacer to keep the finish button on the right
                Spacer(modifier = Modifier)
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                // Show Back button if not on the first page
                if (pagerState.currentPage > 0) {
                    TextButton(onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
                        }
                    }) {
                        Text("Back")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }

                Button(onClick = {
                    if (pagerState.currentPage < pages.size - 1) {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    } else {
                        onFinish()
                    }
                }) {
                    Text(if (pagerState.currentPage < pages.size - 1) "Next" else "Finish")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingPagerScreenPreview() {
    EmployeeTheme {
        OnboardingPagerScreen(onFinish = {})
    }
}
