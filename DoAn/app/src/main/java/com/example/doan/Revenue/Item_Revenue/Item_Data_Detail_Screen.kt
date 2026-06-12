package com.example.doan.Revenue.Item_Revenue

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Data.Data.Bill
import com.example.doan.ViewModel.BillViewModel
import com.example.doan.ViewModel.RevenueViewModel

@Composable
fun Item_Data_Detail_Screen(
    id_bill: String,
    navController: NavController,
    viewModel: BillViewModel = viewModel(),
    ) {

    var isLoading by remember { mutableStateOf(true) }


    // Gọi API khi id_sp thay đổi
    LaunchedEffect(id_bill) {
        isLoading = true
        viewModel.fetchBill(id_bill)
        isLoading = false
    }

    // Lấy dữ liệu revenue từ Map
    val bill = viewModel.billMap[id_bill]

    val id_sp = bill?.id_sp ?: 0
    val soluongban = bill?.so_luong ?: 0
    val ngaymua = bill?.day_mua ?: 0
    val dongia = bill?.price_bill_sp ?: 0

//    val dongia_Double = String.format("%.0f", dongia)

    Row(
        modifier = Modifier
            .background(Color.LightGray)
            .padding(10.dp)
    ) {

        Text(
            text = "$id_sp",
            fontSize = 15.sp,
            color = Color.Black,

            modifier = Modifier.width(45.dp)
        )
        Space_White()
        Text(
            text = "$soluongban",
            fontSize = 16.sp,
            color = Color.Black,
            modifier = Modifier.width(65.dp)
        )
        Space_White()
        Text(
            text = "$ngaymua",
            fontSize = 16.sp,
            color = Color.Black,

            modifier = Modifier.width(110.dp)
        )
        Space_White()
        Text(
            text = "$dongia",
            fontSize = 16.sp,
            color = Color.Black,
            modifier = Modifier.width(115.dp)
        )
    }
}


