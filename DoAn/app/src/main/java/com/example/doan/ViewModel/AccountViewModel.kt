package com.example.doan.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.doan.Api.ApiLogin
import com.example.doan.Data.Data.Login
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class AccountViewModel : ViewModel() {

    var acc by mutableStateOf<Login?>(null)
    var error by mutableStateOf("")

    // Gọi API để kiểm tra tài khoản theo Email
    suspend fun fetchAcc(email: String) {
        try {
            val response = withContext(Dispatchers.IO) {
                ApiLogin.retrofitLogin.login_acc(email)
            }

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.acc != null) {
                    acc = body.acc
                    error = ""
                } else {
                    acc = null
                    error = body?.message ?: "Không tìm thấy tài khoản"
                }
            } else {
                acc = null
                error = "Lỗi phản hồi máy chủ: ${response.code()}"
            }

        } catch (e: IOException) {
            acc = null
            error = "Không có kết nối Internet"
        } catch (e: HttpException) {
            acc = null
            error = "Lỗi HTTP: ${e.code()}"
        } catch (e: Exception) {
            acc = null
            error = "Lỗi không xác định: ${e.localizedMessage ?: "Không rõ nguyên nhân"}"
        }
    }

    suspend fun checkIfEmailExists(email: String): Boolean {
        return try {
            val response = ApiLogin.retrofitLogin.checkEmailExists(email)
            if (response.isSuccessful && response.body()?.success == true) {
                true // Email đã tồn tại
            } else {
                false // Email chưa tồn tại
            }
        } catch (e: Exception) {
            false // Xảy ra lỗi khi gọi API
        }
    }

}
