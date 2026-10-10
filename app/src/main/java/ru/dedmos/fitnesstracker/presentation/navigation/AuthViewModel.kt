package ru.dedmos.fitnesstracker.presentation.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.data.DataStoreManager
import ru.dedmos.fitnesstracker.domain.UseCases.LogoutUseCase
import javax.inject.Inject


@HiltViewModel
class AuthViewModel @Inject constructor(
    dataStoreManager: DataStoreManager
) : ViewModel() {



    val login = dataStoreManager.login
        .map {
            it ?: ""
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ""
        )
}