package com.plcoding.bookpedia.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable(BookWorkDtoSerializer::class)
data class BookWorkDto(
    @SerialName("description") val description: String? = null
)