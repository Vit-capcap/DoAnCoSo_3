package com.example.doan.Bill_Oder.Item

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberImagePainter

@Composable
fun Item_Information_Product_Oder(
    img_sp: String,
    name_sp:String,
    id_sp: String,
    soluong: String,
    price: String
) {

    val img_sp_1 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp"


    val price_Double = String.format("%.0f", price.toDouble())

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
            text = "Thông tin sản phẩm",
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
                    fontWeight = FontWeight.Bold,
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
                        text = "$soluong",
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
                        text = "$price_Double VND",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Red
                    )
                }
            }
        }
    }
}
