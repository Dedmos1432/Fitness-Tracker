@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel


@Composable
fun ChangePasswordScreen(
    modifier: Modifier = Modifier,
    onBack: ()-> Unit,
    apply: ()-> Unit,
    viewModel: ChangePasswordViewModel = hiltViewModel()
){
    val state = viewModel.state.collectAsState()
    var isNavBack by remember { mutableStateOf(false) }

    val handleBack = {
        if(!isNavBack){
            isNavBack = true
            onBack()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        topBar = {
            TopAppBar(
                navigationIcon = {
                    Icon(
                        modifier = Modifier.clickable{
                            handleBack()
                        },
                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                        contentDescription = "back"
                    )
                },
                title = {
                    Text(
                        text = "Изменить пароль",
                        fontWeight = FontWeight.W600,
                        fontSize = 20.sp
                    )
                }
            )
        }
    ) {innerPadding->
        Column(
            modifier = Modifier.fillMaxWidth().padding(innerPadding)
        ) {

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.value.oldPassword,
                placeholder = {
                    Text(
                        text = "Старый пароль"
                    )
                },
                onValueChange = {
                    viewModel.processCommand(PasswordCommands.InputOldPassword(it))
                }
            )
            Spacer(modifier = Modifier.height(44.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.value.newPassword,
                placeholder = {
                    Text(
                        text = "Новый пароль"
                    )
                },
                onValueChange = {
                    viewModel.processCommand(PasswordCommands.InputNewPassword(it))
                }
            )
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.value.repeatPassword,
                placeholder = {
                    Text(
                        text = "Повторите пароль"
                    )
                },
                onValueChange = {
                    viewModel.processCommand(PasswordCommands.RepeatPassword(it))
                }
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                modifier = Modifier.align(Alignment.CenterHorizontally).fillMaxWidth(),
                onClick = {
                    viewModel.processCommand(PasswordCommands.Save{
                        apply()
                    })

                },
                colors = ButtonDefaults.buttonColors(containerColor =  Color(0xFF007AFF))
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 68.dp, vertical = 14.dp),
                    text = "Принять",
                    fontWeight = FontWeight.W600,
                    fontSize = 17.sp,
                    textAlign = TextAlign.Center
                )
            }






        }

    }





}