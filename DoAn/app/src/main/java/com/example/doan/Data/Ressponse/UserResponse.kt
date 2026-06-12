package com.example.doan.Data.Ressponse

import com.example.doan.Data.Data.User

data class UserResponse(
    val success: Boolean,
    val message: String,
    val user: User?
)
