package com.example.doan.Data.Bill_Fun_Response

import com.google.gson.annotations.SerializedName

data class Bill_ListResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("count") val count: Int,
    @SerializedName("list_Id_bill") val list_id_bill: List<String>,
    @SerializedName("list_all_idbill") val list_all_id_bill: List<String>,
    @SerializedName("list_all_idsp_in_bill") val list_all_idsp_in_bill: List<String>
)
