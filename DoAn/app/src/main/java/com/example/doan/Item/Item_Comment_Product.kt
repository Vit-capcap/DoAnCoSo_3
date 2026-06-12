package com.example.doan.Item

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter

@Composable
fun Item_Comment_Product() {
    val avatarUrl = "https://i.imgur.com/avatar.jpg" // Đường dẫn ảnh hợp lệ
    val userName = "Nguyễn Quốc Hoàng"
    val rating = 4
    val comment = "Sản phẩm chất lượng, giao hàng nhanh chóng, nhu ngu ngu ngu ."
    val time = "20/10/2023"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .background(Color(0xFFFFFFFF), shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        // Avatar người dùng
        Image(
            painter = rememberAsyncImagePainter(avatarUrl),
            contentDescription = "User Avatar",
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = userName,
                    fontSize = 16.sp,
                    color = Color.Black,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = time,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            // Đánh giá sao
            Row(verticalAlignment = Alignment.CenterVertically) {
                val fullStars = rating.toInt()
                val hasHalfStar = (rating - fullStars) >= 0.5
                repeat(fullStars) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Star",
                        tint = Color(0xFFFFC107),
                        modifier = Modifier.size(16.dp)
                    )
                }
                if (hasHalfStar) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Half Star",
                        tint = Color(0xFFFFC107),
                        modifier = Modifier.size(16.dp)
                    )
                }

                Text(
                    text = " (${rating})",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(start = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Nội dung bình luận
            Text(
                text = comment,
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }
    }
}
