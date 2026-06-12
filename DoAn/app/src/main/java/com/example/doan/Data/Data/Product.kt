package com.example.doan.Data.Data

import com.google.gson.annotations.SerializedName

// Data class for the product
data class Product(
    @SerializedName("Id_sp") val id_sp: String,
    @SerializedName("Name_sp") val name_sp: String,
    @SerializedName("Id_type") val id_type: String,
    @SerializedName("Img_sp_1") val img_sp_1: String,
    @SerializedName("Img_sp_2") val img_sp_2: String,
    @SerializedName("Img_sp_3") val img_sp_3: String,
    @SerializedName("Img_sp_4") val img_sp_4: String,
    @SerializedName("Img_sp_5") val img_sp_5: String,
    @SerializedName("Img_sp_6") val img_sp_6: String,
    @SerializedName("Price") val price: Double,
    @SerializedName("Gia_cu") val price_old: Double,
    @SerializedName("Danh_gia") val rating: Double,
    @SerializedName("So_luong") val soluong: Int,
    @SerializedName("Xuat_su") val xuat_su: String,
    @SerializedName("Thong_so_ky_thuat_sp") val thongsokythuat_sp: String,
    @SerializedName("Mo_ta_sp") val mota_sp: String
)