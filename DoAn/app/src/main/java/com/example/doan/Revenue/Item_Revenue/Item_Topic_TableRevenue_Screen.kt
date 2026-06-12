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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun Item_Topic_TableRevenue_Screen(
    navController: NavController
) {

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
            .background(Color(0xFF212121))

            .padding(10.dp),
    ) {
        Text(
            text = "Stt",
            fontSize = 16.sp,
            color = Color.White,

            modifier = Modifier.width(25.dp)
        )
        Space_White()
        Text(
            text = "ID",
            fontSize = 15.sp,
            color = Color.White,

            modifier = Modifier.width(55.dp)
        )
        Space_White()
        Text(
            text = "Còn kho",
            fontSize = 16.sp,
            color = Color.White,

            modifier = Modifier.width(65.dp)
        )
        Space_White()
        Text(
            text = "Đã bán",
            fontSize = 16.sp,
            color = Color.White,

            modifier = Modifier.width(65.dp)
        )
        Space_White()
        Text(
            text = "Doanh thu",
            fontSize = 16.sp,
            color = Color.White,

            modifier = Modifier.width(110.dp)
        )
    }
}


