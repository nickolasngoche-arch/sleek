package com.sleekapp.sleek.model

data class NaturePhoto(
    val id: String,
    val title: String,
    val location: String,
    val photographer: String,
    val imageUrl: String,
    val category: String,
    val description: String
)
