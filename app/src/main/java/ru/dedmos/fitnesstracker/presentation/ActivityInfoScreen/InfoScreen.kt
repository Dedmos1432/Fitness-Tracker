@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation.ActivityInfoScreen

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.dedmos.fitnesstracker.presentation.States
import ru.dedmos.fitnesstracker.utils.DateFormatter


@Composable
fun InfoScreen(
    modifier: Modifier = Modifier,
    activityId: Int,
    viewModel: ActivityInfoViewModel = hiltViewModel(
        creationCallback = {factory: ActivityInfoViewModel.Factory->
            factory.create(activityId)
        }
    ),
    back: ()->Unit
){
    val state = viewModel.state.collectAsState()
    val activity = state.value.activity


    Scaffold(
        modifier = modifier,
        containerColor = Color.White,
        topBar = {

            CenterAlignedTopAppBar(
                colors =TopAppBarDefaults.topAppBarColors(containerColor = Color.White),
                title = {
                    Text(
                        text = activity?.type?.type ?: "",
                        fontWeight = FontWeight.W600,
                        fontSize = 17.sp
                    )
                },

                navigationIcon = {
                        Icon(
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clickable {
                                    viewModel.back{
                                        back()
                                    }
                                },
                            imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                            contentDescription = "back",
                            tint = Color(0xFF007AFF)
                        )
                }
            )
        }

    ) {innerPadding->
        Column(
            modifier = Modifier.padding(innerPadding).fillMaxSize().padding(start = 32.dp, end = 32.dp)
        ) {
            Text(
                modifier = Modifier.padding(bottom = 5.dp),
                text = String.format("%.2f",activity?.distant)+" км",
                fontWeight = FontWeight.W600,
                fontSize = 22.sp
            )
            Text(
                text  = DateFormatter.formatDateToString(activity?.createdAt ?: 0),
                fontWeight = FontWeight.W400,
                fontSize = 15.sp,
                color = Color(60,60,67).copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                modifier = Modifier.padding(bottom = 5.dp),
                text = DateFormatter.formatSecToMinAndHour(activity?.timer ?: 0),
                fontWeight = FontWeight.W600,
                fontSize = 22.sp
            )
            Text(
                text = "Старт ${activity?.start} · Финиш ${activity?.finish}",
                fontWeight = FontWeight.W400,
                fontSize = 15.sp,
                color = Color(60,60,67).copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = activity?.type?.type ?: "",
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp
                )
                Text(
                    text  = DateFormatter.formatDateToString(activity?.createdAt ?: 0),
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp,
                    color = Color(60,60,67).copy(alpha = 0.6f)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            TextField(
                modifier = Modifier.fillMaxWidth().background(color = Color(120,120,128).copy(alpha = 0.16f)),
                onValueChange = {
                    viewModel.inputComment(it)
                },
                value = state.value.comment,
                placeholder = {
                    Text(
                        text = "Комметарий",
                        fontWeight = FontWeight.W400,
                        fontSize = 17.sp,
                        color = Color(60,60,67).copy(alpha = 0.6f)
                    )
                }
            )



        }

    }





}