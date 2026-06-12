package com.example.doan.Bill

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
//import com.example.doan.Notification.Bill.Add_Bill
//import com.example.doan.Page_Acc.Item_History.Item_History_Screen
import com.example.doan.ViewModel.BillViewModel
import com.example.doan.generateInvoicePdf
import kotlinx.coroutines.delay

@Composable
fun Bill_Screen(

    id_acc: String,
    id_bill: String,

    navController: NavController,
    viewModelBill: BillViewModel = viewModel()
) {

    var isNotice by remember { mutableStateOf(false) }
    var showPopup by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }



    LaunchedEffect(id_acc, id_bill) {
        isLoading = true
//        viewModelBill.fun_listidbill(id_acc, id_bill, "")
        viewModelBill.fetchBill(id_bill)

        delay(1000) // đợi thêm nếu cần đảm bảo update xong
        isLoading = false
    }

    val bill = viewModelBill.billMap[id_bill]

    val id_bill = bill?.id_bill
    val day_mua = bill?.day_mua
    val day_nhan = bill?.day_nhan

    val id_sp = bill?.id_sp
    val name_sp = bill?.name_sp
    val img_sp = bill?.img_sp
    val type_sp = bill?.type_sp
    val so_luong = bill?.so_luong
    val price = bill?.price

    val id_acc = bill?.id_acc
    val email = bill?.email
    val phone = bill?.phone
    val address = bill?.address

    val paymentMethod = bill?.paymentMethod
    val price_bill_sp = bill?.price_bill_sp
    val price_bill_ship = bill?.price_bill_ship
    val price_total = bill?.price_total

    val price_Double = String.format("%.0f", price)
    val price_bill_sp_Double = String.format("%.0f", price_bill_sp)
    val price_total_Double = String.format("%.0f", price_total)



    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(start = 115.dp),
                    ) {
                        Text("Hóa đơn", color = Color.White, fontSize = 20.sp)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                backgroundColor = Color.Blue
            )
        }
    ) { padding ->
        if (isNotice) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            val scrollState = rememberScrollState()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(scrollState)
                    .background(Color(0xE9D3D3D3)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 20.dp, start = 10.dp, end = 10.dp)
                        //.verticalScroll(scrollState)
                        .clip(RoundedCornerShape(25.dp))
                        .background(Color(0xFFFFFFFF))
                        .padding(16.dp)
                    ,

                ) {
                    //Topic
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .height(100.dp)
                            .clip(RoundedCornerShape(topEnd = 25.dp, topStart = 25.dp))
                            .background(Color(0xFFB4B4B4)),
                        contentAlignment = Alignment.Center // Căn giữa nội dung cả ngang lẫn dọc
                    ){
                        Text(
                            text ="Hóa Đơn",
                            fontSize = 30.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.Black,

                            )

                    }
                    Spacer(modifier = Modifier.height(3.dp))

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .clip(RoundedCornerShape(2.dp)), // Bo góc để tạo đường tròn
                        color = Color(0xFFB4B4B4)
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        text = "Thông tin khác hàng",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(1.dp))


                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .clip(RoundedCornerShape(2.dp)), // Bo góc để tạo đường tròn
                        color = Color(0xFFB4B4B4)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Email:  ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$email",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Số điện thoại:  ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$phone",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Địa chỉ:  ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$address",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(20.dp)
                            .clip(RoundedCornerShape(0.dp)), // Bo góc để tạo đường tròn
                        color = Color(0xFFB4B4B4)
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = "Thông tin hóa đơn",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(2.dp))


                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .clip(RoundedCornerShape(2.dp)), // Bo góc để tạo đường tròn
                        color = Color(0xFFB4B4B4)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Tên sản phẩm:  ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$name_sp",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "ID:  ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$id_sp",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Ngày mua:    ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$day_mua",
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Ngày nhận:   ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$day_nhan",
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Số lượng:      ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$so_luong",
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Đơn giá:         ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$price_Double VND",
                            fontSize = 16.sp,
                            color = Color.Black,
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Tổng tiền sản phẩm:  ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.weight(1f))

                        Text(
                            text = "$price_bill_sp_Double VND",
                            fontSize = 17.sp,
                            color = Color.Black,
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Tổng tiền vận chuyển:  ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.weight(1f))

                        Text(
                            text = "$price_bill_ship VND",
                            fontSize = 17.sp,
                            color = Color.Black,
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "Tổng tiền hóa đơn:  ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.weight(1f))

                        Text(
                            text = "$price_total_Double VND",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(20.dp)
                            .clip(RoundedCornerShape(0.dp)), // Bo góc để tạo đường tròn
                        color = Color(0xFFB4B4B4)
                    )
                    Spacer(modifier = Modifier.height(20.dp),)

                    Column(
                        modifier = Modifier
                            .fillMaxSize(), // Chiếm toàn bộ không gian
                        horizontalAlignment = Alignment.CenterHorizontally, // Căn giữa theo chiều ngang
                        verticalArrangement = Arrangement.Center // Căn giữa theo chiều dọc
                    ) {
                        Text("Cảm ơn quý khách đã mua sản phẩm lỗi này!", fontSize = 18.sp)
                        Spacer(modifier = Modifier.height(6.dp),)
                        Text("ahihi!", fontSize = 18.sp)
                    }


                }

                val context = LocalContext.current

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp), // Thêm padding để nút không chạm vào các cạnh
                    contentAlignment = Alignment.Center // Căn giữa nút trong Box
                ) {
                    Button(
                        onClick = {
                            // Hàm in hóa đơn sẽ được gọi tại đây
                            generateInvoicePdf(context)
                        },
                        modifier = Modifier
                            .fillMaxWidth()  // Chiếm toàn bộ chiều rộng của Box
                            .height(50.dp), // Đặt chiều cao của nút
                        shape = RoundedCornerShape(10.dp), // Hình dạng nút với các góc bo tròn
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.Black, // Màu nền của nút
                            contentColor = Color.White // Màu chữ của nút
                        ),
                        elevation = ButtonDefaults.elevation(
                            defaultElevation = 4.dp, // Độ cao của nút khi được nhấn
                            pressedElevation = 8.dp // Độ cao khi nhấn vào nút
                        )
                    ) {
                        Text(
                            text = "In Hóa Đơn", // Nội dung nút
                            fontSize = 18.sp, // Kích thước chữ
                            fontWeight = FontWeight.Bold // Làm chữ đậm
                        )
                    }
                }

            }
        }

        if (showPopup) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.material3.Card(
                    shape = RoundedCornerShape(15.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(8.dp),
                    modifier = Modifier.padding(32.dp)
                ) {
                    Text(
                        text = "Đang xử lý dữ liệu...",
                        modifier = Modifier.padding(24.dp),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

