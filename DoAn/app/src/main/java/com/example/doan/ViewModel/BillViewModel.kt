package com.example.doan.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.doan.Api.ApiBill
//import com.example.doan.Api.ApiBill.retrofit
import com.example.doan.Api.ApiRevenue
//import com.example.doan.Api.ApiUser
import com.example.doan.Data.Data.Bill
import com.example.doan.Data.Data.Revenue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class BillViewModel : ViewModel(){

    var bill by mutableStateOf<Bill?>(null)
    var error by mutableStateOf("")
    var listIdBill by mutableStateOf<List<String>>(emptyList())
        private set

    var LIST_BILL by mutableStateOf<List<String>>(emptyList())
        private set


   //Truyền danh sách Id_bill đã tìm được
    //Dùng cho User danh sách tất cả
    suspend fun fun_list_id_bill(id_acc: String, id_bill: String, search: String): List<String>? {
        return try {
            val response = ApiBill.retrofitBill.search_bill(id_acc, id_bill, search)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.list_id_bill
            } else { null }
        } catch (e: Exception) { null }
    }
    //In ra danh dách các _id_bill đã tìm được
    fun fun_listidbill(id_acc: String, id_bill: String, name_sp: String) {
        viewModelScope.launch {
            val result = fun_list_id_bill(id_acc, id_bill, name_sp)
            if (result != null) {
                LIST_BILL = result
            }
        }
    }

//    var billMapUser_Bill by mutableStateOf<Map<String, Bill>>(emptyMap())
//        private set
//    //Hiển thị toàn bộ dữ liệu dựa vào Id_bill và Id_acc đã truyền
//    suspend fun fun_databill_idbill_iduser(id_acc: String, id_bill: String) {
//        try {
//            val response = withContext(Dispatchers.IO) {
//                retrofit.databill_idbill_iduser(id_acc, id_bill)
//            }
//
//            if (response.isSuccessful) {
//                val body = response.body()
//                if (body?.success == true && body.billMapUser_Bill != null) {
//                    bill = body.bill
//                    error = ""
//                } else {
//                    bill = null
//                    error = "Không tìm thấy sản phẩm"
//                }
//            } else {
//                bill = null
//                error = "Phản hồi không hợp lệ: ${response.code()}"
//            }
//
//        } catch (e: IOException) {
//            bill = null
//            error = "Không có kết nối Internet"
//        } catch (e: HttpException) {
//            bill = null
//            error = "Lỗi HTTP: ${e.code()}"
//        } catch (e: Exception) {
//            bill = null
//            error = "Lỗi không xác định: ${e.localizedMessage}"
//        }
//    }
    //Dùng cho User
    var billMapUser_Bill by mutableStateOf<Map<String, Bill>>(emptyMap())
        private set
    suspend fun fun_databill_idbill_iduser(id_acc: String, id_bill: String) {
        try {
            val response = withContext(Dispatchers.IO) {
                ApiBill.retrofitBill.databill_idbill_iduser(id_acc, id_bill)
            }
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.bill != null) {
                    val bill = body.bill // Giả sử đây là đối tượng kiểu Bill
                    billMapUser_Bill = billMapUser_Bill.toMutableMap().apply {
                        put(id_bill, bill) // key là id_bill, value là Bill
                    }
                    error = ""
                } else {
                    error = "Không tìm thấy hóa đơn"
                }
            } else {
                billMapUser_Bill = emptyMap()
                error = "Phản hồi không hợp lệ: ${response.code()}"
            }

        } catch (e: IOException) {
            billMapUser_Bill = emptyMap()
            error = "Không có kết nối Internet"
        } catch (e: HttpException) {
            billMapUser_Bill = emptyMap()
            error = "Lỗi HTTP: ${e.code()}"
        } catch (e: Exception) {
            billMapUser_Bill = emptyMap()
            error = "Lỗi không xác định: ${e.localizedMessage}"
        }
    }


    var listIdBillSearch by mutableStateOf<List<String>>(emptyList())
        private set
    //Tìm kiếm Id_bill dựa vào thông tin người dừng nhập (Search)
    suspend fun fun_search(id_acc: String, search: String): List<String>? {
        return try {
            val response = ApiBill.retrofitBill.search_data_bill(id_acc, search)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.list_id_bill_search
            } else { null }
        } catch (e: Exception) { null }
    }
    fun search(id_acc: String, search: String) {
        viewModelScope.launch {
            val result_search = fun_search(id_acc, search)
            if (result_search != null) { listIdBillSearch = result_search }
        }
    }


    // Dùng Map để lưu Revenue theo từng id_sp
    var billMap by mutableStateOf<Map<String, Bill>>(emptyMap())
        private set

    suspend fun fetchBill(id_bill: String) {
        try {
            val response = withContext(Dispatchers.IO) {
                ApiBill.retrofitBill.getBill(id_bill)
            }
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.bill != null) {
                    billMap = billMap.toMutableMap().apply {
                        put(id_bill, body.bill!!)
                    }
                    error = ""
                } else {
                    error = "Không tìm thấy sản phẩm $id_bill"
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

    var list_allidbill by mutableStateOf<List<String>>(emptyList())

    // Gọi API lấy danh sách ID_Bill trong bảng Bill
    private suspend fun list_allidbill(): List<String>? {
        return try {
            val response = ApiBill.retrofitBill.list_all_idbill()
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.list_all_id_bill
            } else null
        } catch (e: Exception) {
            null
        }
    }
    fun listidallbill() {
        viewModelScope.launch {
            val result = list_allidbill()
            if (result != null) {
                list_allidbill = result
            }
        }
    }

    //
    //Lấy ra danh sách tất cả ID_SP  trong BIll Admin sử dụn
    var list_all_idsp_in_bill by mutableStateOf<List<String>>(emptyList())
    private suspend fun fun_list_all_idsp_in_bill(): List<String>? {
        return try {
            val response = ApiBill.retrofitBill.list_all_idbill()
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.list_all_idsp_in_bill
            } else null
        } catch (e: Exception) {
            null
        }
    }
    fun list_all_idsp_in_bill() {
        viewModelScope.launch {
            val result = fun_list_all_idsp_in_bill()
            if (result != null) {
                list_all_idsp_in_bill = result
            }
        }
    }
}