package com.example.doan.ViewModel

//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.setValue
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.doan.Api.ApiBill
//import com.example.doan.Data.Revenue_Fun_Response.IDRevenue_Response
//import kotlinx.coroutines.launch

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.doan.Api.ApiBill
import com.example.doan.Api.ApiRevenue
import com.example.doan.Data.Revenue_Fun_Response.IDRevenue_Response
import kotlinx.coroutines.launch

class Revenue_CalculateViewModel : ViewModel() {

    var error by mutableStateOf("")

    var List_IDBILL by mutableStateOf<List<String>>(emptyList())
        private set

    var List_SOLUONG by mutableStateOf<List<Int>>(emptyList())
        private set

    var List_PRICE by mutableStateOf<List<Double>>(emptyList())
        private set

    // Gọi API Retrofit, trả về dữ liệu hóa đơn
    private suspend fun fun_search_ListIDBill_ListSoLuong_ListPrice(
        day: String,
        month: String,
        year: String,
        id_sp: String
    ): IDRevenue_Response? {
        return try {
            val response = ApiRevenue.retrofit.search_revenue_DayMonthYearIdsp(day, month, year, id_sp)

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.success) {
                    error = ""
                    body
                } else {
                    error = "Lỗi: Dữ liệu rỗng hoặc không thành công (success = false)"
                    null
                }
            } else {
                error = "Lỗi HTTP: ${response.code()} - ${response.message()}"
                null
            }

        } catch (e: Exception) {
            error = "Lỗi kết nối hoặc xử lý dữ liệu: ${e.localizedMessage}"
            null
        }
    }

    // Hàm gọi từ Composable để cập nhật dữ liệu state
    fun fun_search_revenue(day: String, month: String, year: String, id_sp: String) {
        viewModelScope.launch {
            val result = fun_search_ListIDBill_ListSoLuong_ListPrice(day, month, year, id_sp)
            result?.let {
                List_IDBILL = it.list_id_bill//suawer lịa
                List_SOLUONG = it.list_soluong_sp
                List_PRICE = it.list_price_sp
            }
        }
    }
}
