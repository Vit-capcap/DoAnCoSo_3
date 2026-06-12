package com.example.doan.Data.Data

import com.google.gson.annotations.SerializedName

data class Shopping (

    @SerializedName("Id_shopping") val id_shopping: String,
    @SerializedName("Id_sp") val id_sp: String,
    @SerializedName("Id_acc") val id_acc: String,
    @SerializedName("So_luong_shopping") val soluong_shopping: Int,
    @SerializedName("Price_shopping") val price_shopping: Double,
    @SerializedName("Day_shopping") val day_shopping: String


)