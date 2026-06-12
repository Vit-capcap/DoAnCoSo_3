package com.example.doan.login_register.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.doan.Api.ApiRegister
import kotlinx.coroutines.*

@Composable
fun Enter_ID_Email_Screen(

    email: String,
    password: String,
    id_acc: String,
    id_email: String,
    navController: NavController

) {

    var id_email_enter by remember { mutableStateOf("") }
    //Trạng thái lỗi
    var isError by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    //Trạng thái xác nhận
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color( 0xFFDDF5FA), Color(0xFF0052D4), Color(0xFFDDF5FA)) // từ trên xuống dưới
                )
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            modifier = Modifier
                .padding(20.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(Color(0xD2FFFFFF))
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = id_email_enter,
                onValueChange = { id_email_enter = it },
                label = { Text("Nhập mã xác thực") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(15.dp), // Bo góc
                // 🎨 Thiết lập màu sắc các thành phần
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF0066FF), // Viền khi có focus
                    unfocusedBorderColor = Color.White,           // Viền khi không focus
                    focusedLabelColor = Color(0xFF0066FF),  // Màu nhãn khi có focus (Label: "Email")
                    cursorColor = Color(0xFF0066FF),       // Màu con trỏ nhập
                    focusedTextColor = Color.Black,              // Màu chữ khi có focus
                    unfocusedTextColor = Color.Black,            // Màu chữ khi không focus
                    focusedContainerColor = Color.White,         // Màu nền khi focus
                    unfocusedContainerColor = Color.White        // Màu nền khi không focus
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
            )
            if (isError) {
                Text(
                    text = error,
                    fontSize = 14.sp,
                    color = Color.Red,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if(id_email_enter.isEmpty()){
                        isError = true
                        error = "hãy nhập mã xác thực"
                    }else if (id_email == id_email_enter) {
                        isLoading = true
                        isError = false
                        CoroutineScope(Dispatchers.IO).launch {
                            try {
                                val response = ApiRegister.retrofitRegister.register_acc(
                                    email = email,
                                    password = password,
                                    id_acc = id_acc
                                )
                                withContext(Dispatchers.Main) {
                                    isLoading = false
                                    if (response.isSuccessful) {
                                        navController.navigate("Page1_Information_Screen/$email/$id_acc")
                                    }
                                }
                            } catch (e: Exception) { }
                        }
                    } else {
                        isError = true
                        error = "Mã xác thực không đúng!"
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0066FF),
                    contentColor = Color.White
                )            ) {
                Text(if (isLoading) "Đang xử lý..." else "Xác thực", fontSize = 17.sp)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Bạn muốn gửi lại mã?",
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
                TextButton(onClick = { navController.navigate("Login_Screen") })
                {
                    Text(
                        text = "Quay lại",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0066FF)
                    )
                }
            }
        }
    }
}
