package com.example.doan.Data.Data

import com.google.gson.annotations.SerializedName

data class Revenue (
    @SerializedName("Stt") val stt_revenue: Int,
    @SerializedName("Id_sp") val id_sp: String,
    @SerializedName("So_luong_ban") val so_luong_ban: Int,
    @SerializedName("So_luong_con") val so_luong_con: Int,
    @SerializedName("Price_ship") val price_ship: Double,
    @SerializedName("Price_sp") val price_sp: Double,
    @SerializedName("Price_total") val price_total: Double
)