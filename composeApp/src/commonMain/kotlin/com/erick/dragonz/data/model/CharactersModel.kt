package com.erick.dragonz.data.model

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable


@OptIn(ExperimentalSerializationApi::class)
@Serializable
@kotlinx.serialization.json.JsonIgnoreUnknownKeys
data class Character(
    val id: Int,
    val name: String,
    val ki: String,
    val maxKi: String,
    val race: String,
    val gender: String,
    val description: String,
    val image: String,
    val affiliation: String,
    val originPlanet: Planet? = null,
    val transformations: List<Transformation> = emptyList()
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@kotlinx.serialization.json.JsonIgnoreUnknownKeys
data class Planet(
    val id: Int,
    val name: String,
    val isDestroyed: Boolean,
    val description: String,
    val image: String,
    val characters: List<Character> = emptyList()
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@kotlinx.serialization.json.JsonIgnoreUnknownKeys
data class Transformation(
    val id: Int,
    val name: String,
    val image: String,
    val ki: String
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@kotlinx.serialization.json.JsonIgnoreUnknownKeys
data class DragonBallResponse<T>(
    val items: List<T>,
    val meta: PaginationMeta,
    val links: PaginationLinks
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@kotlinx.serialization.json.JsonIgnoreUnknownKeys
data class PaginationMeta(
    val totalItems: Int,
    val itemCount: Int,
    val itemsPerPage: Int,
    val totalPages: Int,
    val currentPage: Int
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@kotlinx.serialization.json.JsonIgnoreUnknownKeys
data class PaginationLinks(
    val first: String,
    val previous: String,
    val next: String,
    val last: String
)