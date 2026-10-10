@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation

import android.widget.Toast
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.dedmos.fitnesstracker.R
import ru.dedmos.fitnesstracker.domain.Male

@Composable
fun RegistrationScreen(
    modifier: Modifier = Modifier,
    onBack: ()->Unit,
    successRegistration: ()->Unit,
    viewModel: RegistrationViewModel = hiltViewModel()
){


    val gender = listOf(Male.WOMAN,Male.MAN)
    var expanded by remember { mutableStateOf(false) }
    var selectedGender  by remember { mutableStateOf("Выберите") }
    var topButtonPadding by remember { mutableStateOf(50.dp) }

    var isNavBack by remember {mutableStateOf(false) }

    val handleBAck = {
        if(!isNavBack){
            isNavBack = true
            onBack()
        }
    }

    if(expanded){
        topButtonPadding = 150.dp
    }else{
        topButtonPadding = 50.dp
    }

    val state = viewModel.state.collectAsState()
        Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    Icon(
                        modifier = Modifier.clickable{
                            handleBAck()
                        }.padding(start = 9.dp),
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
                        onValueChange = {
                            viewModel.processCommands(RegistrationCommands.InputLogin(it))
                        },
                        value = state.value.login,
                        placeholder = {
                            Text(
                                text = "Логин"
                            )
                        },
                        isError = state.value.errorLogin,
                        shape = RoundedCornerShape(8.dp),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                        )
                    )
                    if (state.value.errorLogin) {
                        Text(
                            text = "Такой логин уже существует",
                            color = Color.Red,
                            fontSize = 14.sp
                        )
                    }
                    TextField(
                        modifier = modifier.fillMaxWidth(),
                        onValueChange = {
                            viewModel.processCommands(RegistrationCommands.InputName(it))
                        },
                        value = state.value.name,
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
                        onValueChange = {
                            viewModel.processCommands(RegistrationCommands.InputPassword(it))
                        },
                        value = state.value.password,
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
                        onValueChange = {
                            viewModel.processCommands(RegistrationCommands.InputRepeatPassword(it))

                        },
                        value = state.value.repeatPassword,
                        placeholder = {
                            Text(
                                text = "Повторите пароль"
                            )
                        },
                        isError = !state.value.equalsPassword,
                        shape = RoundedCornerShape(8.dp),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,

                            )
                    )
                    if (!state.value.equalsPassword) {
                        Text(
                            text = "Пароли не совпадают",
                            color = Color.Red,
                            fontSize = 14.sp
                        )
                    }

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
                    Box {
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
                                    text = {Text(text = it.type)},
                                    onClick = {
                                        expanded = false
                                        selectedGender = it.type
                                        viewModel.processCommands(RegistrationCommands.SelectMale(it))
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
                    onClick = {
                        viewModel.processCommands(RegistrationCommands.Continue{
                            successRegistration()
                        })
                    },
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
                Spacer(modifier = Modifier.weight(1f))

                Text(
                    modifier = modifier.fillMaxWidth().padding(bottom = 20.dp),
                    text = stringResource(R.string.description),
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0x993C3C43)

                )
                Icon(
                    painter = painterResource(R.drawable.logo2),
                    contentDescription = ""
                )
                Spacer(modifier = Modifier.weight(1f))
            }



        }

    }

}