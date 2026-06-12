package com.example.doan.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.doan.Api.ApiUser
import com.example.doan.Data.Data.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class UserViewModel : ViewModel() {
    var user by mutableStateOf<User?>(null)
    var error by mutableStateOf("")

    suspend fun fetchUser(id_acc: String) {
        try {
            val response = withContext(Dispatchers.IO) {
                ApiUser.retrofitUser.getUser(id_acc)
            }

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.user != null) {
                    user = body.user
                    error = ""
                } else {
                    user = null
                    error = "Không tìm thấy sản phẩm"
                }
            } else {
                user = null
                error = "Phản hồi không hợp lệ: ${response.code()}"
            }

        } catch (e: IOException) {
            user = null
            error = "Không có kết nối Internet"
        } catch (e: HttpException) {
            user = null
            error = "Lỗi HTTP: ${e.code()}"
        } catch (e: Exception) {
            user = null
            error = "Lỗi không xác định: ${e.localizedMessage}"
        }
    }
}
