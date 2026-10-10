@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation.activityinfo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.dedmos.fitnesstracker.R
import ru.dedmos.fitnesstracker.presentation.formatters.durationText
import ru.dedmos.fitnesstracker.presentation.formatters.relativeDateText
import ru.dedmos.fitnesstracker.presentation.mappers.titleRes
import ru.dedmos.fitnesstracker.presentation.ui.theme.LocalAppColors

@Composable
fun InfoScreen(
    activityId: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ActivityInfoViewModel = hiltViewModel(
        creationCallback = { factory: ActivityInfoViewModel.Factory -> factory.create(activityId) }
    )
) {
    val state by viewModel.state.collectAsState()
    val activity = state.activity
    val appColors = LocalAppColors.current

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    Text(
                        text = activity?.let { stringResource(it.type.titleRes()) } ?: "",
                        fontWeight = FontWeight.W600,
                        fontSize = 17.sp
                    )
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .clickable { viewModel.saveComment(onBack) },
                        imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 32.dp)
        ) {
            if (activity == null) return@Column

            Text(
                modifier = Modifier.padding(bottom = 5.dp),
                text = stringResource(R.string.activity_distance_km, activity.distant),
                fontWeight = FontWeight.W600,
                fontSize = 22.sp
            )
            Text(
                text = relativeDateText(activity.createdAt),
                fontWeight = FontWeight.W400,
                fontSize = 15.sp,
                color = appColors.secondaryText
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                modifier = Modifier.padding(bottom = 5.dp),
                text = durationText(activity.timer),
                fontWeight = FontWeight.W600,
                fontSize = 22.sp
            )
            Text(
                text = stringResource(R.string.activity_time_range, activity.start, activity.finish),
                fontWeight = FontWeight.W400,
                fontSize = 15.sp,
                color = appColors.secondaryText
            )
            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(activity.type.titleRes()),
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp
                )
                Text(
                    text = relativeDateText(activity.createdAt),
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp,
                    color = appColors.secondaryText
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = appColors.surfaceVariant),
                onValueChange = viewModel::onCommentChange,
                value = state.comment,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent
                ),
                placeholder = {
                    Text(
                        text = stringResource(R.string.activity_comment),
                        fontWeight = FontWeight.W400,
                        fontSize = 17.sp,
                        color = appColors.secondaryText
                    )
                }
            )
        }
    }
}
