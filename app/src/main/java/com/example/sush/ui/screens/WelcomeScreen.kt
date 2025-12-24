package com.example.sush.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sush.R
import com.example.sush.ui.employeetheme.EmployeeTheme

@Composable
fun WelcomeScreen(
    onHrLoginClick: () -> Unit,
    onEmployeeLoginClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFE3F2FD),
                            Color(0xFFEDE7F6),
                            Color.White
                        )
                    )
                )
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo with shadow and circular background
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .shadow(8.dp, RoundedCornerShape(70.dp))
                    .background(Color.White, RoundedCornerShape(70.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "App Logo",
                    modifier = Modifier.size(100.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Welcome Text
            Text(
                text = "Welcome to",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Text(
                text = "Talent Flow",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF673AB7)
            )
            Text(
                text = "Focus on your success",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Gradient HR Login Button
            Button(
                onClick = onHrLoginClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 4.dp
                ),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7))
            ) {
                Text(
                    "Login as HR",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tonal Employee Login Button with subtle gradient
            FilledTonalButton(
                onClick = onEmployeeLoginClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = Brush.horizontalGradient(
                        colors = listOf(Color(0xFFD1C4E9), Color(0xFFB39DDB))
                    ).toColor(), // helper extension for gradient
                    contentColor = Color.White
                )
            ) {
                Text(
                    "Login as Employee",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// Helper extension to convert Brush to Color (approximation for FilledTonalButton)
fun Brush.toColor(): Color = Color(0xFF9575CD)

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    EmployeeTheme {
        WelcomeScreen(onHrLoginClick = {}, onEmployeeLoginClick = {})
    }
}
