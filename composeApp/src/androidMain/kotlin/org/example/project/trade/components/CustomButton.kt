package org.example.project.trade.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.R

@Preview
@Composable
fun CustomButtonPreview(){
    Row {
        CustomButton(
            buttonText = "Продать",
            color = Color(0xFFFF3737)
        )
        CustomButton(
            buttonText = "Купить",
            color = Color(0xFF44AE3E)
        )
    }
}

@Composable
fun CustomButton(buttonText: String, color: Color) {
    Box(
        modifier = Modifier
            .background(color = color, shape = RoundedCornerShape(15.dp))
            .padding(vertical = 15.dp, horizontal = 50.dp)
    ){
        Text(
            text = buttonText,
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            fontSize = 14.sp,
            color = Color.White
        )
    }
}