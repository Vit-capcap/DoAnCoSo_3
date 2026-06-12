package com.example.doan.Page_Home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Item.Item_Product_PageHome
import com.example.doan.Non_Funtion.ImageCarousel
import com.example.doan.Revenue.Item_Revenue.Item_Data_Revenue_Screen
import com.example.doan.ViewModel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Page_Home_Screen(

    id_acc: String,
    navController: NavController,
    viewModelProduct: ProductViewModel = viewModel(),

) {

    var search by remember { mutableStateOf("") }//Tìm kếm
    var isSearch by remember { mutableStateOf(true) }//Trạng thái tìm kiếm

    val LIST_IDSP = viewModelProduct.LIST_IDSP
    var isLoading by remember { mutableStateOf(true) }

    val error = viewModelProduct.error


    LaunchedEffect(search) {
        isLoading = true
        viewModelProduct.fun_SearchProduct(search, "", "", "", "")
        isLoading = false
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),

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
                        onClick = {  },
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
                        onClick = { navController.navigate("Page_Acc_Screen/$id_acc") },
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
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 10.dp)
                .background(Color(0xE9DEDEDE))
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent) // Để không làm mất góc bo tròn
                    .background(Color(0xFF003FB2))   // Màu nền sau khi bo góc

            ) {
                // Thanh tìm kiếm và giỏ hàng
                Row(
                    modifier = Modifier.fillMaxWidth().padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(modifier = Modifier.weight(1f)) {
                        TextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = { Text("Tìm kiếm sản phẩm...") },//Tìm kiếm sản phẩm...
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp),
                            shape = RoundedCornerShape(15.dp),

                            singleLine = true,
                            trailingIcon = {
                                IconButton(onClick = {
                                    viewModelProduct.fun_SearchProduct(search, "", "", "", "")
                                }) {
                                    Icon(
                                        imageVector = Icons.Default.Search,
                                        contentDescription = "Tìm kiếm",
                                        tint = Color.Black,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                            },
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))
                    IconButton(onClick = { navController.navigate("Shopping_Screen/$id_acc") }) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "Giỏ hàng",
                            modifier = Modifier.size(28.dp),
                            tint = Color.White
                        )
                    }
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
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

@Composable
fun RowScope.BottomNavigationItem(icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .weight(1f)
            .clickable(onClick = onClick)
            .padding(bottom = 0.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = label)
        Text(label, fontSize = 12.sp)
    }
}
