package com.example.doan.Data.Product_Fun_Response

import com.google.gson.annotations.SerializedName

data class Product_IDSP_Response (
    @SerializedName("success") val success: Boolean,
    @SerializedName("count") val count: Int,
    @SerializedName("list_all_id_sp") val list_all_idsp: List<String>,
    @SerializedName("list_idsp_PAGEHOME") val list_idsp_PAGEHOME: List<String>
)


