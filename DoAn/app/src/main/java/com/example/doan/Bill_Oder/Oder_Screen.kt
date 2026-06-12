package com.example.doan.Bill_Oder

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Api.ApiBill
import com.example.doan.Bill_Oder.Item.Item_Information_Product_Oder
import com.example.doan.Bill_Oder.Item.Item_Information_User_Oder
import com.example.doan.Bill_Oder.Item.Item_Oder
import com.example.doan.Notification.Bill.Add_Bill
import com.example.doan.ViewModel.ProductViewModel
import com.example.doan.ViewModel.ShoppingViewModel
import com.example.doan.ViewModel.UserViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Oder_Screen(
    id_acc: String,
    id_sp: String,

    soluong_pay_shopping: String,
    price_pay_shopping: String,

    id_shopping: String,

    navController: NavController,
    viewModelProduct: ProductViewModel = viewModel(),
    viewModelUser: UserViewModel = viewModel(),
    viewModelShopping: ShoppingViewModel = viewModel()
) {

    var showPopup by remember { mutableStateOf(false) }

    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf(false) }


    LaunchedEffect(id_acc, id_sp) {
        isLoading = true
        viewModelUser.fetchUser(id_acc)
        viewModelProduct.fetchProduct(id_sp)
        isLoading = false
    }

    //Lấy thông tin User
    val user = viewModelUser.user
    val email = user?.email
    val phone = user?.phone
    val address = user?.address

    //Lấy thông tin Product
    val product = viewModelProduct.productMap[id_sp]
    val name_sp = product?.name_sp
    val id_type = product?.id_type
    val img_sp = product?.img_sp_1
    val price = product?.price

    //Đổi dạng String -> Double
    val price_pay_shopping = price_pay_shopping.toDouble()
    //Đổi dạng String -> Int
    val soluong_pay_shopping = soluong_pay_shopping.toInt()

    val price_ship = 65000.0

    var price_bill_sp = price_pay_shopping
    val price_total = price_bill_sp?.plus(price_ship)//Phép cộng

    //Thời gian thực
    val currentDate = LocalDate.now()
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val day_mua = currentDate.format(formatter) // Ngày mua là hôm nay
    val day_nhan = currentDate.plusDays(1).format(formatter) // Ngày nhận là sau 1 ngày

    //Chọn phương thức thanh toán
    var selectedOption by remember { mutableStateOf("Tiền mặt") }

    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xE9DEDEDE))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 60.dp, bottom = 70.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp)
                .background(Color(0xE9DEDEDE))

        ) {
            if(email !=null && phone != null && address != null &&
               img_sp != null && name_sp != null && id_sp != null ){
                Item_Information_User_Oder(email = email, phone = phone, address = address)
                Item_Information_Product_Oder(img_sp = img_sp, name_sp = name_sp, id_sp = id_sp, soluong = soluong_pay_shopping.toString(), price = price.toString())

            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 14.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
                    .padding(16.dp)
            ) {
                // Tiêu đề
                Text(
                    text = "Phương thức thanh toán",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Divider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .clip(RoundedCornerShape(2.dp)),
                    color = Color(0xFFB4B4B4)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Tùy chọn thanh toán
                Row(verticalAlignment = Alignment.CenterVertically){
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = selectedOption == "Tiền mặt",
                            onClick = { selectedOption = "Tiền mặt" }
                        )
                        Text(
                            text = "Tiền mặt",
                            fontSize = 15.sp,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(30.dp))

                    Divider(
                        modifier = Modifier
                            .width(1.dp)
                            .height(30.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = Color(0xFFB4B4B4)
                    )

                    Spacer(modifier = Modifier.width(30.dp))

                    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                        RadioButton(
                            selected = selectedOption == "Chuyển khoản",
                            onClick = { selectedOption = "Chuyển khoản" }
                        )
                        Text(
                            text = "Chuyển khoản",
                            fontSize = 15.sp,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                }
            }
            Item_Oder(price_ship = price_ship.toString(), price_bill_sp = price_bill_sp.toString(), price_total = price_total.toString())
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Blue)
                .height(60.dp)
                .padding(horizontal = 8.dp)
                .align(Alignment.TopCenter)
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Quay lại", tint = Color.White)
            }
            Box(
                modifier = Modifier.fillMaxWidth().padding(start = 110.dp)
            ) {
                Text(
                    text = "Thanh Toán",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .height(70.dp)
                .padding(horizontal = 16.dp)
                .align(Alignment.BottomCenter),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End // 👈 Đưa button về bên phải

        ) {
            if (price_total != null) {
                Text(
                    text = "%,.2f VND".format(price_total ?: 0.0),
                    color = Color.Red,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
            Spacer(modifier = Modifier.width(20.dp))

            Button(
                onClick = {

                    if (name_sp == null || img_sp == null || id_type == null || soluong_pay_shopping == null || price == null ||
                        email == null || phone == null || address == null ||
                        price_ship == null || price_bill_sp == null || price_total == null) {
                        println("Kiểm tra thất bại: name_sp=$name_sp, img_sp=$img_sp, id_type=$id_type, soluong=$soluong_pay_shopping, price=$price, email=$email, phone=$phone, address=$address, price_ship=$price_ship, price_bill_sp=$price_bill_sp, price_total=$price_total")
                        return@Button
                    }

                    CoroutineScope(Dispatchers.IO).launch {
                        try {
                            val response = ApiBill.retrofitBill.add_bill(
                                day_mua = day_mua,
                                day_nhan = day_nhan,

                                id_sp = id_sp,
                                name_sp = name_sp,
                                img_sp = img_sp,
                                type_sp = id_type,
                                so_luong = soluong_pay_shopping,
                                price = price,

                                id_acc = id_acc,
                                email = email,
                                phone = phone,
                                address = address,

                                payment_method = selectedOption,
                                price_ship = price_ship,
                                price_sp = price_bill_sp,
                                price_total = price_total

                            )

                            withContext(Dispatchers.Main) {
                                isLoading = false
                                if (response.isSuccessful) {

                                    viewModelShopping.fun_delete_idshopping(id_shopping) { success -> navController.popBackStack() }

//                                    navController.navigate("Page_Home_Screen/$id_acc")

//

                                    showPopup = true


                                }
                            }
//                            if(!response){
//
//                            }
                        } catch (e: Exception) {
                            withContext(Dispatchers.Main) {
                            isLoading = false
//                            error = true
//                            navController.navigate("ErrorScreen")
                        }
                        }
                    }
                },
                modifier = Modifier
                    .height(50.dp)
                    .width(200.dp),
                // 👈 Chiều rộng của button
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                )            ) {
                Text("Thanh Toán",
                    fontSize = 18.sp
                )
            }
        }

        if (showPopup) { Add_Bill(onTimeout = { showPopup = false }) }
    }
}
