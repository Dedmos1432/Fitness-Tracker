@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

private val AccentBlue = Color(0xFF007AFF)

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: MainScreenViewModel = hiltViewModel(),
    openActivity: (Int) -> Unit,
    addActivity: () -> Unit,
    toProfile: ()-> Unit
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        modifier = modifier,
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                colors =TopAppBarDefaults.topAppBarColors(containerColor = Color.White) ,
                title = {
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Активности",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            )
        },
        bottomBar = {
            Column {
                HorizontalDivider()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    BottomTab(
                        label = "Активности",
                        selected = true,
                    )
                    BottomTab(
                        label = "Профиль",
                        selected = false,
                        onClick = {
                            toProfile()
                        }
                    )
                }
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            if(state.activities.isNotEmpty()){
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(20f),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    state.activities.forEach {
                        item (it.id){
                            ActivityCard(activity = it,
                                onClick = openActivity
                            )
                        }

                    }
                }

            }else{
                Spacer(modifier = Modifier.weight(1f))

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Время потренить",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Нажимай на кнопку ниже и начинаем трекать активность",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W400,
                    textAlign = TextAlign.Center
                )


                Spacer(modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                onClick = addActivity,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AccentBlue)
            ) {
                Text(
                    modifier = Modifier.padding(vertical = 7.dp),
                    text = "Старт",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.W400
                )
            }
        }
    }
}

@Composable
fun BottomTab(
    label: String,
    selected: Boolean,
    onClick: () -> Unit = {}
) {
    val color = if (selected) AccentBlue else Color.Gray
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .border(BorderStroke(2.dp, color), CircleShape)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            modifier = Modifier.clickable{
                onClick()
            },
            text = label,
            fontSize = 10.sp,
            fontWeight = FontWeight.W500,
            color = color
        )
    }
}