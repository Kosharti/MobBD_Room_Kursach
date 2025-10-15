package org.example.project.trade.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.R



@Composable
fun StockInfo(
    stockIcon: Painter,
    stockPrice: Double,
    growthPercent: Double
){
    val isPositiveGrowth = growthPercent >= 0
    val growthColor = if (isPositiveGrowth) Color(0xFF008000) else Color(0xFFff0000)
    val growthPercentText = if (isPositiveGrowth) "+${growthPercent}%" else "${growthPercent}%"
    val growthText = if (isPositiveGrowth) {
        "+${"%.2f".format(stockPrice * (growthPercent / 100))}"
    } else {
        "%.2f".format(stockPrice * (growthPercent / 100))
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        Image(
            painter = stockIcon,
            contentDescription = "icon",
            Modifier.size(72.dp)
        )
        Text(
            text = "$stockPrice ₽",
            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
            fontSize = 24.sp,
            color = Color(0xFF744B93)
        )
        Text(
            text = "$growthText ₽ ($growthPercentText)",
            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
            fontSize = 12.sp,
            color = growthColor
        )
    }
}