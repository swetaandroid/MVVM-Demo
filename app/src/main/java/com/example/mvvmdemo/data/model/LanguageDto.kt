package com.example.mvvmdemo.data.model

import com.example.mvvmdemo.domain.model.Language
import com.google.gson.annotations.SerializedName

data class LanguageDto(
    @SerializedName("_id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("code") val code: String,
    @SerializedName("icon") val icon: String
)

data class LanguageResponse(
    @SerializedName("payload") val payload: List<LanguageDto>
)

fun LanguageDto.toDomain(): Language {
    return Language(id, title, code, icon)
}
