package com.example.doan.Admin.Item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.doan.Revenue.Item_Revenue.Space_White

@Composable
fun Item_Topic_Table_Product_Screen(


    navController: NavController

) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
            .background(Color(0xFF212121))
            .padding(10.dp),
    ) {
        Text(
            text = "ID",
            fontSize = 15.sp,
            color = Color.White,

            modifier = Modifier.width(45.dp)
        )
        Space_White()
        Text(
            text = "Loại",
            fontSize = 16.sp,
            color = Color.White,

            modifier = Modifier.width(80.dp)
        )
        Space_White()
        Text(
            text = "Tên sản phẩm",
            fontSize = 16.sp,
            color = Color.White,

            modifier = Modifier.width(145.dp)
        )
        Space_White()
        Text(
            text = "",
            fontSize = 16.sp,
            color = Color.White,
            modifier = Modifier.width(140.dp)
        )
    }
}