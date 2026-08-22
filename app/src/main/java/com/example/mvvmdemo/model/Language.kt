package com.example.mvvmdemo.model

import com.google.gson.annotations.SerializedName

data class Language(
    @SerializedName("_id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("code") val code: String,
    @SerializedName("icon") val icon: String
)

data class LanguageResponse(
    @SerializedName("payload") val payload: List<Language>
)
