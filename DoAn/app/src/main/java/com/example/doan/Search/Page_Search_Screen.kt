package com.example.doan.Search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.RangeSlider

import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Item.Item_ScrollBar_Type
import com.example.doan.ViewModel.TypeProductViewModel
import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import com.example.doan.Item.Item_Product_PageHome
import com.example.doan.ViewModel.ProductViewModel
import kotlinx.coroutines.launch
import java.net.URLEncoder


@Composable
fun Page_Search_Screen(

    id_acc: String,
    navController: NavController,
    viewModelProduct: ProductViewModel = viewModel(),
    viewModelTypeProduct: TypeProductViewModel = viewModel()

) {
    var button_muahang by remember { mutableStateOf(true) }
    var isColor by remember { mutableStateOf(false) }

//    var isErrorSearch by remember { mutableStateOf(false) }

    val listIdTypes = viewModelTypeProduct.List_IDTYPE
    val errorMessage = viewModelTypeProduct.errorMessage

    var selectedItem by remember { mutableStateOf<String?>(null) }



    var priceRange by remember { mutableStateOf(0f..50000000f) } // Giá từ 0 đến 10 triệu
//    val minPrice = priceRange.start.toDouble()
//    val maxPrice = priceRange.endInclusive.toDouble()
//
//    var isLoading by remember { mutableStateOf(true) }



    LaunchedEffect(Unit) {
        viewModelTypeProduct.list_id_type()
    }

    var name_sp by remember { mutableStateOf("") }
    var id_type by remember { mutableStateOf("") }
    val min_price = priceRange.start.toDouble()
    val max_price = priceRange.endInclusive.toDouble()


    val LIST_IDSP = viewModelProduct.LIST_IDSP
    val isErrorSearch = viewModelProduct.error


    LaunchedEffect(Unit) {
        viewModelProduct.fun_SearchProduct("",name_sp, id_type, min_price.toString(), max_price.toString())
    }

    Scaffold(
        topBar = {
            TopAppBar(
                backgroundColor = Color.Blue,
                contentColor = Color.White,
                title = {
                    Text(
                        text = "Tìm kiếm chi tiết",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 70.dp),
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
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
                        onClick = { navController.navigate("Page_Home_Screen/$id_acc") },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Trang Chủ", modifier = Modifier.size(27.dp)) },
                        label = { Text("Trang Chủ", color = Color.White, fontSize = 14.sp) },
                        alwaysShowLabel = true
                    )
                    BottomNavigationItem(
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.Search, contentDescription = "Tìm kiếm", modifier = Modifier.size(27.dp)) },
                        label = { Text("Tìm kiếm", color = Color.White, fontSize = 14.sp) },
                        alwaysShowLabel = true
                    )
                    BottomNavigationItem(
                        selected = false,
                        onClick = { navController.navigate("Page_Acc_Screen/$id_acc")},
                        icon = { Icon(Icons.Default.Person, contentDescription = "Tài Khoản", modifier = Modifier.size(27.dp)) },
                        label = { Text("Tài Khoản", color = Color.White, fontSize = 14.sp) },
                        alwaysShowLabel = true
                    )
                    BottomNavigationItem(
                        selected = false,
                        onClick = { navController.navigate("Login_Screen") },
                        icon = { Icon(Icons.Default.Close, contentDescription = "Đăng xuât", modifier = Modifier.size(27.dp)) },
                        label = { Text("Đăng xuất", color = Color.White, fontSize = 14.sp) },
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
                .background(if (button_muahang) Color(0x8DB0B0B0) else Color(0xFFFFFFFF))
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
            ) {
                // Nhập tên sản phẩm
                OutlinedTextField(
                    value = name_sp,
                    onValueChange = { name_sp = it },
                    label = { Text("Tên sản phẩm") },
                    shape = RoundedCornerShape(15.dp), // Bo góc
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = Color(0xFF0066FF),
                        unfocusedBorderColor = Color.Gray,
                        focusedLabelColor = Color(0xFF0066FF),
                        cursorColor = Color(0xFF0066FF),
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 15.dp, start = 10.dp, end = 10.dp, bottom = 10.dp)
                )

                Spacer(modifier = Modifier.height(5.dp))

                // Chọn thể loại sản phẩm
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 0.dp, start = 10.dp, end = 10.dp, bottom = 0.dp)
                ) {

                    Item_ScrollBar_Type(
                        List_IDTYPE = listIdTypes,
                        onProductClick = { selected ->
                            if (selected != null) {
                                id_type = selected
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 0.dp, start = 10.dp, end = 10.dp, bottom = 0.dp)
                ) {
                    Row {
                        Box(
                            modifier = Modifier
                                .width(190.dp)
                                .height(30.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xDDC4DCFF)),
                            contentAlignment = Alignment.Center,

                            ) {
                            Text(
                                text = "${"% ,d".format(priceRange.start.toInt())} VND ",
                            )
                        }
                        Box(
                            modifier = Modifier.width(20.dp).height(30.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = " - ", fontSize = 25.sp)
                        }
                        Box(
                            modifier = Modifier
                                .width(190.dp)
                                .height(30.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xDDC4DCFF)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(text = "${"% ,d".format(priceRange.endInclusive.toInt())} VND")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    RangeSlider(
                        value = priceRange,
                        onValueChange = { priceRange = it },
                        valueRange = 0f..50_000_000f,
                        steps = 20,
                        colors = SliderDefaults.colors(
                            activeTrackColor = Color(0xFF0054FF),
                            inactiveTrackColor = Color(0xC3C0C0C0),
                            activeTickColor = Color.White,
                            inactiveTickColor = Color.Gray,
                            thumbColor = Color(0xFF0054FF),
                        ),
                        modifier = Modifier.fillMaxWidth().height(25.dp)
                    )
                }

                val coroutineScope = rememberCoroutineScope()

                // Nút tìm kiếm
                Box(
                    modifier = Modifier.fillMaxWidth().padding(15.dp)
                ){
                    Button(
                        onClick = {
                            coroutineScope.launch {
                                viewModelProduct.fun_SearchProduct("",name_sp, id_type, min_price.toString(), max_price. toString())
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(40.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF212121),
                            contentColor = Color.White
                        )
                    ) { Text("Tìm kiếm", fontSize = 17.sp) }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }

            if (isErrorSearch.isNotEmpty()) {
                SearchNot()
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()

                ) {
                    LIST_IDSP.forEach { id_sp ->
                        item{
                            Item_Product_PageHome(
                                id_acc = id_acc,
                                id_sp = id_sp,
                                navController = navController,
                                viewModelProduct = viewModelProduct
                            )

                        }
                    }
                    item{ Spacer(modifier = Modifier.height(90.dp)) }
                }

            }
        }

    }
}


@Composable
fun SearchNot() {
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

            androidx.compose.material.Text(
                text = "Không tìm thấy sản phẩm có thông tin liên quan",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.DarkGray
            )

//            Spacer(modifier = Modifier.height(8.dp))
//
//            androidx.compose.material.Text(
//                text = id_sp,
//                fontSize = 22.sp,
//                fontWeight = FontWeight.Bold,
//                color = Color.Black
//            )
        }
    }
}