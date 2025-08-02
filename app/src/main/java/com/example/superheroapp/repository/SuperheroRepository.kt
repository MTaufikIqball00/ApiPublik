package com.example.superheroapp.repository

import com.example.superheroapp.data.network.ApiService
import com.example.superheroapp.model.Superhero
import com.example.superheroapp.util.Result
import javax.inject.Inject


class SuperheroRepository @Inject constructor(
    private val apiService: ApiService
){
    suspend fun getSuperhero(id: String): Result<Superhero> {
        return try {
            val response = apiService.getSuperheroDetail(id)
            val superhero = Superhero(
                id = response.id ?: "",
                name = response.name ?: "Unknown",
                fullName = response.biography?.fullName ?: "Unknown",
                imageUrl = response.image?.url ?: "",
                publisher = response.biography?.publisher ?: "Unknown",
                intelligence = "Intelligence: ${response.powerstats?.intelligence ?: "N/A"}",
                strength = "Strength: ${response.powerstats?.strength ?: "N/A"}",
                speed = "Speed: ${response.powerstats?.speed ?: "N/A"}",
                durability = "Durability: ${response.powerstats?.durability ?: "N/A"}",
                power = "Power: ${response.powerstats?.power ?: "N/A"}",
                combat = "Combat: ${response.powerstats?.combat ?: "N/A"}",
                gender = "Gender: ${response.appearance?.gender ?: "N/A"}",
                race = "Race: ${response.appearance?.race ?: "N/A"}",
                height = "Height: ${response.appearance?.height?.get(1) ?: "N/A"}",
                weight = "Weight: ${response.appearance?.weight?.get(1) ?: "N/A"}",
                occupation = "Occupation: ${response.work?.occupation ?: "N/A"}",
                base = "Base: ${response.work?.base ?: "N/A"}"
            )
            Result.Success(superhero)
        } catch (e: Exception) {
            Result.Error(e.message ?: "An error occurred")
        }
    }

}