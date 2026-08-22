package ru.dedmos.fitnesstracker.domain

data class Settings(

    val gps : Boolean
){

    companion object{


        const val GPS_ENABLED = false
    }
}