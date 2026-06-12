package com.example.doan.Shopping.Item

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberImagePainter
import com.example.doan.ViewModel.ProductViewModel
import com.example.doan.ViewModel.ShoppingViewModel
import com.example.doan.ViewModel.UserViewModel

@Composable
fun Item_Shopping_Screen(

    id_acc: String,
    id_shopping: String,

    navController: NavController,
    viewModelShopping: ShoppingViewModel = viewModel(),
    viewModelUser: UserViewModel = viewModel(),
    viewModelProduct: ProductViewModel = viewModel()

) {

    //Trạng thái xóa
    var isDelete by remember { mutableStateOf(false) }

    //Lấy danh sách id_shopping
    val shopping = viewModelShopping.shoppingMap[id_shopping]
    LaunchedEffect(id_acc, id_shopping) {
        viewModelShopping.fetchShopping(id_acc, id_shopping)
    }
    //Lấy các giá trị trong shopping
    val id_sp = shopping?.id_sp
    val soluong_shopping = shopping?.soluong_shopping
    val price_shopping = shopping?.price_shopping ?: 0.0
    val day_shopping = shopping?.day_shopping ?: ""
    val price_shopping_Double = String.format("%.0f", price_shopping)

    //Lấy giá trị của Product
    LaunchedEffect(id_sp) {
        if (id_sp != null) {
            viewModelProduct.fetchProduct(id_sp)
        }
    }
    val product = viewModelProduct.productMap[id_sp]

    val name_sp = product?.name_sp
    val img_sp = product?.img_sp_1
    val price = product?.price
    val price_old = product?.price_old

    val img_sp_1 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp"


    val price_Double = String.format("%.0f", price)
    val price_old_Double = String.format("%.0f", price_old)


    if(isDelete){ }else{
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 14.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White)
                .padding(top = 12.dp, start = 12.dp, end = 12.dp, bottom = 5.dp)
        ) {
            Row{
                Button(
                    onClick = {
                        viewModelShopping.fun_delete_idshopping(id_shopping) { success ->
                            if (success) {
                                isDelete = true
                                //navController.popBackStack() // hoặc reload danh sách nếu bạn có
                            }
                        }
                    },
                    modifier = Modifier
                        .size(width = 28.dp, height = 20.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF212121),
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Xóa",
                        modifier = Modifier.size(14.dp)
                    )
                }


                Text(
                    text = "$day_shopping",
                    fontSize = 15.sp,
                    color = Color.DarkGray,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth(Alignment.End)
                )
            }


            Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = Color(0xFFB4B4B4)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = rememberImagePainter(img_sp_1),
                    contentDescription = "Ảnh sản phẩm",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .height(105.dp)
                        .width(120.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color.LightGray)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "$name_sp",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Row {
                        Text(
                            text = "Số lượng: ",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$soluong_shopping",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )
                    }
                    Row {
                        Text(
                            text = "$price_Double VND",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.width(9.dp))

                        Text(
                            text = "$price_old_Double VND",
                            fontSize = 13.sp,
                            color = Color.DarkGray,
                            textDecoration = TextDecoration.LineThrough
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Đơn giá:",
                            fontSize = 15.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$price_shopping_Double VND",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Red
                        )
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth()){
                Button(
                    onClick = {
                        navController.navigate("Page_Product_Screen/$id_acc/$id_sp")
                    },
                    modifier = Modifier
                        .defaultMinSize(minHeight = 35.dp)
                        .width(180.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF212121),
                        contentColor = Color.White
                    )
                ) { androidx.compose.material.Text("Thông tin", fontSize = 15.sp) }

                Spacer(modifier = Modifier.width(10.dp))

                Button(
                    onClick = {
                        navController.navigate("Oder_Screen/$id_acc/$id_sp/$soluong_shopping/$price_shopping_Double/$id_shopping")
                    },
                    modifier = Modifier
                        .width(180.dp)
                        .defaultMinSize(minHeight = 35.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF212121),
                        contentColor = Color.White
                    )
                ) {
                    androidx.compose.material.Text("Thanh toán", fontSize = 15.sp)
                }
            }
        }
    }
}
