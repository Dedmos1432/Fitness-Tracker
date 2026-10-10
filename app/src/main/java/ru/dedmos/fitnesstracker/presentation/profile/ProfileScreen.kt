@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation.profile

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.dedmos.fitnesstracker.presentation.BottomTab

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
    afterSave:()->Unit ,
    logout: ()-> Unit ,
    toChangePassword: ()->Unit,
    toMain: ()-> Unit
){

    val state = viewModel.state.collectAsState()


    Scaffold(
        containerColor = Color.White,
        modifier = modifier.fillMaxSize().padding(start = 16.dp, end = 16.dp, top = 50.dp),
        topBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Профиль",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.W600
                )

                Text(
                    modifier = Modifier.clickable{
                        viewModel.processCommand(ProfileCommands.Save{
                            afterSave()
                        })
                    },
                    text = "Сохранить",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W700,
                    color = Color(0xFF4809F3)
                )
            }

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
                        selected = false,
                        onClick = {
                            toMain()

                        }
                    )
                    BottomTab(
                        label = "Профиль",
                        selected = true,
                    )
                }
            }
        }
        
    ) {innerPading->
        Column(
            modifier = Modifier.fillMaxWidth().padding(innerPading)
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                value = state.value.login,
                onValueChange = {
                    viewModel.processCommand(ProfileCommands.InputLogin(it))
                },
                label = {
                    Text(
                        "Логин"
                    )
                }

            )
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.value.name,
                onValueChange = {
                    viewModel.processCommand(ProfileCommands.InputName(it))
                },
                label = {
                    Text(
                        "Имя или никнейм"
                    )
                }

            )
            Spacer(modifier = Modifier.height(28.dp))
            Text(
                modifier = Modifier.clickable{
                        toChangePassword()
                },
                text = "Изменить пароль",
                fontSize = 16.sp,
                fontWeight = FontWeight.W700,
                color = Color(0xFF4809F3)
            )
            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.processCommand(ProfileCommands.Logout)
                    logout()
                },
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB00020)),
                modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp)
            ) {

                Text(
                    text = "Выйти",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W700
                )


            }

        }
    }



}