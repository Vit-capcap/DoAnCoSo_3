package com.example.doan.Bill_Oder.Item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Item_Oder(
    price_ship: String,
    price_bill_sp: String,
    price_total: String
) {

    val price_ship_Double = String.format("%.0f", price_ship.toDouble())
    val price_bill_sp_Double = String.format("%.0f", price_bill_sp.toDouble())
    val price_total_Double = String.format("%.0f", price_total.toDouble())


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
            text = "Chi tiết thanh toán",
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

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Tổng tiền vận chuyển",
                    fontSize = 15.sp,
                    color = Color.DarkGray
                )
                Text(
                    text = "Tổng tiền sản phẩm",
                    fontSize = 15.sp,
                    color = Color.DarkGray
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = androidx.compose.ui.Alignment.End
            ) {
                Text(
                    text = "$price_ship_Double VND",
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Text(
                    text = "$price_bill_sp_Double VND",
                    fontSize = 16.sp,
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))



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
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Tổng thanh toán",
                fontSize = 15.sp,
                color = Color.DarkGray,
                )

            Text(
                text = "$price_total_Double VND",
                fontSize = 17.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,

                modifier = Modifier.weight(1f),
                textAlign = androidx.compose.ui.text.style.TextAlign.End
            )
        }
    }
}
