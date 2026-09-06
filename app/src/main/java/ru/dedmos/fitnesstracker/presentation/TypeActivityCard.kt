package ru.dedmos.fitnesstracker.presentation

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ActivityTypeCard(
    onClick: () -> Unit,
    isSelectedType: ActivityType,
    modifier: Modifier = Modifier,
    type: ActivityType
) {
    Row(
        modifier = modifier
            .width(155.dp)
            .height(104.dp)
            .clip(RoundedCornerShape(14.dp))
            .border(
                width = if (isSelectedType.equals(type) ) 2.dp else 1.dp,
                color = if (isSelectedType.equals(type)) {
                    Color(0xFF4D00FF)
                } else {
                    Color(0xFFE0E0E0)
                },
                shape = RoundedCornerShape(14.dp)
            )
            .clickable {
                onClick()
            },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = type.type,
            fontWeight = FontWeight.W400,
            fontSize = 16.sp,
            lineHeight = 24.sp
        )
    }
}