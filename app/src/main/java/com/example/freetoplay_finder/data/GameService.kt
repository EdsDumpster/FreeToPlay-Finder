package com.example.freetoplay_finder.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface GameService {

    @GET("games")
    suspend fun getAllGames(): List<Games>

    @GET("game")
    suspend fun getGameById(@Query("id") id: String): Games

    companion object {
        fun getInstance(): GameService {
            val retrofit = Retrofit
                    .Builder()
                    .baseUrl("https://www.freetogame.com/api/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()

            return retrofit.create(GameService::class.java)
        }
    }
}
