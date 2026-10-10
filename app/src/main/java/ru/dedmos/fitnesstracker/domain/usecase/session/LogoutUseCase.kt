package ru.dedmos.fitnesstracker.domain.usecase.session

import ru.dedmos.fitnesstracker.domain.SessionRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val sessionRepository: SessionRepository
) {
    suspend operator fun invoke() = sessionRepository.logout()
}
