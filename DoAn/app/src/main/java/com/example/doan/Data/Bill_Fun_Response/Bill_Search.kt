package com.example.doan.Data.Bill_Fun_Response

import com.google.gson.annotations.SerializedName

data class Bill_Search (
    @SerializedName("success") val success: Boolean,
    @SerializedName("count") val count: Int,
    @SerializedName("list_Id_bill") val list_id_bill_search: List<String>
)
