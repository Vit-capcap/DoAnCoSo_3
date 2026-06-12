package com.example.doan.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.doan.Api.ApiRegister
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {
    var isLoading by mutableStateOf(false)
    var message by mutableStateOf("")

    fun register(
        id_acc: String, email: String, name: String, phone: String, sex: String, day: String
        , add: String, imgString: String,
        nav: NavController) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = ApiRegister.retrofitRegister.register_information(id_acc, email, name, phone, sex, day, add, imgString)
                if (response.isSuccessful) {
                    message = response.body()?.toString() ?: "Không có phản hồi"
                    if (message.contains("thành công", ignoreCase = true)) {
                        nav.navigate("login_screen")
                    }
                } else {
                    message = "Lỗi mạng: ${response.code()}"
                }
            } catch (e: Exception) {
                message = "Lỗi: ${e.localizedMessage}"
            }
            isLoading = false
        }
    }
}
