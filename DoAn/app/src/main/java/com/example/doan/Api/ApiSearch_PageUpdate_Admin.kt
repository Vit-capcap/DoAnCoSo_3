package com.example.doan.Api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiSearch_PageUpdate_Admin {
    private const val BASE_URL = "http://10.0.2.2/DoAn_Connect_MySQL/Product/Page_Update/"

    val retrofitSearchUpdateAdmin: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
