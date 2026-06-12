package com.example.doan.Data.Ressponse

import com.example.doan.Data.Data.Bill
import com.example.doan.Data.Data.Product
import com.google.gson.annotations.SerializedName

data class BillResponse (
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("list_id_bill") val list_id_bill: List<String>,
    @SerializedName("bill") val bill: Bill?
)