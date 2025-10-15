package org.example.project.trade.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.R
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin
import androidx.compose.ui.res.painterResource

data class InfoBoxData(
    val percentage: Int,
    val textPrice: String
)

@Composable
fun InfoBox(
    firstBox: InfoBoxData,
    secondBox: InfoBoxData,
    thirdBox: InfoBoxData,
    fourthBox: InfoBoxData,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            TradesInfoBox(
                infoText = "Покупка",
                percentArc = firstBox.percentage,
                icon = painterResource(R.drawable.buy),
                percentPrice = firstBox.textPrice,
                isHoldInfo = false
            )
            TradesInfoBox(
                infoText = "Продажа",
                percentArc = secondBox.percentage,
                icon = painterResource(R.drawable.sell),
                percentPrice = secondBox.textPrice,
                isHoldInfo = false
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            TradesInfoBox(
                infoText = "Спот",
                percentArc = thirdBox.percentage,
                icon = painterResource(R.drawable.spot),
                percentPrice = thirdBox.textPrice,
                isHoldInfo = false
            )
            TradesInfoBox(
                infoText = "Удержание",
                percentArc = fourthBox.percentage,
                icon = painterResource(R.drawable.hold),
                percentPrice = fourthBox.textPrice,
                isHoldInfo = true
            )
        }
    }
}

@Composable
fun TradesInfoBox(
    infoText: String,
    percentArc: Int,
    icon: Painter,
    percentPrice: String,
    isHoldInfo: Boolean
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(180.dp)
            .border(
                width = 2.dp,
                color = Color(0xFFD197C3),
                shape = RoundedCornerShape(30.dp)
            )
            .padding(vertical = 16.dp)
    ) {
        Text(
            text = infoText,
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            color = Color(0xFF777777),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        ArcProgressIndicator(
            percentArc = percentArc,
            icon = icon,
            isHoldInfo = isHoldInfo
        )

        Text(
            text = percentPrice,
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            fontSize = 14.sp,
            color = Color(0xFF777777),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun ArcProgressIndicator(
    percentArc: Int,
    icon: Painter,
    isHoldInfo: Boolean
) {
    val sweepAngle = 250f * percentArc / 100

    Box(modifier = Modifier.size(100.dp), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(100.dp)) {
            val strokeWidth = 5.5.dp.toPx()
            val arcRadius = min(size.width, size.height) / 2 - strokeWidth / 8

            if (!isHoldInfo) {
                drawArc(
                    color = Color(0xFFB799BD),
                    startAngle = 145f,
                    sweepAngle = 250f,
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )


                drawArc(
                    color = Color(0xFFFF00B2),
                    startAngle = 145f,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )
            } else {
                val gradient = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFF00B2),
                        Color(0xFFC9C900),
                        Color(0xFFFF0004)
                    ),
                    start = Offset(100f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY,0f)
                )
                drawArc(
                    brush = gradient,
                    startAngle = 145f,
                    sweepAngle = 250f,
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )
            }

            val endAngle = 145f + sweepAngle
            val endAngleRad = Math.toRadians(endAngle.toDouble())
            val centerX = size.width / 2 + arcRadius * cos(endAngleRad).toFloat()
            val centerY = size.height / 2 + arcRadius * sin(endAngleRad).toFloat()

            drawCircle(
                color = Color(0xFFFF00B2),
                radius = 6.5.dp.toPx(),
                center = Offset(centerX, centerY)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                painter = icon,
                contentDescription = "icon",
                tint = Color(0xFF744B93),
                modifier = Modifier.size(32.dp)
            )
            Text(
                text = "$percentArc%",
                fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                fontSize = 18.sp,
                color = Color(0xFF744B93)
            )
        }
    }
}