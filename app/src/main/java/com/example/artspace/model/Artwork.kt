package com.example.artspace.model

/**
 * Data class représentant une œuvre d'art
 * @param title Le titre de l'œuvre
 * @param artist Le nom de l'artiste
 * @param year L'année de création
 * @param imageRes La ressource de l'image (R.drawable.xxx)
 */
data class Artwork(
    val title: String,
    val artist: String,
    val year: String,
    val imageRes: Int
)