@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation.auth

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
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.dedmos.fitnesstracker.R
import ru.dedmos.fitnesstracker.domain.Male
import ru.dedmos.fitnesstracker.presentation.mappers.titleRes

private val GENDER_OPTIONS = listOf(Male.WOMAN, Male.MAN)

@Composable
fun RegistrationScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
    onRegistered: () -> Unit,
    viewModel: RegistrationViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var expanded by remember { mutableStateOf(false) }
    var isNavigatingBack by remember { mutableStateOf(false) }

    val handleBack = {
        if (!isNavigatingBack) {
            isNavigatingBack = true
            onBack()
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    Icon(
                        modifier = Modifier
                            .clickable { handleBack() }
                            .padding(start = 9.dp),
                        imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = { Text(text = "") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.registration_title),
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
                    modifier = Modifier.fillMaxWidth(),
                    onValueChange = { viewModel.processCommand(RegistrationCommand.InputLogin(it)) },
                    value = state.login,
                    placeholder = { Text(text = stringResource(R.string.login_placeholder)) },
                    isError = state.isLoginTaken,
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
                if (state.isLoginTaken) {
                    ErrorText(stringResource(R.string.registration_login_taken))
                }

                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    onValueChange = { viewModel.processCommand(RegistrationCommand.InputName(it)) },
                    value = state.name,
                    placeholder = {
                        Text(text = stringResource(R.string.registration_name_placeholder))
                    },
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )

                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    onValueChange = { viewModel.processCommand(RegistrationCommand.InputPassword(it)) },
                    value = state.password,
                    placeholder = { Text(text = stringResource(R.string.password_placeholder)) },
                    visualTransformation = PasswordVisualTransformation(),
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )

                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    onValueChange = {
                        viewModel.processCommand(RegistrationCommand.InputRepeatedPassword(it))
                    },
                    value = state.repeatedPassword,
                    placeholder = {
                        Text(text = stringResource(R.string.registration_repeat_password_placeholder))
                    },
                    visualTransformation = PasswordVisualTransformation(),
                    isError = !state.passwordsMatch,
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
                if (!state.passwordsMatch) {
                    ErrorText(stringResource(R.string.registration_passwords_mismatch))
                }
                if (state.hasEmptyFields) {
                    ErrorText(stringResource(R.string.registration_empty_fields))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.registration_gender),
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
                        text = state.male?.let { stringResource(it.titleRes()) }
                            ?: stringResource(R.string.gender_select),
                        fontWeight = FontWeight.W400,
                        fontSize = 17.sp
                    )
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        GENDER_OPTIONS.forEach { male ->
                            val label = stringResource(male.titleRes())
                            DropdownMenuItem(
                                text = { Text(text = label) },
                                onClick = {
                                    expanded = false
                                    viewModel.processCommand(RegistrationCommand.SelectGender(male))
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { viewModel.processCommand(RegistrationCommand.Submit(onRegistered)) },
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 68.dp, vertical = 14.dp),
                    text = stringResource(R.string.action_continue),
                    fontWeight = FontWeight.W600,
                    fontSize = 17.sp,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                text = stringResource(R.string.description),
                fontWeight = FontWeight.W400,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Icon(
                painter = painterResource(R.drawable.logo2),
                contentDescription = null
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun ErrorText(text: String) {
    Text(text = text, color = MaterialTheme.colorScheme.error, fontSize = 14.sp)
}