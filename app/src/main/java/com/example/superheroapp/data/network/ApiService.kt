package com.example.superheroapp.data.network

import com.example.superheroapp.data.dao.SuperheroResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("api/d2d733ae959b6ae017a75570f637e593/{id}")
    suspend fun getSuperheroDetail(@Path("id") id: String): SuperheroResponse
}