package ru.dedmos.fitnesstracker.presentation.activitylist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.dedmos.fitnesstracker.R
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.presentation.mappers.titleRes
import ru.dedmos.fitnesstracker.utils.DateFormatter

private val SecondaryTextColor = Color(60, 60, 67).copy(alpha = 0.6f)

@Composable
fun ActivityCard(
    activity: Activity,
    onClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick(activity.id) },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 14.dp)) {
            Text(
                text = stringResource(R.string.activity_distance_km, activity.distant),
                fontWeight = FontWeight.W600,
                fontSize = 22.sp
            )
            Text(
                text = DateFormatter.formatSecToMinAndHour(activity.timer),
                fontWeight = FontWeight.W400,
                fontSize = 15.sp,
                color = SecondaryTextColor
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 9.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(activity.type.titleRes()),
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp
                )
                Text(
                    text = DateFormatter.formatDateToString(activity.createdAt),
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp,
                    color = SecondaryTextColor
                )
            }
        }
    }
}
