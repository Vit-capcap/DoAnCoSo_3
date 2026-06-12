package com.example.doan.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.doan.Api.ApiShopping
import com.example.doan.Api.ApiTypeProduct
import com.example.doan.Data.Data.Shopping
import com.example.doan.Data.Data.TypeProduct
import com.example.doan.Data.TypeProduct_IDTYPE_Response.TypeProduct_IDTYPE_Response
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class TypeProductViewModel : ViewModel(){
    //Định nghĩa ALl ID_type
    var List_IDTYPE by mutableStateOf<List<String>>(emptyList())
        private set

    //errorMessage
    var errorMessage by mutableStateOf("")

    //Hiển thị All danh sách ID_type
    private suspend fun fun_list_id_type(): TypeProduct_IDTYPE_Response? {
        return try {
            val response = ApiTypeProduct.retrofitTypeProduct.list_id_type()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.success) { body } else { null }
            } else { null }
        } catch (e: Exception) { null }
    }
    fun list_id_type() {
        viewModelScope.launch {
            val result = fun_list_id_type()
            result?.let {
                List_IDTYPE = it.list_id_type
            }
        }
    }

    //Định nghĩa MapType
    var typeMap by mutableStateOf<Map<String, TypeProduct>>(emptyMap())
        private set
    //Show Name_type enter Id_type
    suspend fun fun_show_type(id_type: String) {
        try {
            val response = withContext(Dispatchers.IO) {
                ApiTypeProduct.retrofitTypeProduct.show_name_type(id_type)
            }

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.type != null) {
                    typeMap = typeMap.toMutableMap().apply {
                        put(id_type, body.type!!)
                    }
                }
            }
        } catch (e: IOException) {
            errorMessage = "Lỗi kết nối mạng ${e.localizedMessage ?: "Không rõ lỗi"}"
        } catch (e: HttpException) {
            errorMessage = "Lỗi HTTP: ${e.code()}"
        } catch (e: Exception) {
            errorMessage = "Lỗi không xác định: ${e.localizedMessage ?: "Không rõ lỗi"}"
        }
    }
}