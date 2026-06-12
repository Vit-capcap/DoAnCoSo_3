package com.example.doan.login_register.Enter_Information_New_User

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.doan.Api.ApiRegister
import com.example.doan.ViewModel.RegisterViewModel
import kotlinx.coroutines.CoroutineScope
//import com.example.doan.ViewModel.RegisterViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

@Composable
fun Page1_Information_Screen(
    email: String,
    id_acc: String,
    navController: NavController,
) {
    val genderOptions = listOf("Nam", "Nữ", "Khác")
    val validator = Funtion_Testing()

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var sex by remember { mutableStateOf("") }
    var add by remember { mutableStateOf("") }
    var day by remember { mutableStateOf("") }

    var nameError by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf(false) }
    var dayError by remember { mutableStateOf(false) }
    var addError by remember { mutableStateOf(false) }
    var sexError by remember { mutableStateOf(false) }

    var nameErrorMsg by remember { mutableStateOf("") }
    var phoneErrorMsg by remember { mutableStateOf("") }
    var dayErrorMsg by remember { mutableStateOf("") }
    var addErrorMsg by remember { mutableStateOf("") }
    var sexErrorMsg by remember { mutableStateOf("") }

    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var isErroeIMG by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            val file = copyUriToInternalStorage(context, it)
            imageUri = file?.toUri()
        }
    }

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(top = 10.dp)
                .background(Color(0xFF0066FF)),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "Đăng ký thông tin",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .size(200.dp)
                .clip(RoundedCornerShape(100.dp))
                .background(Color(0xA8C7C7C7))
                .clickable { launcher.launch("image/*") },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = rememberAsyncImagePainter(imageUri),
                contentDescription = "Ảnh đại diện",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(100.dp))
            )
            if (imageUri != null) {
                Image(
                    painter = rememberAsyncImagePainter(imageUri),
                    contentDescription = "Ảnh đại diện",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(100.dp))
                )
            } else {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Chọn ảnh",
                    tint = Color.DarkGray,
                    modifier = Modifier.size(100.dp)
                )
            }
        }
        if(isErroeIMG){
            Text(
                text = "Hãy chọn hình ảnh",
                color = Color.Red,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 2.dp)
            )
        }


        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                nameError = false
            },
            label = { Text("Tên người dùng") },
            isError = nameError,
            modifier = Modifier.fillMaxWidth().height(60.dp),
            shape = RoundedCornerShape(10.dp), // Bo góc
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF0066FF),
                unfocusedBorderColor = Color.DarkGray,
                focusedLabelColor = Color(0xFF0066FF),
                cursorColor = Color(0xFF0066FF),
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
        if (nameError) Text(nameErrorMsg, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = {
                phone = it
                phoneError = false
            },
            label = { Text("Số điện thoại") },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone),
            isError = phoneError,
            modifier = Modifier.fillMaxWidth().height(60.dp),
            shape = RoundedCornerShape(10.dp), // Bo góc
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF0066FF),
                unfocusedBorderColor = Color.DarkGray,
                focusedLabelColor = Color(0xFF0066FF),
                cursorColor = Color(0xFF0066FF),
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
        if (phoneError) Text(phoneErrorMsg, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = day,
            onValueChange = {
                day = it
                dayError = false
            },
            label = { Text("Ngày sinh (YYYY-MM-DD)") },
            isError = dayError,
            modifier = Modifier.fillMaxWidth().height(60.dp),
            shape = RoundedCornerShape(10.dp), // Bo góc
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF0066FF),
                unfocusedBorderColor = Color.DarkGray,
                focusedLabelColor = Color(0xFF0066FF),
                cursorColor = Color(0xFF0066FF),
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
        if (dayError) Text(dayErrorMsg, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = add,
            onValueChange = {
                add = it
                addError = false
            },
            label = { Text("Địa chỉ") },
            isError = addError,
            modifier = Modifier.fillMaxWidth().height(60.dp),
            shape = RoundedCornerShape(10.dp), // Bo góc
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF0066FF),
                unfocusedBorderColor = Color.DarkGray,
                focusedLabelColor = Color(0xFF0066FF),
                cursorColor = Color(0xFF0066FF),
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
        if (addError) Text(addErrorMsg, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text("Giới tính: ")
            Spacer(modifier = Modifier.width(12.dp))
            genderOptions.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(end = 16.dp)
                ) {
                    RadioButton(
                        selected = sex == option,
                        onClick = {
                            sex = option
                            sexError = false
                        }
                    )
                    Text(option)
                }
            }
        }
        if (sexError) Text(sexErrorMsg, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if(imageUri == null){
                    isErroeIMG = true
                }else{
                    isErroeIMG = false

                    val isValid = validator.validateForm(
                        name, phone, day, add, sex,
                        setNameError = { nameError = it },
                        setPhoneError = { phoneError = it },
                        setDayError = { dayError = it },
                        setAddError = { addError = it },
                        setSexError = { sexError = it },
                        setNameErrorMsg = { nameErrorMsg = it },
                        setPhoneErrorMsg = { phoneErrorMsg = it },
                        setDayErrorMsg = { dayErrorMsg = it },
                        setAddErrorMsg = { addErrorMsg = it },
                        setSexErrorMsg = { sexErrorMsg = it }
                    )
                    if (isValid) {

                        isLoading = true
                        val imgString = imageUri?.toString() ?: ""

                        CoroutineScope(Dispatchers.IO).launch {
                            try {
                                val response = ApiRegister.retrofitRegister.register_information(
                                    id_acc = id_acc,
                                    email = email,
                                    name = name,
                                    phone = phone,
                                    sex = sex,
                                    day = day,
                                    add = add,
                                    imgString = imgString
                                )

                                withContext(Dispatchers.Main) {
                                    if (response.isSuccessful && response.body()?.success == true) {
                                        navController.navigate("Page_Home_Screen/$id_acc")
                                    }
                                }

                            } catch (e: Exception) {
                                withContext(Dispatchers.Main) {
                                    isLoading = false
                                    errorMessage = "Không thể kết nối tới server. Vui lòng kiểm tra mạng.\nChi tiết: ${e.localizedMessage}"
                                }
                            }
                        }
                    }

                }
            },
            modifier = Modifier.fillMaxWidth().height(55.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0066FF),
                contentColor = Color.White
        )
        ) { Text("Hoàn tất", fontSize = 17.sp) }


        if (isLoading) {
            Spacer(modifier = Modifier.height(12.dp))
            CircularProgressIndicator()
        }

        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(errorMessage, color = MaterialTheme.colorScheme.error)
        }
    }
}

fun copyUriToInternalStorage(context: Context, uri: Uri): File? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val file = File(context.filesDir, "image_${System.currentTimeMillis()}.jpg")
        val outputStream = FileOutputStream(file)
        inputStream.copyTo(outputStream)
        inputStream.close()
        outputStream.close()
        file
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}
