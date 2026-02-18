package com.erick.dragonz.data.local

import com.erick.dragonz.data.model.Character
import com.erick.dragonz.data.model.DragonBallResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class DragonBallApi(private val client: HttpClient) {
    private val baseUrl = "https://dragonball-api.com/api"

    suspend fun getCharacters(page: Int = 1, limit: Int = 10): DragonBallResponse<Character> {
        return client.get("$baseUrl/characters") {
            parameter("page", page)
            parameter("limit", limit)
        }.body()
    }

    suspend fun getCharacterById(id: Int): Character {
        return client.get("$baseUrl/characters/$id").body()
    }

}