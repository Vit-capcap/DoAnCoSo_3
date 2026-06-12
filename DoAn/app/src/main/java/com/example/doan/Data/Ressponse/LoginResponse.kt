package com.example.doan.Data.Ressponse

import com.example.doan.Data.Data.Login

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val acc: Login?
)
