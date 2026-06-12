package com.example.doan.Page_Product

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Api.ApiShopping
import com.example.doan.Item.Item_Comment_Product
import com.example.doan.Item.Item_Product_Img
import com.example.doan.Notification.Bill.Add_Bill
import com.example.doan.Notification.Shopping.Add_Shopping
//import com.example.doan.Item.List_Item_Comment
import com.example.doan.ViewModel.ProductViewModel
import com.example.doan.ViewModel.RevenueViewModel
import com.example.doan.ViewModel.UserViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun Page_Product_Screen(

    id_acc: String,
    id_sp: String,

    navController: NavController,
    viewModel: ProductViewModel = viewModel(),
    viewModelRevenue: RevenueViewModel = viewModel()
) {

//    val id_acc=""
//    val id_sp = "SP12"


    var id_shopping by remember { mutableStateOf("Shop111") }
    var isErrorShopping by remember { mutableStateOf(false) }
    var isErrorPay by remember { mutableStateOf(false) }


    val product = viewModel.productMap[id_sp]
    val error = viewModel.error
    var isLoading by remember { mutableStateOf(true) }
    LaunchedEffect(id_sp) {
        isLoading = true
        viewModel.fetchProduct(id_sp)
        isLoading = false
    }

    //Giá trị được gán
//    val id_sp = product?.id_sp
    val name_sp = product?.name_sp
    val id_type = product?.id_type

    val img_sp_1 = product?.img_sp_1
    val img_sp_2 = product?.img_sp_2
    val img_sp_3 = product?.img_sp_3
    val img_sp_4 = product?.img_sp_4
    val img_sp_5 = product?.img_sp_5
    val img_sp_6 = product?.img_sp_6

//    val img = "/http://192.168.1.10/LapTrinhDiDong_CuoiKyAdmin/Page_add_Product/uploads/SP27_1.png"

    val price = product?.price
    val price_old = product?.price_old
    val rating = product?.rating
    val soluong = product?.soluong
    val xuat_su = product?.xuat_su
    val mota = product?.mota_sp
    val thongso = product?.thongsokythuat_sp

    //Câu lệnh chuyển đổi sang Double
    val price_Double = price?.let { String.format("%.0f", it.toDouble()) }
    val price_old_Double = price_old?.let { String.format("%.0f", it.toDouble()) }

    //Trạng thái thông báo
    var isShopping by remember { mutableStateOf(false) }

    //Lấy ngày hiện tại
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    val day_hientai = dateFormat.format(Date())

    //Trạng tháy Shopping and Pay
    var button_giohang by remember { mutableStateOf(false) }
    var button_muahang by remember { mutableStateOf(false) }

    //Biến để nhập số lượng
    var so_luong_pay by remember { mutableStateOf("") }
    var so_luong_shopping by remember { mutableStateOf("") }

    //Chuyển từ đạng String -> Int
    var so_luong_pay_Int = so_luong_pay.toIntOrNull() ?: 0
    var so_luong_shopping_Int = so_luong_shopping.toIntOrNull() ?: 0

//    var price_shopping = price?.let { so_luong_shopping_Int?.times(it) }//Phép nhân
//    var price_pay = price?.let { so_luong_pay_Int?.times(it) }//Phép nhân

    val price_shopping = (price ?: 0.0) * so_luong_shopping_Int

    val price_pay = (price ?: 0.0) * so_luong_pay_Int


//    val price_pay_String = price_pay.toString()

//    val price_pay_String = String.format("%.0f", price_pay)


    val revenue = viewModelRevenue.revenueMap[id_sp]
    LaunchedEffect(id_sp) {
        isLoading = true
        if (id_sp != null) {
            viewModelRevenue.fetchRevenue(id_sp)
        }
        isLoading = false
    }
    val so_luong_con = revenue?.so_luong_con
    val so_luong_ban = revenue?.so_luong_ban

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFF5F5F5)),
    ) {
        when {
            isLoading -> { CircularProgressIndicator(modifier = Modifier.align(Alignment.Center)) }
            product != null -> {
                // Nội dung cuộn ở giữa
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 60.dp, bottom = 70.dp)
                        .verticalScroll(rememberScrollState())
                        .background(Color(0xFFF5F5F5))
                        .padding(horizontal = 14.dp)
                ) {
                    // Hình ảnh sản phẩm
                    Item_Product_Img(
                        img_sp_1 = img_sp_1,
                        img_sp_2 = img_sp_2,
                        img_sp_3 = img_sp_3,
                        img_sp_4 = img_sp_4,
                        img_sp_5 = img_sp_5,
                        img_sp_6 = img_sp_6
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Tên sản phẩm
                    Text(
                        text = "$name_sp",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Giá
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "$price_Double VND",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Red
                        )

                        Spacer(modifier = Modifier.width(15.dp))

                        Text(
                            text = "$price_old_Double VND",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color(0xFF5B5A5A),
                            textDecoration = TextDecoration.LineThrough
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Số lượng và đã bán
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Số lượng:",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.width(3.dp))

                        Text(
                            text = "$soluong",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.width(25.dp))

                        Text(
                            text = "Đã bán:",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.width(3.dp))

                        Text(
                            text = "$so_luong_ban",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(20.dp)
                            .clip(RoundedCornerShape(0.dp)),
                        color = Color(0xE9D3D3D3)
                    )

                    Spacer(modifier = Modifier.height(20.dp))


                    // Mô tả
                    Text(
                        text = "Thông số kỹ thuật",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = Color(0xFFD3D3D3)
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "$thongso",
                        fontSize = 15.sp,
                        color = Color.Black,
                        lineHeight = 20.sp
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    // Mô tả
                    Text(
                        text = "Mô tả sản phẩm",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = Color(0xFFD3D3D3)
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "$mota",
                        fontSize = 14.sp,
                        color = Color.Black,
                        lineHeight = 20.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(20.dp)
                            .clip(RoundedCornerShape(0.dp)),
                        color = Color(0xE9D3D3D3)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Mô tả
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                            //.padding(horizontal = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Bình luận - Đánh giá sản phẩm",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            val fullStars = 4
                            val hasHalfStar = true
                            val rating = 4.5 // ví dụ, bạn có thể thay bằng biến

                            repeat(fullStars) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Star",
                                    tint = Color(0xFFFFC107),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            if (hasHalfStar) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Half Star",
                                    tint = Color(0xFFFFC107),
                                    modifier = Modifier.size(16.dp)
                                )
                            }

                            Text(
                                text = " ($rating)",
                                fontSize = 12.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }
                    }
                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = Color(0xFFD3D3D3)
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Item_Comment_Product()
                    Item_Comment_Product()
                    Item_Comment_Product()

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(15.dp)
                            .clip(RoundedCornerShape(0.dp)),
                        color = Color(0xE9D3D3D3)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Mô tả
                    Text(
                        text = "Các sản phẩm tương tự",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = Color(0xFFD3D3D3)
                    )



                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            else -> {
                Text(
                    text = error.ifEmpty { "Không tìm thấy sản phẩm $id_sp" },
                    color = Color.Red,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(16.dp)
                )
            }
        }

        // Header cố định ở trên cùng
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Blue)
                .height(60.dp)
                .padding(horizontal = 8.dp)
                .align(Alignment.TopCenter),
            ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Quay lại", tint = Color.White)
            }
            Text(
                text = "Chi tiết sản phẩm",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 90.dp)
            )
        }

        AnimatedVisibility(
            visible = button_giohang,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it }),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                tonalElevation = 4.dp,
                color = Color.LightGray
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    OutlinedTextField(
                        value = so_luong_shopping,
                        onValueChange = { so_luong_shopping = it },
                        label = { Text("Nhập số lượng") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                    if(isErrorShopping){
                        Text(
                            text = "Hãy nập số lượng.",
                            fontSize = 14.sp,
                            color = Color.Red,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(0.dp)),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Button(
                            onClick = {
                                button_giohang = false
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF212121)),
                            elevation = ButtonDefaults.elevatedButtonElevation(4.dp)
                        ) { Text("Quay lại") }

                        Spacer(modifier = Modifier.width(16.dp))

                        Button(
                            onClick = {

                                if (id_sp == null || so_luong_shopping_Int == null || price_shopping == null) {
                                    isErrorShopping = true
                                    return@Button
                                }
                                isErrorShopping = false
                                isLoading = true
                                CoroutineScope(Dispatchers.IO).launch {
                                    try {
                                        val response = ApiShopping.retrofitShopping.add_shopping(
                                            id_sp = id_sp,
                                            id_acc = id_acc,
                                            so_luong_shopping = so_luong_shopping_Int,
                                            price_shopping = price_shopping,
                                            day_shopping = day_hientai
                                        )

                                        withContext(Dispatchers.Main) {
                                            isLoading = false
                                            if (response.isSuccessful && response.body()?.success == true) {

                                                so_luong_shopping = ""
                                                button_giohang = false
                                                isShopping = true

                                            }
                                        }
                                    } catch (e: Exception) {
                                        withContext(Dispatchers.Main) {
                                            isLoading = false
                                            isErrorShopping = false
                                        }
                                    }

                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF212121))
                        ) {
                            Text("Hoàn tất")
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = button_muahang,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it }),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
        ) {

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                tonalElevation = 4.dp,
                color = Color.LightGray
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    OutlinedTextField(
                        value = so_luong_pay,
                        onValueChange = { so_luong_pay = it },
                        label = { Text("Nhập số lượng") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                    )
                    if(isErrorPay){
                        Text(
                            text = "Hãy nập số lượng",
                            fontSize = 14.sp,
                            color = Color.Red,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(0.dp)),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Button(
                            onClick = { button_muahang = false },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF212121),),
                            elevation = ButtonDefaults.elevatedButtonElevation(4.dp)
                        ) { Text("Quay lại") }

                        Spacer(modifier = Modifier.width(16.dp))

                        Button(
                            onClick = {
                                button_muahang = false
                                if(so_luong_pay != ""){
                                   navController.navigate("Oder_Screen/$id_acc/$id_sp/$so_luong_pay/$price_pay/$id_shopping")
                                }else{
                                    button_muahang = true
                                    isErrorPay = true
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF212121)),
                            elevation = ButtonDefaults.elevatedButtonElevation(4.dp)
                        ) {
                            Text("Hoàn tất")
                        }
                    }
                }
            }
        }


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .height(70.dp)
                .padding(horizontal = 16.dp)
                .align(Alignment.BottomCenter),

            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Nút Giỏ hàng
            Button(
                onClick = {
                    button_giohang = true
                    button_muahang = false
                },
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .padding(end = 8.dp),
                shape = RoundedCornerShape(10.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF212121),
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.elevatedButtonElevation(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Giỏ hàng",
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Giỏ hàng", fontSize = 17.sp)
                }
            }

            // Nút Mua ngay
            Button(
                onClick = {
                    button_muahang = true
                    button_giohang = false
                },
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .padding(start = 8.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF212121),
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.elevatedButtonElevation(4.dp)
            ) {
                Text(text = "Mua ngay", fontSize = 17.sp)
            }
        }

    }

    if (isShopping) {
        Add_Shopping(
            onTimeout = { isShopping = false },
        )
    }
}
