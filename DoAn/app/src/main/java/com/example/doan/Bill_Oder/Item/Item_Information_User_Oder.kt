package com.example.doan.Bill_Oder.Item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip

@Composable
fun Item_Information_User_Oder(
    email: String,
    phone: String,
    address: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 14.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(16.dp) // Padding bên trong khung trắng
    ) {
        // Tên người dùng
        Text(
            text = "Thông tin khách hàng",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Divider(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .clip(RoundedCornerShape(2.dp)), // Bo góc để tạo đường tròn
            color = Color(0xFFB4B4B4)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Email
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

        // Số điện thoại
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

        // Địa chỉ
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text = "Địa chỉ: ",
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
    }
}
