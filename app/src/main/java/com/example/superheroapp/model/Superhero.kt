package com.example.superheroapp.model

data class Superhero(
    val id: String,
    val name: String,
    val fullName: String,
    val imageUrl: String,
    val publisher: String,

    // Powerstats
    val intelligence: String,
    val strength: String,
    val speed: String,
    val durability: String,
    val power: String,
    val combat: String,

    // Appearance
    val gender: String,
    val race: String,
    val height: String,
    val weight: String,

    // Work
    val occupation: String,
    val base: String
)
