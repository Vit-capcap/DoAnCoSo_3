package com.example.doan.Data.TypeProduct_IDTYPE_Response

import com.google.gson.annotations.SerializedName

data class TypeProduct_IDTYPE_Response (
    @SerializedName("success") val success: Boolean,
    @SerializedName("List_IDTYPE") val list_id_type: List<String>
)
