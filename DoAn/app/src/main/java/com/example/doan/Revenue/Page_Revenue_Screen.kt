package com.example.doan.Revenue

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Page_Acc.Item_History.Item_History_Screen
import com.example.doan.Page_Home.BottomNavigationItem
import com.example.doan.Revenue.Item_Revenue.Item_Data_Revenue_Screen
import com.example.doan.Revenue.Item_Revenue.Item_Topic_TableRevenue_Screen
import com.example.doan.ViewModel.RevenueViewModel
import com.example.doan.ViewModel.UserViewModel
import kotlinx.coroutines.launch

@Composable
fun Page_Revenue_Screen(
//    id_acc: String,
    navController: NavController,
    viewModelUser: UserViewModel = viewModel(),
    viewModelRevenue: RevenueViewModel = viewModel(),
) {
    var search by remember { mutableStateOf("") }//Tìm kếm
    var isSearch by remember { mutableStateOf(true) }
 var id_acc ="ND09090909"
    val list_idrevenue_search = viewModelRevenue.listIdRevenue

    LaunchedEffect(Unit) {
        viewModelRevenue.loadListIdRevenue()
    }

    val error = viewModelRevenue.error

    val scaffoldState = rememberScaffoldState()
    val drawerState = scaffoldState.drawerState
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            TopAppBar(
                backgroundColor = Color.Blue,
                contentColor = Color.White,
                title = {
                    Box(modifier = Modifier.padding(start = 60.dp)){
                        Text(
                            text = "Doanh thu sản phẩm",
                            color = Color.White
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = {
                        coroutineScope.launch {
                            drawerState.open()
                        }
                    }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                    }
                }
            )
        },
        drawerContent = {
            DrawerMenu(id_acc, navController, onClose = {
                coroutineScope.launch {
                    drawerState.close()
                }
            })
        },
        bottomBar = {
            BottomAppBar(
                contentColor = Color.White,
                backgroundColor = Color.Blue
            ) {
                BottomNavigationItem(
                    selected = false,
                    onClick = { navController.navigate("Page_Acc_Screen/$id_acc") },
                    icon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Tài Khoản",
                            modifier = Modifier.size(27.dp)
                        )
                    },
                    label = {
                        Text(
                            "Tài Khoản",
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
                            Icons.Default.Build,
                            contentDescription = "Doanh Thu",
                            modifier = Modifier.size(27.dp)
                        )
                    },
                    label = {
                        androidx.compose.material.Text(
                            "Doanh Thu",
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    },
                    alwaysShowLabel = true
                )
                BottomNavigationItem(

                    selected = false,
                    onClick = { navController.navigate("Fun_Update_Delete_Product_Screen/$id_acc") },
                    icon = {
                        androidx.compose.material.Icon(
                            Icons.Default.Edit,
                            contentDescription = "Cập Nhật",
                            modifier = Modifier.size(27.dp)
                        )
                    },
                    label = {
                        androidx.compose.material.Text(
                            "Cập Nhật",
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    },
                    alwaysShowLabel = true
                )
                BottomNavigationItem(
                    selected = false,
                    onClick = {  navController.navigate("Fun_Product_Screen/$id_acc") },
                    icon = {
                        androidx.compose.material.Icon(
                            Icons.Default.Add,
                            contentDescription = "Add",
                            modifier = Modifier.size(27.dp)
                        )
                    },
                    label = {
                        androidx.compose.material.Text(
                            "Add",
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    },
                    alwaysShowLabel = true
                )
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xE9E0E0E0))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = search,
                    onValueChange = {
                        search = it
                        isSearch = it.isNotEmpty()
                    },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Tìm kiếm (nhập ID)", fontSize = 17.sp) },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Search Icon", modifier = Modifier.size(24.dp))
                    },
                    trailingIcon = {
                        if (search.isNotEmpty()) {
                            IconButton(onClick = {
                                search = ""; isSearch = true
                            }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear", modifier = Modifier.size(20.dp))
                            }
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    textStyle = TextStyle(fontSize = 17.sp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = Color.DarkGray,
                        unfocusedBorderColor = Color.Gray,
                        cursorColor = Color.DarkGray
                    )
                )

                Button(
                    onClick = {
                        if(search.isNotEmpty() ){
                            isSearch = false
                        }else{
                            isSearch = true
                        }
                    },
                    modifier = Modifier
                        .padding(start = 15.dp)
                        .defaultMinSize(minHeight = 53.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF212121),
                        contentColor = Color.White
                    )
                ) {
                    Text("Tìm kiếm", fontSize = 17.sp)
                }

            }

            if(isSearch){
                Composable_All(list_idrevenue_search = list_idrevenue_search, navController = navController)
            }else{
                if(search in list_idrevenue_search){
                    Composable_Search(id_sp = search, navController = navController)
                }else{
                    Composable_SearchNot(id_sp = search)
                }
            }
        }
    }
}

@Composable
fun Composable_Search(
    id_sp: String,
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE9E0E0E0))
            .padding(10.dp)
    ) {
        Item_Topic_TableRevenue_Screen(navController = navController)
        Item_Data_Revenue_Screen(id_sp = id_sp, navController = navController)
    }
}


@Composable
fun Composable_SearchNot(id_sp: String, ) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0E0E0)), // Màu nền nhẹ
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Không tìm thấy",
                tint = Color.Black,
                modifier = Modifier.size(64.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Không tìm thấy sản phẩm có ID:",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = id_sp,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun Composable_All(
    list_idrevenue_search: List<String>,
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE9E0E0E0))
            .padding(10.dp)
    ) {
        Item_Topic_TableRevenue_Screen(navController = navController)
        list_idrevenue_search.forEach { id_sp ->
            Item_Data_Revenue_Screen(id_sp = id_sp, navController = navController)
        }
    }
}


@Composable
fun DrawerMenu(id_acc: String, navController: NavController, onClose: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)) {
        Text(text = "Menu", style = MaterialTheme.typography.h6)
        Spacer(modifier = Modifier.height(16.dp))

        Divider()

        DrawerItem("Doanh thu chi tiết") {
            navController.navigate("Revenue_Detail_Screen/$id_acc")
            onClose()
        }

        Spacer(modifier = Modifier.height(16.dp))

        DrawerItem("Đóng") {
            // Xử lý logout tại đây
            onClose()
        }
    }
}

@Composable
fun DrawerItem(title: String, onClick: () -> Unit) {
    Text(
        text = title,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        style = MaterialTheme.typography.body1,
        fontSize = 20.sp
    )
}
