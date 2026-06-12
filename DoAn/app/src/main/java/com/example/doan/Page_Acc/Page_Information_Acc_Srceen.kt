package com.example.doan.Page_Acc

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import com.example.doan.Api.ApiUser
import com.example.doan.ViewModel.UserViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.material3.Button
import com.example.doan.Notification.User.Update_User
//import com.example.doan.notification.user.Update_User
import kotlinx.coroutines.delay

//import com.example.doan.notification.user.Update_User


@Composable
fun Page_Information_Acc_Srceen(
    id_acc: String,
    navController: NavController,
    viewModelUser: UserViewModel = viewModel(),
) {

    val funtion = Fun_Check_Information_User()

    val user = viewModelUser.user
    var isLoading by remember { mutableStateOf(true) }

    var isEditing by remember { mutableStateOf(false) }

    // Trạng thái dữ liệu có thể chỉnh sửa
    var name by remember { mutableStateOf("") }
    var birthday by remember { mutableStateOf("") }
    var sex by remember { mutableStateOf("") }
    var id_user by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var img by remember { mutableStateOf("") }


    var nameError by remember { mutableStateOf(false) }
    var dayError by remember { mutableStateOf(false) }
    var addError by remember { mutableStateOf(false) }
    var sexError by remember { mutableStateOf(false) }

    var nameErrorMsg by remember { mutableStateOf("") }
    var dayErrorMsg by remember { mutableStateOf("") }
    var addErrorMsg by remember { mutableStateOf("") }
    var sexErrorMsg by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf("") }

    var showPopup by remember { mutableStateOf(false) }

    LaunchedEffect(user) {
        user?.let {
            name = it.name_acc ?: ""
            birthday = it.birthday ?: ""
            sex = it.sex ?: ""
            id_user = it.id_acc ?: ""
            phone = it.phone ?: ""
            email = it.email ?: ""
            address = it.address ?: ""
            img = it.img_acc ?: ""
        }
        isLoading = false
    }

    LaunchedEffect(id_acc) {
        isLoading = true
        viewModelUser.fetchUser(id_acc)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thông tin tài khoản", color = Color.White, fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                backgroundColor = Color.Blue
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            val scrollState = rememberScrollState()//Câu lệnh thanh cuộn

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(scrollState)//Câu lệnh thanh cuộn
                    .background(Color(0xE9D3D3D3)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF0090FF))
                        .padding(15.dp),
                    contentAlignment = Alignment.Center
                    ) {
                    Image(
                        painter = rememberImagePainter(img),
                        contentDescription = "Avatar",
                        modifier = Modifier
                            .size(135.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                        )
                }

                Spacer(modifier = Modifier.height(5.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                        .padding(top = 10.dp)
                        .clip(RoundedCornerShape(15.dp))
                        .background(Color.White)
                        .padding(10.dp),
                ) {
                    Text(
                        text ="Thông tin người dùng",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 10.dp)
                    )

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = Color(0xFFB4B4B4)
                    )
                    Spacer(modifier = Modifier.height(18.dp))

                    EditableItem("Họ tên", name, isEditing, nameError, nameErrorMsg) { name = it }
                    EditableItem("ID", id_user, false, false, "") {}
                    EditableItem("Email", email, false, false, "") {}
                    EditableItem("Số điện thoại", phone, false, false, "") {}
                    EditableItem("Ngày sinh", birthday, isEditing, dayError, dayErrorMsg) { birthday = it }
                    EditableItem("Giới tính", sex, isEditing, sexError, sexErrorMsg) { sex = it }
                    EditableItem("Địa chỉ", address, isEditing, addError, addErrorMsg) { address = it }
                }

                Spacer(modifier = Modifier.height(30.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {

                    if (!isEditing) {
                        Button(
                            onClick = { isEditing = true },
                            modifier = Modifier.height(45.dp).width(150.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF212121),
                                contentColor = Color.White
                            )
                        ) {
                            Text("Chỉnh sửa", color = Color.White, fontSize = 17.sp)
                        }
                    } else {
                        Button(
                            onClick = {


                                val isValid = funtion.check_data_EditUser(
                                    name, birthday, sex, address,

                                    setNameError = { nameError = it },
                                    setBirthdayError = { dayError = it },
                                    setSexError = { sexError = it },
                                    setAddressError = { addError = it },

                                    setNameErrorMsg = { nameErrorMsg = it },
                                    setBirthdayErrorMsg = { dayErrorMsg = it },
                                    setSexErrorMsg = { sexErrorMsg = it },
                                    setAddressErrorMsg = { addErrorMsg = it }
                                )

                                if (isValid) {
                                    isEditing = false
                                    isLoading = true
                                    CoroutineScope(Dispatchers.IO).launch {
                                        try {
                                            val response = ApiUser.retrofitUser.update_user(
                                                id_acc = id_user,
                                                email = email,
                                                name = name,
                                                phone = phone,
                                                sex = sex,
                                                day = birthday,
                                                add = address,
                                                img = img,
                                            )

                                            withContext(Dispatchers.Main) {
                                                isLoading = false
                                                if (response.isSuccessful && response.body()?.success == true) {
                                                    showPopup = true
                                                } else {
                                                    val serverMsg = response.body()?.message ?: response.message()
                                                    errorMessage = "Lỗi server: $serverMsg"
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
                            },
                            modifier = Modifier.height(45.dp).width(150.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF212121),
                                contentColor = Color.White
                            )
                        ) {
                            Text("Cập nhập", color = Color.White, fontSize = 17.sp)
                        }
                    }
                }
            }
        }
    }
    if (showPopup) {
        Update_User(
            onTimeout = { showPopup = false },
        )
    }
}




@Composable
fun EditableItem(label: String, value: String, isEditing: Boolean, isError: Boolean, errorString: String, onValueChange: (String) -> Unit) {

//    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        delay(200)
//        focusRequester.requestFocus()
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.DarkGray, RoundedCornerShape(10.dp))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Box(
            modifier = Modifier
                .weight(1f)
                .padding(start = 10.dp)
                .height(25.dp),
            contentAlignment = Alignment.CenterStart // Căn giữa dọc, trái ngang
        ) {
            Text(
                text = label,
                color = Color.DarkGray,
                fontSize = 16.sp
            )
        }

        if (isEditing) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                modifier = Modifier
                    .weight(2f)
//                    .focusRequester(focusRequester)
                .align(Alignment.CenterVertically),

                textStyle = TextStyle(fontSize = 17.sp, color = Color.Black),
                decorationBox = { innerTextField ->
                    if (value == null) { Text("...", fontSize = 17.sp, color = Color.Gray) }
                    innerTextField()
                }
            )
        } else {
            Box(
                modifier = Modifier
                    .weight(2f),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = value,
                    color = Color.DarkGray,
                    fontSize = 17.sp
                )
            }
        }
    }
    if (isError) Text(errorString, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
    Spacer(modifier = Modifier.height(15.dp))
}


