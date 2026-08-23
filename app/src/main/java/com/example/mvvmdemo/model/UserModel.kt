package com.example.mvvmdemo.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


// Language List
data class Language(
    @SerializedName("_id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("code") val code: String,
    @SerializedName("icon") val icon: String
)

data class LanguageResponse(
    @SerializedName("payload") val payload: List<Language>
)


// Vehicle List
data class Vehicle(
    @SerializedName("makerID") val makerID: String,
    @SerializedName("status") val status: String,
    @SerializedName("modelID") val modelID: String,
    @SerializedName("title") val title: String,
    @SerializedName("icon") val icon: String
)

data class VehicleResponse(
    @SerializedName("payload") val payload: List<Vehicle>
)
