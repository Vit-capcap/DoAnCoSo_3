package com.example.doan.Data.Data

import com.google.gson.annotations.SerializedName

data class Bill (
    @SerializedName("Id_bill") val id_bill: String,
    @SerializedName("Day_mua") val day_mua: String,
    @SerializedName("Day_nhan") val day_nhan: String,

    @SerializedName("Id_sp") val id_sp: String,
    @SerializedName("Name_sp") val name_sp: String,
    @SerializedName("Img_sp_1") val img_sp: String,
    @SerializedName("Type_sp") val type_sp: String,
    @SerializedName("So_luong") val so_luong: Int,
    @SerializedName("Price") val price: Double,

    @SerializedName("Id_acc") val id_acc: String,
    @SerializedName("Email") val email: String,
    @SerializedName("Phone") val phone: String,
    @SerializedName("Address") val address: String,

    @SerializedName("Payment_method") val paymentMethod: String,
    @SerializedName("Price_sp") val price_bill_sp: Double,
    @SerializedName("Price_ship") val price_bill_ship: Double,
    @SerializedName("Price_total") val price_total: Double,

//    //Chức năng
    @SerializedName("Count") val count: Int,
    @SerializedName("List_Id_bill") val list_id_bill: List<String>
)