package com.example.doan.Non_Funtion


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.doan.R

data class IconItem(val name: String, val iconResId: Int)

val iconList = listOf(
    IconItem("Laptop", R.drawable.img_qc_4),
    IconItem("Điện thoại", R.drawable.img_qc_4),
    IconItem("Máy ảnh", R.drawable.img_qc_4),
    IconItem("TV", R.drawable.img_qc_4),
    IconItem("Loa", R.drawable.img_qc_4),
    IconItem("Tai nghe", R.drawable.img_qc_4),
    IconItem("Máy in", R.drawable.img_qc_4),
    IconItem("Bàn phím", R.drawable.img_qc_4),
    IconItem("Chuột", R.drawable.img_qc_4),
    IconItem("Đồng hồ", R.drawable.img_qc_4),
    IconItem("Phụ kiện", R.drawable.img_qc_4),
    IconItem("Khác", R.drawable.img_qc_4)
)

@Composable
fun Icon_Fun_Design() {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
            .background(Color(0x958DCBFD))
            .padding(top = 10.dp)

          //  .height(100.dp)
    ) {
        items(iconList) { item ->
            Column(
                modifier = Modifier
                    .width(80.dp)
                   // .clip(RoundedCornerShape(12.dp))
                    //.background(Color(0xFFDEA0A0))

                    .padding(5.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = item.iconResId),
                    contentDescription = item.name,
                    modifier = Modifier
                        .size(55.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFE0E0E0))

                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.name,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    maxLines = 2
                )
            }
        }
    }
}
