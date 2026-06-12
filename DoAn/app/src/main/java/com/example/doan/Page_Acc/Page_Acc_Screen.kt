package com.example.doan.Page_Acc

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import com.example.doan.ViewModel.UserViewModel

@Composable
fun Page_Acc_Screen(
    id_acc: String,
    navController: NavController,
    viewModel: UserViewModel = viewModel()
) {

    val user = viewModel.user
    val error = viewModel.error
    var isLoading by remember { mutableStateOf(true) }
    LaunchedEffect(id_acc) {
        isLoading = true
        viewModel.fetchUser(id_acc)
        isLoading = false
    }
    val img_acc = user?.img_acc
    val name_acc = user?.name_acc

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                backgroundColor = Color.Blue,
                contentColor = Color.White,
                title = {
                    Text(
                        text = "Thông tin tài khoản",
                        modifier = Modifier.fillMaxWidth().padding(start = 70.dp),
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack() // Quay lại màn trước
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                }
            )
        },

        bottomBar = {
            BottomAppBar(
                modifier = Modifier.height(72.dp),
                backgroundColor = Color.Blue,
                contentColor = Color.White
            ) {
                BottomNavigation(
                    modifier = Modifier.padding(top = 5.dp, bottom = 5.dp),
                    backgroundColor = Color.Blue,
                    contentColor = Color.White
                ) {

                    BottomNavigationItem(
                        selected = false,
                        onClick = { navController.navigate("Page_Home_Screen/$id_acc")  },
                        icon = {
                            androidx.compose.material.Icon(
                                Icons.Default.Home,
                                contentDescription = "Trang Chủ",
                                modifier = Modifier.size(27.dp)
                            )
                        },
                        label = {
                            androidx.compose.material.Text(
                                "Trang Chủ",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        },
                        alwaysShowLabel = true
                    )
                    BottomNavigationItem(
                        selected = false,
                        onClick = { navController.navigate("Page_Search_Screen/$id_acc") },
                        icon = {
                            androidx.compose.material.Icon(
                                Icons.Default.Search,
                                contentDescription = "Tìm kiếm",
                                modifier = Modifier.size(27.dp)
                            )
                        },
                        label = {
                            androidx.compose.material.Text(
                                "Tìm kiếm",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        },
                        alwaysShowLabel = true
                    )
                    BottomNavigationItem(

                        selected = false,
                        onClick = { },
                        icon = {
                            androidx.compose.material.Icon(
                                Icons.Default.Person,
                                contentDescription = "Tài Khoản",
                                modifier = Modifier.size(27.dp)
                            )
                        },
                        label = {
                            androidx.compose.material.Text(
                                "Tài Khoản",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        },
                        alwaysShowLabel = true
                    )
                    BottomNavigationItem(
                        selected = false,
                        onClick = { navController.navigate("Login_Screen") },
                        icon = {
                            androidx.compose.material.Icon(
                                Icons.Default.Close,
                                contentDescription = "Đăng xuất",
                                modifier = Modifier.size(27.dp)
                            )
                        },
                        label = {
                            androidx.compose.material.Text(
                                "Đăng xuất",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        },
                        alwaysShowLabel = true
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header người dùng
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0090FF))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally // căn giữa ngang
            ) {
                Image(
                    painter = rememberImagePainter(img_acc),
                    contentDescription = "Avatar",
                    modifier = Modifier
                        .size(75.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.height(12.dp)) // thêm khoảng cách giữa ảnh và tên

                if (name_acc != null) {
                    Text(
                        text = name_acc,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                    )
                }
            }


            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth()
            ) {
                // Hàng 2 box ngang
                Row(modifier = Modifier.fillMaxWidth()) {
                    BoxOption(
                        title = "Giỏ hàng",
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate("Shopping_Screen/$id_acc") }
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    BoxOption(
                        title = "Đang giao",
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate("dang_giao") }
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Các tùy chọn dọc
                BoxOption(title = "Thông tin cá nhân") {
                    navController.navigate("Page_Information_Acc_Srceen/$id_acc")
                }

                BoxOption(title = "Thay đổi mật khẩu") {
                    navController.navigate("doi_mat_khau")
                }

                BoxOption(title = "Lịch sử mua hàng") {
                    navController.navigate("Page_History_Product_Screen/$id_acc")
                }
            }
        }
    }
}

@Composable
fun BoxOption(
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = 4.dp
    ) {
        Box(
            modifier = Modifier
                .padding(16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
