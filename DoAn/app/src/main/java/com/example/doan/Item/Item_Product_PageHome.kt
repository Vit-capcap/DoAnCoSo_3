package com.example.doan.Item

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.doan.ViewModel.ProductViewModel
import androidx.compose.foundation.clickable
import androidx.compose.ui.text.style.TextDecoration
import androidx.navigation.NavController
import com.example.doan.ViewModel.RevenueViewModel

@Composable
fun Item_Product_PageHome(
    id_acc: String,
    id_sp: String,
    navController: NavController,
    viewModelProduct: ProductViewModel = viewModel(),
    viewModelRevenue: RevenueViewModel = viewModel()
) {

    val error = viewModelProduct.error
    var isLoading by remember { mutableStateOf(true) }

    val product = viewModelProduct.productMap[id_sp]
    LaunchedEffect(id_sp) {
        isLoading = true
        viewModelProduct.fetchProduct(id_sp)
        isLoading = false
    }
    val img_sp_1 = product?.img_sp_1 ?: ""

    val img_sp ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp_1"


    val revenue = viewModelRevenue.revenueMap[id_sp]
    LaunchedEffect(id_sp) {
        isLoading = true
        viewModelRevenue.fetchRevenue(id_sp)
        isLoading = false
    }
    val so_luong_con = revenue?.so_luong_con
    val so_luong_ban = revenue?.so_luong_ban

    when {
        isLoading -> {
            Text("Đang tải sản phẩm...", modifier = Modifier.padding(16.dp))
        }

        product != null -> {
            Column(
                modifier = Modifier
                    .width(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
                    .clickable {
                        navController.navigate(
                            "Page_Product_Screen/$id_acc/$id_sp"
                        )
                    }
                    .padding(12.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter(
                        model = img_sp ?: "",
                        placeholder = null,
                        error = null
                    ),
                    contentDescription = product.name_sp,
                    modifier = Modifier
                        .height(120.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = product.name_sp ?: "Tên sản phẩm",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    maxLines = 2
                )

                Row(
                    modifier = Modifier.fillMaxWidth()
                ){
                    Text(
                        text = "%,d₫".format(product.price?.toInt() ?: 0),
                        color = Color.Red,
                        fontSize = 15.sp
                    )
                    Spacer(modifier = Modifier.width(5.dp))

                    Text(
                        text = "%,d₫".format(product.price_old?.toInt() ?: 0),
                        fontSize = 12.sp,
                        color = Color(0xFF5B5A5A),
                        textDecoration = TextDecoration.LineThrough
                    )
                }

                Text(
                    text = "Đánh giá: ${product.rating ?: "?"} ⭐",
                    fontSize = 12.sp
                )

                Text(
                    text = "Đã bán: $so_luong_ban",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        else -> {
            Text(
                text = error.ifEmpty { "Không tìm thấy sản phẩm $id_sp" },
                color = Color.Red,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}