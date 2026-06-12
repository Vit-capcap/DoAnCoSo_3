package com.example.doan.Data.Revenue_Fun_Response

import com.google.gson.annotations.SerializedName

data class IDRevenue_Response (
    @SerializedName("success") val success: Boolean,
    @SerializedName("count") val count: Int,
    @SerializedName("list_id_sprevenue") val list_id_sprevenue: List<String>,

    @SerializedName("Id_list") val list_id_bill:  List<String>,
    @SerializedName("Soluong_list") val list_soluong_sp: List<Int>,
    @SerializedName("PriceSp_list") val list_price_sp: List<Double>
)