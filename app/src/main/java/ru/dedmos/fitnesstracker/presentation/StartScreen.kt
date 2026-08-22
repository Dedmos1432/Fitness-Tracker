@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.dedmos.fitnesstracker.R

@Composable
fun StartScreen(
    modifier: Modifier = Modifier,
    onRegistration: ()->Unit,
    onLogIn: ()->Unit
){
    Scaffold(
        modifier = modifier
    ) {innerPading->
        Column(
            modifier =  Modifier.fillMaxSize().padding(innerPading),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(300.dp))

            Column(
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ){

                Icon(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "Logo"
                )
                Spacer(modifier = Modifier.height(56.dp))

                Text(
                    text = "Лучший фитнес трекер в ДВФУ",
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    textAlign = TextAlign.Center,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Созданный студнетом",
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF3C3C43)
                )

            }
            Spacer(modifier = Modifier.height(93.dp))

            Column(
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom

            ) {
                Button(
                    onClick = onRegistration,
                    shape = RoundedCornerShape(15.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007AFF))
                ) {
                    Text(
                        modifier = Modifier.padding(horizontal = 68.dp, vertical = 14.dp),
                        text = "Зарегестрироваться",
                        fontWeight = FontWeight.W600,
                        fontSize = 17.sp,
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    modifier = Modifier.clickable(
                        onClick = onLogIn,
                        indication = null,
                        interactionSource = remember{ MutableInteractionSource() },
                    ),
                    text = "Уже ест аккаунт?",
                    fontWeight = FontWeight.W600,
                    fontSize = 17.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF007AFF)
                )
                Spacer(modifier = Modifier.height(46.dp))
            }

        }
    }
}