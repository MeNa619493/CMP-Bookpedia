package com.plcoding.bookpedia.domain

data class Book(
    val id: String,
    val title: String? = null,
    val imageUrl: String? = null,
    val authors: List<String>? = null,
    val description: String? = null,
    val languages: List<String>? = null,
    val firstPublishYear: String? = null,
    val averageRating: Double? = null,
    val ratingCount: Int? = null,
    val numPages: Int? = null,
    val numEditions: Int? = null,
)
