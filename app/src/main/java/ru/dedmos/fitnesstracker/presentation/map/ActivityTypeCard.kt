package ru.dedmos.fitnesstracker.presentation.map

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.dedmos.fitnesstracker.domain.ActivityType
import ru.dedmos.fitnesstracker.presentation.mappers.titleRes
import ru.dedmos.fitnesstracker.presentation.ui.theme.LocalAppColors

@Composable
fun ActivityTypeCard(
    type: ActivityType,
    selectedType: ActivityType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isSelected = type == selectedType
    val appColors = LocalAppColors.current

    Row(
        modifier = modifier
            .width(155.dp)
            .height(104.dp)
            .clip(RoundedCornerShape(14.dp))
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) appColors.selectedBorder else appColors.unselectedBorder,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(type.titleRes()),
            fontWeight = FontWeight.W400,
            fontSize = 16.sp,
            lineHeight = 24.sp
        )
    }
}