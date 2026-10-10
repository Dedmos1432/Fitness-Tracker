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
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.dedmos.fitnesstracker.R

@Composable
fun ChangePasswordScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
    onApplied: () -> Unit,
    viewModel: ChangePasswordViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var isNavigatingBack by remember { mutableStateOf(false) }

    val handleBack = {
        if (!isNavigatingBack) {
            isNavigatingBack = true
            onBack()
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        topBar = {
            TopAppBar(
                navigationIcon = {
                    Icon(
                        modifier = Modifier.clickable { handleBack() },
                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = {
                    Text(
                        text = stringResource(R.string.change_password_title),
                        fontWeight = FontWeight.W600,
                        fontSize = 20.sp
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
        ) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.oldPassword,
                placeholder = { Text(stringResource(R.string.change_password_old)) },
                visualTransformation = PasswordVisualTransformation(),
                isError = state.error == ChangePasswordError.WrongOldPassword,
                onValueChange = {
                    viewModel.processCommand(ChangePasswordCommand.InputOldPassword(it))
                }
            )
            Spacer(modifier = Modifier.height(44.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.newPassword,
                placeholder = { Text(stringResource(R.string.change_password_new)) },
                visualTransformation = PasswordVisualTransformation(),
                onValueChange = {
                    viewModel.processCommand(ChangePasswordCommand.InputNewPassword(it))
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.repeatedPassword,
                placeholder = { Text(stringResource(R.string.registration_repeat_password_placeholder)) },
                visualTransformation = PasswordVisualTransformation(),
                isError = state.error == ChangePasswordError.PasswordsMismatch,
                onValueChange = {
                    viewModel.processCommand(ChangePasswordCommand.InputRepeatedPassword(it))
                }
            )

            val errorRes = when (state.error) {
                ChangePasswordError.WrongOldPassword -> R.string.change_password_wrong_old
                ChangePasswordError.PasswordsMismatch -> R.string.registration_passwords_mismatch
                null -> null
            }
            if (errorRes != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(errorRes),
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(),
                onClick = { viewModel.processCommand(ChangePasswordCommand.Save(onApplied)) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 68.dp, vertical = 14.dp),
                    text = stringResource(R.string.action_apply),
                    fontWeight = FontWeight.W600,
                    fontSize = 17.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}