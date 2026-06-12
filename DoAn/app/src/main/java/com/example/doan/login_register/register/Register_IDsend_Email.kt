package com.example.doan.login_register.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.doan.Data.Data.Login
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

class Register_IDsend_Email {

    //Gửi mã cho email
    fun sendVerificationCode(email: String, id_email: String, callback: (Boolean, String) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val postData = "email=" + URLEncoder.encode(email, "UTF-8") +
                               "&id_email=" + URLEncoder.encode(id_email, "UTF-8")

                val url = URL("http://10.0.2.2/LapTrinhDiDong_CuoiKy/BackEnd_User/Email/Send_Email.php")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.doOutput = true
                conn.outputStream.use {
                    it.write(postData.toByteArray())
                }

                val response = conn.inputStream.bufferedReader().use { it.readText() }

                withContext(Dispatchers.Main) {
                    try {
                        val json = JSONObject(response)
                        val success = json.getBoolean("success")
                        val message = json.getString("message")

                        if (success) {
                            val code = json.optString("code", "")
                            callback(true, "Thành công: $message\nMã xác thực: $code")
                        } else {
                            callback(false, "Thất bại: $message")
                        }

                    } catch (e: Exception) {
                        callback(false, "Lỗi phân tích phản hồi JSON: ${e.message}")
                    }
                }

            } catch (e: Exception) {
                callback(false, "Lỗi gửi mã: ${e.message}")

                withContext(Dispatchers.Main) {
                    callback(false, "Lỗi gửi mã: ${e.message}")
                }
            }
        }
    }
}