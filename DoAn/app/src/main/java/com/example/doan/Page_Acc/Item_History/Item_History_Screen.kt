package com.example.doan.Page_Acc.Item_History

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import com.example.doan.ViewModel.BillViewModel
import com.example.doan.ViewModel.ProductViewModel
import kotlinx.coroutines.delay

@Composable
fun Item_History_Screen(
    id_acc: String,
    id_bill: String,

    navController: NavController,
    viewModelBill: BillViewModel = viewModel(),

    ) {
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        isLoading = true
        viewModelBill.fetchBill(id_bill)
//        viewModel.fun_show_DataBill(id_bill)
        isLoading = false
    }



    val bill = viewModelBill.billMap[id_bill]
    val error = viewModelBill.error


//    //Giá trị được gán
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

//    val count = bill?.count
//    val list_id_bill = bill?.list_id_billprice_Double

    val price_total_Double = String.format("%.0f", price_total)

    val img_sp_1 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp"


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(Color.White)
            .padding(12.dp)
            .clickable {
                // Chuyển sang trang chi tiết sản phẩm
                navController.navigate("Bill_Screen/$id_acc/$id_bill")
            }
    ) {
        // Tiêu đề
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = "$day_mua",
                fontSize = 15.sp,
                color = Color.DarkGray
            )
        }


        Divider(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .clip(RoundedCornerShape(2.dp)),
            color = Color(0xFFB4B4B4)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Hình ảnh + thông tin sản phẩm
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = rememberImagePainter(img_sp_1), // Thay bằng link ảnh thực tế
                contentDescription = "Ảnh sản phẩm",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color.LightGray)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "$name_sp",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row {
                    Text(
                        text = "ID:  ",
                        fontSize = 15.sp,
                        color = Color.DarkGray
                    )
                    Text(
                        text = "$id_sp",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                }
                Row {
                    Text(
                        text = "Số lượng:  ",
                        fontSize = 15.sp,
                        color = Color.DarkGray
                    )
                    Text(
                        text = "$so_luong",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                }
                Row {
                    Text(
                        text = "Đơn giá:  ",
                        fontSize = 15.sp,
                        color = Color.DarkGray
                    )
                    Text(
                        text = "$price_total_Double VND",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Red
                    )
                }
            }
        }
    }
}