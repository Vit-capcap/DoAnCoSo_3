package com.example.doan.Data.Ressponse

import com.example.doan.Data.Data.Product
import com.google.gson.annotations.SerializedName

data class ProductResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("list_id_sp") val list_id_sp: List<String>,
    @SerializedName("product") val product: Product?
)
