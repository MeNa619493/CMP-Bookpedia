package com.plcoding.bookpedia.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class BookEntity(
    @PrimaryKey(autoGenerate = false) val id: String,
    val title: String? = null,
    val description: String? = null,
    val imageUrl: String? = null,
    val languages: List<String>? = null,
    val authors: List<String>? = null,
    val firstPublishYear: String? = null,
    val ratingsAverage: Double? = null,
    val ratingsCount: Int? = null,
    val numPagesMedian: Int? = null,
    val numEditions: Int? = null,
)