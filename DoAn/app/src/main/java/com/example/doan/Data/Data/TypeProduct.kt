package com.example.doan.Data.Data

import com.google.gson.annotations.SerializedName

// Data class for the product
data class TypeProduct(
    @SerializedName("Id_type") val id_type: String,
    @SerializedName("Name_type") val name_type: String,
)