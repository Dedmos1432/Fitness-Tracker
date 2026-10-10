package ru.dedmos.fitnesstracker.presentation.mappers

import androidx.annotation.StringRes
import ru.dedmos.fitnesstracker.R
import ru.dedmos.fitnesstracker.domain.ActivityType
import ru.dedmos.fitnesstracker.domain.Male

@StringRes
fun ActivityType.titleRes(): Int = when (this) {
    ActivityType.RUN -> R.string.activity_type_run
    ActivityType.BICYCLE -> R.string.activity_type_bicycle
}

@StringRes
fun ActivityType.activeTitleRes(): Int = when (this) {
    ActivityType.RUN -> R.string.activity_type_run_active
    ActivityType.BICYCLE -> R.string.activity_type_bicycle_active
}

@StringRes
fun Male.titleRes(): Int = when (this) {
    Male.MAN -> R.string.gender_male
    Male.WOMAN -> R.string.gender_female
}
