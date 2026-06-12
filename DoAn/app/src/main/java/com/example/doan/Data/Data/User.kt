package com.example.doan.Data.Data

import com.google.gson.annotations.SerializedName

// Data class for the product
data class User(
    @SerializedName("Id_acc") val id_acc: String,
    @SerializedName("Name") val name_acc: String,
    @SerializedName("Email") val email: String,
    @SerializedName("Phone") val phone: String,
    @SerializedName("Img") val img_acc: String,
    @SerializedName("Sex") val sex: String,
    @SerializedName("Address") val address: String,
    @SerializedName("Birthday") val birthday: String
)