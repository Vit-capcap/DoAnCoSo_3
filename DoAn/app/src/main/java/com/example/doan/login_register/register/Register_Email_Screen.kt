package com.example.doan.login_register.register

import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Notification.Bill.Add_Bill
import com.example.doan.Notification.Email.Send_IDEmail
import com.example.doan.ViewModel.AccountViewModel

@Composable
fun Register_Email_Screen(
    navController: NavController,
    accountViewModel: AccountViewModel = viewModel()
) {

    val functionSendIDEmail = Register_IDsend_Email()
    var id_email by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var id_acc by remember { mutableStateOf("") }//showPopup

    //Định nghĩa lỗi
    var errorEmail by remember { mutableStateOf("") }
    var errorPass by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    //Trang thái lỗi
    var isErrorEmail by remember { mutableStateOf(false) }
    var isErrorPass by remember { mutableStateOf(false) }
    var isError by remember { mutableStateOf(false) }
    var isErrorEmailExists by remember { mutableStateOf(false) }

    //Trạng thái thông báo
    var showPopup by remember { mutableStateOf(false) }
    //Trạng thái Show Pass
    var passwordVisible by remember { mutableStateOf(false) } // Trạng thái hiển thị mật khẩu

    LaunchedEffect(Unit) {
        val id_email_ramdom = generateRandomIdWithPrefix(8)
        id_email = id_email_ramdom
        id_acc = "ND$id_email"
    }

    LaunchedEffect(email) {
        val exists = accountViewModel.checkIfEmailExists(email)
        isErrorEmailExists = exists
    }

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

    ){
        Column(
            modifier = Modifier
                .padding(20.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(Color(0xD2FFFFFF))
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){

            Text(
                text = "Đăng ký",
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

            Button(
                onClick = {

                    val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")

                    if (email.isEmpty()) {
                        isErrorEmail = true
                        errorEmail = "Vui lòng nhập Email"
                    }else if(!email.matches(emailRegex)){
                        isErrorEmail = true
                        errorEmail = "Cú phá Email không đúng"
                    }else{
                        isErrorEmail = false
                        errorEmail = ""
                    }

                    if(password.isEmpty()){
                        isErrorPass = true
                        errorPass = "Vui lòng nhập Password"
                    }else if(password.length < 6 || password.length > 20){
                        isErrorPass = true
                        errorPass = "Mật khẩu từ 6-20 ký tự"
                    }else{
                        isErrorPass = false
                        errorPass = ""
                    }

                    if(email.isNotEmpty() && email.matches(emailRegex) && password.isNotEmpty() && (password.length >= 6 && password.length <= 20)){

                        if(!isErrorEmailExists){

                            functionSendIDEmail.sendVerificationCode(email, id_email) { success, response ->

                                if (success) {
                                    showPopup = true
                                    navController.navigate("Enter_ID_Email_Screen/$email/$password/$id_acc/$id_email")
                                } else {
                                    isError = true
                                    error = "Email không tồn tại"
                                }
                            }

                        }else{
                            isError = true
                            error = "Tài khoản này đã tồn tại"
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0066FF),
                    contentColor = Color.White
                )
            ) { Text("Đăng ký", fontSize = 17.sp) }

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
                    text = "Quay lại?",
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
                TextButton(onClick = { navController.navigate("Login_Screen") })
                {
                    Text(
                        text = "Đăng nhập",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0066FF)
                    )
                }
            }
        }
    }
    if (showPopup) { Send_IDEmail(onTimeout = { showPopup = false }) }
}

//Câu lệnh tạo ID_Email ramdom
fun generateRandomIdWithPrefix(length: Int): String {
    val digits = ('0'..'9').toList()
    val randomPart = List(length) { digits.random() }.joinToString("")
    return "$randomPart"
}
