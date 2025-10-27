package org.example.kmp

val listOfGyms = listOf<Gym>(
    Gym("UpTown", place = "Cairo"),
    Gym("DownTown", place = "Alexandria"),
    Gym("MiddleTown", place = "Mansura"),
    Gym("UpperTown", place = "Qena"),
    Gym("UpDownTown", place = "Naser City")

)
data class Gym(val name: String, val place : String)