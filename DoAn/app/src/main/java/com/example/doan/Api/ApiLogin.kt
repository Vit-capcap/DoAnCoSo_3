package com.example.doan.Api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiLogin {
    private const val BASE_URL = "http://10.0.2.2/LapTrinhDiDong_CuoiKy/BackEnd_User/Login_Register/Login/" // Thay bằng IP hoặc domain thật

    val retrofitLogin: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
