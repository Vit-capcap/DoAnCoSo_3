package com.example.doan.Data.Ressponse

import com.example.doan.Data.Data.Product
import com.example.doan.Data.Data.Shopping
import com.google.gson.annotations.SerializedName

data class ShoppingResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("list_id_shopping") val list_id_shopping: List<String>,
    @SerializedName("shopping") val shopping: Shopping?
)