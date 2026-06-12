package com.example.doan.Data.Shopping_Fun_Response

import com.google.gson.annotations.SerializedName

data class Shopping_ListID_Response (
    @SerializedName("success") val success: Boolean,
    @SerializedName("count") val count: Int,
    @SerializedName("list_Id_shopping") val list_idshopping: List<String>
)
