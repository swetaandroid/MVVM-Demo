package com.example.mvvmdemo.data.model

import com.example.mvvmdemo.domain.model.Vehicle
import com.google.gson.annotations.SerializedName

data class VehicleDto(
    @SerializedName("makerID") val makerID: String,
    @SerializedName("status") val status: String,
    @SerializedName("modelID") val modelID: String,
    @SerializedName("title") val title: String,
    @SerializedName("icon") val icon: String
)

data class VehicleResponse(
    @SerializedName("payload") val payload: List<VehicleDto>
)

fun VehicleDto.toDomain(): Vehicle {
    return Vehicle(makerID, status, modelID, title, icon)
}
