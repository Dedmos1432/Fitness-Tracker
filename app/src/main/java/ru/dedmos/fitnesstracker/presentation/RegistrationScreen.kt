@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.dedmos.fitnesstracker.R

@Composable
fun RegistrationScreen(
    modifier: Modifier = Modifier,
    onBack: ()->Unit,
    successRegistration: ()->Unit
){

    val v = remember { mutableStateOf("") }
    val gender = listOf("Женский", "Мужской")
    var expanded by remember { mutableStateOf(false) }
    var selectedGender  by remember { mutableStateOf("Выберите") }
    var topButtonPadding by remember { mutableStateOf(50.dp) }
    if(expanded){
        topButtonPadding = 150.dp
    }else{
        topButtonPadding = 50.dp
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    Icon(
                        modifier = Modifier.padding(start = 9.dp),
                        imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                        contentDescription = "back",
                        tint = Color(0xFF007AFF)
                    )
                },
                title = {
                    Text(
                        text = ""
                    )
                }
            )
        }
    ) {innerPadding->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Регистрация",
                    fontWeight = FontWeight.Bold,
                    fontSize = 34.sp
                )
                Spacer(modifier = Modifier.height(26.dp))

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    TextField(
                        modifier = modifier.fillMaxWidth(),
                        onValueChange = {},
                        value = "",
                        placeholder = {
                            Text(
                                text = "Логин"
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,

                        )
                    )
                    TextField(
                        modifier = modifier.fillMaxWidth(),
                        onValueChange = {},
                        value = "",
                        placeholder = {
                            Text(
                                text = "Имя или никнейм"
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,

                            )
                    )
                    TextField(
                        modifier = modifier.fillMaxWidth(),
                        onValueChange = {},
                        value = "",
                        placeholder = {
                            Text(
                                text = "Пароль"
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,

                            )
                    )
                    TextField(
                        modifier = modifier.fillMaxWidth(),
                        onValueChange = {},
                        value = "",
                        placeholder = {
                            Text(
                                text = "Повторите пароль"
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,

                            )
                    )

                }
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Пол",
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                    Box() {
                        Text(
                            modifier = Modifier
                                .clickable(
                                    onClick = { expanded = !expanded },
                                    indication = null,
                                    interactionSource = remember { MutableInteractionSource() }
                                )
                                .padding(end = 19.dp),
                            text = selectedGender,
                            fontWeight = FontWeight.W400,
                            fontSize = 17.sp
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = {
                                expanded = false
                            }
                        ) {
                            gender.forEach {
                                DropdownMenuItem(
                                    text = {Text(text = it)},
                                    onClick = {
                                        expanded = false
                                        selectedGender = it
                                    }
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(topButtonPadding))
                Button(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .fillMaxWidth(),
                    onClick = successRegistration,
                    shape = RoundedCornerShape(15.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007AFF))
                ) {
                    Text(
                        modifier = Modifier.padding(horizontal = 68.dp, vertical = 14.dp),
                        text = "Продолжить",
                        fontWeight = FontWeight.W600,
                        fontSize = 17.sp,
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    modifier = modifier.fillMaxWidth(),
                    text = stringResource(R.string.description),
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0x993C3C43)

                )
                Spacer(modifier = Modifier.height(48.dp))

                Icon(
                    painter = painterResource(R.drawable.logo2),
                    contentDescription = ""
                )


            }



        }

    }

}