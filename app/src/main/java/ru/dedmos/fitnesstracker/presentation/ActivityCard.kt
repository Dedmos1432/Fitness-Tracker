package ru.dedmos.fitnesstracker.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.utils.DateFormatter

@Composable
fun ActivityCard(
    modifier: Modifier = Modifier,
    activity: Activity,
    onClick: (Int)->Unit
){
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = Color.Transparent, shape = RoundedCornerShape(10.dp))
            .clickable(
                onClick={
                    onClick(activity.id)
                }
            ),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    )
    {
        Text(
            modifier = Modifier.padding(start = 16.dp, top = 14.dp),
            text  = String.format("%.2f",activity.distant)+" км",
            fontWeight = FontWeight.W600,
            fontSize = 22.sp
        )
        Text(
            modifier = Modifier.padding(start = 16.dp),
            text  = DateFormatter.formatSecToMinAndHour(activity.timer),
            fontWeight = FontWeight.W400,
            fontSize = 15.sp,
            color = Color(60,60,67).copy(alpha = 0.6f)
        )
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, bottom = 14.dp, top = 9.dp)

        ) {
            Text(
                text  = activity.type.type,
                fontWeight = FontWeight.W400,
                fontSize = 15.sp
            )
            Text(
                text  = DateFormatter.formatDateToString(activity.createdAt),
                fontWeight = FontWeight.W400,
                fontSize = 15.sp,
                color = Color(60,60,67).copy(alpha = 0.6f)
            )
        }

    }


}