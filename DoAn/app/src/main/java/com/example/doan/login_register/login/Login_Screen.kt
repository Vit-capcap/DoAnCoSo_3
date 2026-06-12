package com.example.doan.login_register.login

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.ViewModel.AccountViewModel
import org.mindrot.jbcrypt.BCrypt
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation


@Composable
fun Login_Screen(
    navController: NavController,
    accountViewModel: AccountViewModel = viewModel(),
) {
    //Định nghĩa lỗi
    var errorEmail by remember { mutableStateOf("") }
    var errorPass by remember { mutableStateOf("") }
    //Trang thái lỗi
    var isErrorEmail by remember { mutableStateOf(false) }
    var isErrorPass by remember { mutableStateOf(false) }
    var isError by remember { mutableStateOf(false) }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    // Lấy thông tin tài khoản từ ViewModel
    val acc = accountViewModel.acc
    val error = accountViewModel.error

    // Khi email thay đổi, fetch thông tin tài khoản
    LaunchedEffect(email) {
        if (email.isNotEmpty()) {
            isLoading = true
            accountViewModel.fetchAcc(email) // Gọi fetch thông tin người dùng từ server
            isLoading = false
        }
    }

    // Lấy thông tin người dùng từ ViewModel
    val email_demo = acc?.email
    val password_demo = acc?.password
    val id_acc_demo = acc?.id_acc

    var passwordVisible by remember { mutableStateOf(false) } // Trạng thái hiển thị mật khẩu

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
        )
        {
            Text(
                text = "Đăng nhập",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 35.sp,
                modifier = Modifier.padding(top = 15.dp)
            )

            Spacer(modifier = Modifier.height(23.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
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
            if (isErrorEmail) {
                Text(
                    text = "$errorEmail",
                    fontSize = 14.sp,
                    color = Color.Red,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }


            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Mật khẩu") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(15.dp), // Bo góc

                // 🔒 Ẩn/hiện mật khẩu
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),

                // 👁‍🗨 Nút chuyển đổi hiển thị mật khẩu
                trailingIcon = {
                    val icon = if (passwordVisible) Icons.Default.Favorite else Icons.Default.FavoriteBorder
                    val description = if (passwordVisible) "Ẩn mật khẩu" else "Hiện mật khẩu"

                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = icon, contentDescription = description)
                    }
                },

                // 🎨 Màu sắc
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF0066FF),
                    unfocusedBorderColor = Color.White,
                    focusedLabelColor = Color(0xFF0066FF),
                    cursorColor = Color(0xFF0066FF),
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                ),

                // ⌨️ Kiểu bàn phím
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                )
            )
            if (isErrorPass) {
                Text(
                    text = "$errorPass",
                    fontSize = 14.sp,
                    color = Color.Red,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (isLoading) {
                CircularProgressIndicator()
            } else {
                Button(
                    onClick = {

                        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")

                        if (email.isEmpty()) {
                            isErrorEmail = true
                            errorEmail = "Vui lòng nhập Email"
                        }else if(!email.matches(emailRegex)){
                            isErrorEmail = true
                            errorEmail = "Cú phá Emial không đúng"
                        }else{
                            isErrorEmail = false
                            errorEmail = ""
                        }

                        if(password.isEmpty()){
                            isErrorPass = true
                            errorPass = "Vui lòng nhập Password"
                        }else{
                            isErrorPass = false
                            errorPass = ""
                        }

                        if(email.isNotEmpty() && password.isNotEmpty() && email.matches(emailRegex)){
                            isError = false
                            val hashedPassword = hashPassword(password)

                            // Kiểm tra nếu email và password nhập vào khớp với dữ liệu người dùng
                            if (email == email_demo) {
                                //Đổi đầu dữ liệu
                                val compatibleHashed = password_demo?.replace("$2y$", "$2a$")

                                val isMatch = BCrypt.checkpw(password, compatibleHashed)
                                if (isMatch) {
                                    isError = false
                                    if(email =="nqhoang102@gmail.com"){
                                        val id_ql = "QL00000000"
                                        navController.navigate("Page_Acc_Screen/$id_ql")
                                    }else{
                                        navController.navigate("Page_Home_Screen/$id_acc_demo")
                                    }
                                } else {
                                    isError = true
                                    accountViewModel.error = "Sai email hoặc mật khẩu"
                                }
                            } else {
                                isError = true
                                accountViewModel.error = "Email chua được đăng ký"
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0066FF),
                        contentColor = Color.White
                    )
                ) { Text("Đăng nhập", fontSize = 17.sp) }
            }

            if(isError){
                Text(
                    text = error,
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Bạn chưa có tài khoản?",
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
                TextButton(onClick = {
                    navController.navigate("Register_Email_Screen")
                }) {
                    Text(
                        text = "Đăng ký",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0066FF)
                    )
                }
            }
        }
    }
}

fun hashPassword(password: String): String {
    // Mã hóa mật khẩu
    return BCrypt.hashpw(password, BCrypt.gensalt())
}
