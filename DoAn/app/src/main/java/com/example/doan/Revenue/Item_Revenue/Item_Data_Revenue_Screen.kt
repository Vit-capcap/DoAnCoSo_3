package com.example.doan.Revenue.Item_Revenue

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.ViewModel.RevenueViewModel

@Composable
fun Item_Data_Revenue_Screen(
    id_sp : String,
    navController: NavController,
    viewModelRevenue: RevenueViewModel = viewModel(),

    ) {

    var isLoading by remember { mutableStateOf(true) }

    // Gọi API khi id_sp thay đổi
    LaunchedEffect(id_sp) {
        isLoading = true
        viewModelRevenue.fetchRevenue(id_sp)
        isLoading = false
    }

    // Lấy dữ liệu revenue từ Map
    val revenue = viewModelRevenue.revenueMap[id_sp]

    val stt = revenue?.stt_revenue ?: 0
    val id_sp_revenue = revenue?.id_sp ?: ""
    val so_luong_ban = revenue?.so_luong_ban ?: 0
    val so_luong_con = revenue?.so_luong_con ?: 0
    val price_sp = revenue?.price_sp ?: 0.0
    val price_total = revenue?.price_total ?: 0.0

    val price_total_Double = String.format("%.0f", price_total)

    var color_white by remember { mutableStateOf("White") }

    if(stt % 2 == 0){
        Data_White(stt = stt, id_sp = id_sp, so_luong_con = so_luong_con.toString(), so_luong_ban = so_luong_ban.toString(), price_total_Double = price_total_Double)
    }else{
        Data_LightGray(stt = stt, id_sp = id_sp, so_luong_con = so_luong_con.toString(), so_luong_ban = so_luong_ban.toString(), price_total_Double = price_total_Double)

    }
}


@Composable
fun Data_White(
    stt: Int,
    id_sp: String,
    so_luong_con: String,
    so_luong_ban: String,
    price_total_Double: String
){
    Row(modifier = Modifier.background(Color.White).padding(10.dp),
    ) {
        Text(
            text = "$stt",
            fontSize = 15.sp,
            modifier = Modifier.width(25.dp)
        )
        Space_LightGray()
        Text(
            text = "$id_sp",
            fontSize = 15.sp,
            modifier = Modifier.width(55.dp)
        )

        Space_LightGray()

        Text(
            text = "$so_luong_con",
            fontSize = 15.sp,
            modifier = Modifier.width(65.dp)
        )
        Space_LightGray()
        Text(
            text = "$so_luong_ban",
            fontSize = 15.sp,
            modifier = Modifier.width(65.dp)
        )
        Space_LightGray()

        Text(
            text = "$price_total_Double",
            fontSize = 15.sp,
            modifier = Modifier.width(110.dp)
        )
    }
}
@Composable
fun Data_LightGray(
    stt: Int,
    id_sp: String,
    so_luong_con: String,
    so_luong_ban: String,
    price_total_Double: String
){
    Row(modifier = Modifier.background(Color.LightGray).padding(10.dp),
    ) {
        Text(
            text = "$stt",
            fontSize = 15.sp,
            modifier = Modifier.width(25.dp)
        )
        Space_White()
        Text(
            text = "$id_sp",
            fontSize = 15.sp,
            modifier = Modifier.width(55.dp)
        )

        Space_White()

        Text(
            text = "$so_luong_con",
            fontSize = 15.sp,
            modifier = Modifier.width(65.dp)
        )
        Space_White()
        Text(
            text = "$so_luong_ban",
            fontSize = 15.sp,
            modifier = Modifier.width(65.dp)
        )
        Space_White()

        Text(
            text = "$price_total_Double",
            fontSize = 15.sp,
            modifier = Modifier.width(110.dp)
        )

    }
}

@Composable
fun Space_White(){
    Spacer(modifier = Modifier.width(8.dp))
    Spacer(modifier = Modifier.height(20.dp).width(1.dp).background(Color.White))
    Spacer(modifier = Modifier.width(8.dp))
}

@Composable
fun Space_LightGray(){
    Spacer(modifier = Modifier.width(8.dp))
    Spacer(modifier = Modifier.height(20.dp).width(1.dp).background(Color.LightGray))
    Spacer(modifier = Modifier.width(8.dp))
}

