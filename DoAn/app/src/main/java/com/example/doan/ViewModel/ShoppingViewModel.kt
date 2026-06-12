package com.example.doan.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.doan.Api.ApiShopping
import com.example.doan.Data.Data.Shopping
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class ShoppingViewModel : ViewModel() {

    // Lưu danh sách các đơn hàng theo id_shopping
    var shoppingMap by mutableStateOf<Map<String, Shopping>>(emptyMap())
        private set

    var error by mutableStateOf("")

    // Gọi API để lấy chi tiết 1 đơn hàng
    suspend fun fetchShopping(id_acc: String, id_shopping: String) {
        try {
            val response = withContext(Dispatchers.IO) {
                ApiShopping.retrofitShopping.getShopping(id_acc, id_shopping)
            }

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.shopping != null) {
                    shoppingMap = shoppingMap.toMutableMap().apply {
                        put(id_shopping, body.shopping!!)
                    }
                    error = ""
                } else {
                    error = "Không tìm thấy đơn hàng với ID: $id_shopping"
                }
            } else {
                error = "Phản hồi lỗi: ${response.code()}"
            }

        } catch (e: IOException) {
            error = "Lỗi kết nối mạng"
        } catch (e: HttpException) {
            error = "Lỗi HTTP: ${e.code()}"
        } catch (e: Exception) {
            error = "Lỗi không xác định: ${e.localizedMessage ?: "Không rõ lỗi"}"
        }
    }

    // Gọi API để xóa đơn hàng
    fun fun_delete_idshopping(id_shopping: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                val response = ApiShopping.retrofitShopping.delete_IDShopping(id_shopping)
                if (response.isSuccessful) {
                    shoppingMap = shoppingMap.toMutableMap().apply {
                        remove(id_shopping)
                    }
                    onResult(true)
                } else {
                    onResult(false)
                }
            } catch (e: Exception) {
                onResult(false)
            }
        }
    }

    // Danh sách ID đơn hàng
    var LIST_ID_SHOPPING by mutableStateOf<List<String>>(emptyList())
        private set

    private suspend fun fun_list_id_shopping(id_acc: String, id_shopping: String): List<String>? {
        return try {
            val response = ApiShopping.retrofitShopping.getShopping(id_acc, id_shopping)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.list_id_shopping
            } else null
        } catch (e: Exception) {
            null
        }
    }
    fun fun_listidshopping(id_acc: String, id_shopping: String) {
        viewModelScope.launch {
            val result = fun_list_id_shopping(id_acc, id_shopping)
            if (result != null) {
                LIST_ID_SHOPPING = result
            }
        }
    }
}
