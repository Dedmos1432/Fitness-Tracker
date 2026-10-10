@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.dedmos.fitnesstracker.R

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = hiltViewModel(),
    onBack: ()->Unit,
    finish: ()->Unit
){

    val state = viewModel.state.collectAsState()

    val correctData = state.value.correctData

    var isNavBack by remember {mutableStateOf(false) }

    val handleBAck = {
        if(!isNavBack){
            isNavBack = true
            onBack()
        }
    }

    Scaffold(
        modifier = modifier.padding(start = 16.dp, end = 16.dp),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "")
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier.clip(CircleShape).clickable{
                            handleBAck()
                        },
                        imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                        contentDescription = "back",
                        tint = Color(0xFF007AFF)
                    )

                }
            )
        }
    ) { innerPadding->
        Column(
            modifier = Modifier.padding(innerPadding),

        ) {
            Text(
                modifier = modifier.padding(bottom = 26.dp),
                text = "Войти",
                fontWeight = FontWeight.W700,
                fontSize = 34.sp
            )
            TextField(
                modifier = modifier.fillMaxWidth().padding(bottom = 16.dp).border(
                    width = 1.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp)),
                onValueChange = {
                    viewModel.processCommand(LoginCommands.InputLogin(it))

                },
                value = state.value.login,
                placeholder = {
                    Text(
                        text = "Логин"
                    )
                },
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White


                    )
            )

            TextField(
                modifier = modifier.fillMaxWidth().border(
                        width = 1.dp,
                color = Color.Black,
                shape = RoundedCornerShape(8.dp)),
                onValueChange = {
                    viewModel.processCommand(LoginCommands.InputPassword(it))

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
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White

                    )
            )
            if(!correctData){
                Text(
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally),
                    text = "Неверный логин или пароль",
                    color = Color.Red,
                    fontSize = 14.sp
                )
            }

            Button(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth()
                    .padding(top = 40.dp),
                onClick = {
                    viewModel.processCommand(LoginCommands.Continue{
                        finish()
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

            Icon(
                painter = painterResource(R.drawable.logo),
                contentDescription = "",
                modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.weight(1f))

        }

    }

}