package ru.dedmos.fitnesstracker.data

import androidx.room.TypeConverter

class Converter {


    @TypeConverter
    fun fromString(comments: List<String>): String{
        return comments.joinToString("|||")

    }

    @TypeConverter
    fun toList(comments: String): List<String>{
        if(comments.isBlank()){
            return  listOf()
        }
        else{
            return  comments.split("|||")
        }
    }
}