package com.example.doan.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.doan.Api.ApiBill
import com.example.doan.Api.ApiRevenue
import com.example.doan.Data.Data.Revenue
import com.example.doan.Data.Revenue_Fun_Response.IDRevenue_Response
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class RevenueViewModel : ViewModel() {

    var listIdRevenue by mutableStateOf<List<String>>(emptyList())
        private set

    // Dùng Map để lưu Revenue theo từng id_sp
    var revenueMap by mutableStateOf<Map<String, Revenue>>(emptyMap())
        private set

    var error by mutableStateOf("")

    // Lấy dữ liệu revenue theo id_sp
    suspend fun fetchRevenue(idSp: String) {
        try {
            val response = withContext(Dispatchers.IO) { ApiRevenue.retrofit.show_revenue(idSp) }

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.revenue != null) {
                    revenueMap = revenueMap.toMutableMap().apply {
                        put(idSp, body.revenue!!)
                    }
                    error = ""
                } else {
                    error = "Không tìm thấy sản phẩm $idSp"
                }
            } else {
                error = "Phản hồi lỗi: ${response.code()}"
            }
        } catch (e: IOException) {
            error = "Lỗi kết nối mạng"
        } catch (e: HttpException) {
            error = "Lỗi HTTP: ${e.code()}"
        } catch (e: Exception) {
            error = "Lỗi không xác định: ${e.localizedMessage}"
        }
    }

    // Gọi API lấy danh sách ID sản phẩm trong bảng Revenue
    //list_all_idsp_in_bill
    private suspend fun searchListIdRevenue(): List<String>? {
        return try {
            val response = ApiRevenue.retrofit.search_list_id_revenue()
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.list_id_sprevenue
            } else null
        } catch (e: Exception) {
            null
        }
    }
    // Hàm gọi từ UI để cập nhật listIdRevenue
    fun loadListIdRevenue() {
        viewModelScope.launch {
            val result = searchListIdRevenue()
            if (result != null) {
                listIdRevenue = result
            }
        }
    }


//    var List_IDSP by mutableStateOf<List<String>>(emptyList())
//        private set
//
//    var List_SOLUONG by mutableStateOf<List<Int>>(emptyList())
//        private set
//
//    var List_PRICE by mutableStateOf<List<Double>>(emptyList())
//        private set
//
//    private suspend fun fun_search_ListIDBill_ListSoLuong_ListPrice(
//        day: String,
//        month: String,
//        year: String,
//        id_sp: String
//    ): IDRevenue_Response? {
//        return try {
//            val response = ApiBill.retrofit.search_revenue_DayMonthYearIdsp(day, month, year, id_sp)
//            if (response.isSuccessful && response.body()?.success == true) {
//                response.body()
//            } else null
//        } catch (e: Exception) {
//            null
//        }
//    }
//    fun fun_search_revenue(day: String, month: String, year: String, id_sp: String){
//        viewModelScope.launch {
//            val result = fun_search_ListIDBill_ListSoLuong_ListPrice(day, month, year, id_sp)
//            result?.let {
//                List_IDSP = it.list_id_sp
//                List_SOLUONG = it.list_soluong_sp
//                List_PRICE = it.list_price_sp
//            }
//        }
//
//    }

//    var List_IDSP by mutableStateOf<List<String>>(emptyList())
//        private set
//
//    var List_SOLUONG by mutableStateOf<List<Int>>(emptyList())
//        private set
//
//    var List_PRICE by mutableStateOf<List<Double>>(emptyList())
//        private set
//
//    // Gọi API Retrofit, trả về dữ liệu hóa đơn
//    private suspend fun fun_search_ListIDBill_ListSoLuong_ListPrice(
//        day: String,
//        month: String,
//        year: String,
//        id_sp: String
//    ): IDRevenue_Response? {
//        return try {
//            val response = ApiBill.retrofit.search_revenue_DayMonthYearIdsp(day, month, year, id_sp)
//
//            error =" Lỗi thường gặp: response.body() null, hoặc response không thành công (isSuccessful = false)"
//
//            if (response.isSuccessful && response.body()?.success == true) {
//                response.body()
//            } else null
//        } catch (e: Exception) {
//            error = " Lỗi thường gặp: Mất kết nối internet, sai URL, lỗi JSON -> return null"
//            null
//        }
//    }
//
//    // Gọi hàm từ Composable: cập nhật 3 biến state
//    fun fun_search_revenue(day: String, month: String, year: String, id_sp: String){
//        viewModelScope.launch {
//            val result = fun_search_ListIDBill_ListSoLuong_ListPrice(day, month, year, id_sp)
//            result?.let {
//                List_IDSP = it.list_id_sp
//                List_SOLUONG = it.list_soluong_sp
//                List_PRICE = it.list_price_sp
//            }
//        }
//    }


}
