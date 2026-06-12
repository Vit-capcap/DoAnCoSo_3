package com.example.doan.Data.Data

import com.google.gson.annotations.SerializedName

data class Login (
    @SerializedName("Id_acc") val id_acc: String,
    @SerializedName("Email") val email: String,
    @SerializedName("Password") val password: String
)
