package org.example.project.recommendation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import org.example.project.recommendation.components.ProfileButton
import org.example.project.recommendation.components.StocksList

@Composable
fun RecommendationPage(
    navController: NavController
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.background(Color(0xFFF4CCFC)).fillMaxSize().padding(vertical = 45.dp, horizontal = 24.dp)
    ) {
        ProfileButton(navController)
        Spacer(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 16.dp)
                .background(color = Color.LightGray)
                .height(1.5.dp)
        )
        StocksList()
    }
}