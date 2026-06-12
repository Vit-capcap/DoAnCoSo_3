package com.example.doan.Admin

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Admin.Item.Item_Data_Table_Product_Screen
import com.example.doan.Admin.Item.Item_Topic_Table_Product_Screen
import com.example.doan.Api.ApiProduct
import com.example.doan.Item.Item_ScrollBar_Type
import com.example.doan.Notification.Product.Add_Product
import com.example.doan.Revenue.Composable_All
import com.example.doan.Revenue.Composable_Search
import com.example.doan.Revenue.Composable_SearchNot
import com.example.doan.Revenue.Item_Revenue.Item_Data_Revenue_Screen
import com.example.doan.Revenue.Item_Revenue.Item_Topic_TableRevenue_Screen
import com.example.doan.ViewModel.ProductViewModel
import com.example.doan.ViewModel.TypeProductViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun Fun_Update_Delete_Product_Screen(
    id_acc: String,
    navController: NavController,
    viewModelProduct: ProductViewModel = viewModel()
) {

    var price_old_sp by remember { mutableStateOf("") }
    var search by remember { mutableStateOf("") }//Tìm kếm
    var isSearch by remember { mutableStateOf(false) }


    val List_IDSP_UPDATEPAGE_ADMIN = viewModelProduct.List_IDSP_UPDATEPAGE_ADMIN
    val error_UPDATEPAGE_ADMIN = viewModelProduct.error_UPDATEPAGE_ADMIN

    LaunchedEffect(Unit) {
        viewModelProduct.list_search_idsp_updatepage_admin(search)
    }



    Scaffold(
        topBar = {
            TopAppBar(
                backgroundColor = Color.Blue,
                contentColor = Color.White,
                title = {
                    Text(
                        text = "Danh sac sản phẩm",
                        modifier = Modifier.fillMaxWidth().padding(start = 75.dp),
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                }
            )
        },
        bottomBar = {
            androidx.compose.material.BottomAppBar(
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
                        onClick = { navController.navigate("Page_Revenue_Screen/$id_acc") },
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
                        onClick = { },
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
                        onClick = { navController.navigate("Fun_Product_Screen/$id_acc") },
                        icon = {
                            androidx.compose.material.Icon(
                                Icons.Default.Add,
                                contentDescription = "Add",
                                modifier = Modifier.size(27.dp)
                            )
                        },
                        label = {
                            androidx.compose.material.Text(
                                "Cài đặt",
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
                .padding(paddingValues)
                .fillMaxSize()
                .padding(10.dp)
                .verticalScroll(rememberScrollState())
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
                    placeholder = { Text("Tìm kiếm", fontSize = 17.sp) },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Search Icon", modifier = Modifier.size(24.dp))
                    },
                    trailingIcon = {
                        if (search.isNotEmpty()) {
                            IconButton(onClick = {
                                search = ""
                                viewModelProduct.list_search_idsp_updatepage_admin(search)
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
                        viewModelProduct.list_search_idsp_updatepage_admin(search)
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
            Item_Topic_Table_Product_Screen(navController = navController)

            if(search != ""){

                if(error_UPDATEPAGE_ADMIN != ""){
                    Composable_SearchNot_UPDATEPAGE(search = search)
                }else{
                    List_IDSP_UPDATEPAGE_ADMIN.forEachIndexed { index, id_sp ->
                        Item_Data_Table_Product_Screen(stt = index, id_sp = id_sp, navController = navController)
                    }
                }
            }else{
                List_IDSP_UPDATEPAGE_ADMIN.forEachIndexed { index, id_sp ->
                    Item_Data_Table_Product_Screen(stt = index, id_sp = id_sp, navController = navController)
                }
            }
        }
//        if (thongbao) { Add_Product(onTimeout = { thongbao = false }) }
    }
}

@Composable
fun Composable_SearchNot_UPDATEPAGE(search: String, ) {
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
                text = "Không tìm thấy sản phẩm có thông tin trên ",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = search,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}


