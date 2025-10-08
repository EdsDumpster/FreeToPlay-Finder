package com.example.freetoplay_finder.data

import retrofit2.http.GET
import retrofit2.http.Query

interface GameService {

    @GET("games")
    suspend fun getAllGames(): List<Games>

    @GET("game")
    suspend fun getGameById(@Query("id") id: String): Games
}