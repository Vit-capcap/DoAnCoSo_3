package com.example.doan.ViewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.doan.Api.ApiProduct
import com.example.doan.Api.ApiSearch
import com.example.doan.Api.ApiSearch_PageUpdate_Admin
import com.example.doan.Api.ApiShopping
import com.example.doan.Data.Data.Product
import com.example.doan.Data.Product_Fun_Response.Product_IDSP_Response
import com.example.doan.Data.Ressponse.ProductResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class ProductViewModel : ViewModel() {
    var product by mutableStateOf<Product?>(null)
    var error by mutableStateOf("")

    var productMap by mutableStateOf<Map<String, Product>>(emptyMap())
        private set

    suspend fun fetchProduct(id_sp: String) {
        try {
            val response = withContext(Dispatchers.IO) {
                ApiProduct.retrofitProduct.getProduct(id_sp)            }

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.product != null) {
                    val product = body.product // Giả sử đây là đối tượng kiểu Bill
                    productMap = productMap.toMutableMap().apply {
                        put(id_sp, body.product!!) // key là id_bill, value là Bill
                    }
                    error = ""
                } else {
                    error = "Không tìm thấy hóa đơn"
                }
            } else {
                productMap = emptyMap()
                error = "Phản hồi không hợp lệ: ${response.code()}"
            }

        } catch (e: IOException) {
            productMap = emptyMap()
            error = "Không có kết nối Internet"
        } catch (e: HttpException) {
            productMap = emptyMap()
            error = "Lỗi HTTP: ${e.code()}"
        } catch (e: Exception) {
            productMap = emptyMap()
            error = "Lỗi không xác định: ${e.localizedMessage}"
        }
    }

    //Lấy ra danh sách sản pẩm khi nhập search

    var List_IDSP_HOMEPAGE by mutableStateOf<List<String>>(emptyList())
        private set

//    private suspend fun fun_search_sp_homepage(search: String): Product_IDSP_Response? {
//        return try {
//            val response = ApiProduct.retrofitProduct.list_all_idsp(search)
//            if (response.isSuccessful) {
//                val body = response.body()
//                if (body != null && body.success) {
//                    error = "" // Xóa lỗi cũ nếu có
//                    body
//                } else {
//                    error = "Lỗi: Dữ liệu rỗng hoặc không thành công (success = false)"
//                    null
//                }
//            } else {
//                error = "Lỗi HTTP: ${response.code()} - ${response.message()}"
//                null
//            }
//
//        } catch (e: Exception) {
//            error = "Lỗi kết nối hoặc xử lý dữ liệu: ${e.localizedMessage}"
//            null
//        }
//    }
//    fun list_search_idsp_homepage(search: String) {
//        viewModelScope.launch {
//            val result = fun_search_sp_homepage(search)
//            result?.let {
//                List_IDSP_HOMEPAGE = it.list_all_idsp
//            }
//        }
//    }


//    var List_IDSP_SEARCHPAGE by mutableStateOf<List<String>>(emptyList())
//        private set

    var LIST_IDSP by mutableStateOf<List<String>>(emptyList())
        private set

    suspend fun fun_Search_Product(search: String, name_sp: String, id_sp: String, min_price: String, max_price: String)
    : ProductResponse? {
        return try {
            val response = ApiProduct.retrofitProduct.search_product(search, name_sp, id_sp, min_price, max_price)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.success) {
                    error = "" // Xóa lỗi cũ nếu có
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
    fun fun_SearchProduct(search: String, name_sp: String, id_sp: String, min_price: String, max_price: String) {
        viewModelScope.launch {
            val result = fun_Search_Product(search, name_sp, id_sp, min_price, max_price)
            result?.let {
                LIST_IDSP = it.list_id_sp
            }
        }
    }

    //Search Update Andmin
    var List_IDSP_UPDATEPAGE_ADMIN by mutableStateOf<List<String>>(emptyList())
        private set
    var error_UPDATEPAGE_ADMIN by mutableStateOf("")

    private suspend fun fun_search_sp_updatepage_admin(search: String): Product_IDSP_Response? {
        return try {
            val response = ApiSearch_PageUpdate_Admin.retrofitSearchUpdateAdmin.search_update_admin(search)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.success) {
                    if (body.list_all_idsp.isNullOrEmpty()) {
                        error_UPDATEPAGE_ADMIN = "Không tìm thấy sản phẩm phù hợp"
                        null
                    } else {
                        error_UPDATEPAGE_ADMIN = ""
                        body
                    }
                } else {
                    error_UPDATEPAGE_ADMIN = "không tìm thấy sản phẩm"
                    null
                }
            } else {
                error_UPDATEPAGE_ADMIN = "không tìm thấy sản phẩm"
                null
            }
        } catch (e: Exception) { null }
    }
    fun list_search_idsp_updatepage_admin(search: String) {
        viewModelScope.launch {
            val result = fun_search_sp_updatepage_admin(search)
            result?.let {
                List_IDSP_UPDATEPAGE_ADMIN = it.list_all_idsp
            }
        }
    }

    var error_DELETE_ADMIN by mutableStateOf("")

    fun fun_delete_product(id_sp: String, onResult: (Boolean) -> Unit){
        viewModelScope.launch {
            try {
                val response = ApiSearch_PageUpdate_Admin.retrofitSearchUpdateAdmin.delete_product(id_sp)
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.success == true) {
                        productMap = productMap.toMutableMap().apply {
                            remove(id_sp)
                        }
                        onResult(true)
                    } else {
                        error_DELETE_ADMIN = "Lỗi: ${body?.message ?: "Không rõ"}"
                        onResult(false)
                    }
                } else {
                    error_DELETE_ADMIN = "Lỗi HTTP: ${response.code()}"
                    onResult(false)
                }
            } catch (e: Exception) {
                error_DELETE_ADMIN = "Lỗi Exception: ${e.localizedMessage}"
                onResult(false)
            }
        }
    }


}
