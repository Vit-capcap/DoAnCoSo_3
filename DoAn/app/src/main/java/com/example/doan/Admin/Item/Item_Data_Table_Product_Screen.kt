package com.example.doan.Admin.Item

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import com.example.doan.Revenue.Item_Revenue.Space_White
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Api.ApiProduct
import com.example.doan.Api.ApiSearch_PageUpdate_Admin
import com.example.doan.Data.Data.Bill
import com.example.doan.ViewModel.BillViewModel
import com.example.doan.ViewModel.ProductViewModel
import com.example.doan.ViewModel.RevenueViewModel
import com.example.doan.ViewModel.TypeProductViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun Item_Data_Table_Product_Screen(

    stt: Int,
    id_sp: String,
    navController: NavController,
    viewModelProduct: ProductViewModel = viewModel(),
    viewModelType: TypeProductViewModel = viewModel()
) {
    var isLoading by remember { mutableStateOf(true) }

    var isDelete by remember { mutableStateOf(false) }

    LaunchedEffect(id_sp) {
        isLoading = true
        viewModelProduct.fetchProduct(id_sp)
        isLoading = false
    }

    val product = viewModelProduct.productMap[id_sp]


    val id_sp_main = product?.id_sp ?: ""
    val name_sp = product?.name_sp ?: ""
    val id_type = product?.id_type ?: ""

    LaunchedEffect(id_type) {
        isLoading = true
        viewModelType.fun_show_type(id_type)
        isLoading = false
    }

    val type = viewModelType.typeMap[id_type]
    val name_type = type?.name_type ?: ""

    var error_DELETE_ADMIN = viewModelProduct.error_DELETE_ADMIN


    if(isDelete){

    }else{
        Row(
            modifier = Modifier
                .background(if(stt % 2 == 0)  Color.LightGray else  Color.White)
                .padding(10.dp)
        ) {

            Text(
                text = id_sp,
                fontSize = 15.sp,
                color = Color.Black,

                modifier = Modifier.width(45.dp)
            )
            Space_White()
            Text(
                text = name_type,
                fontSize = 16.sp,
                color = Color.Black,
                modifier = Modifier.width(80.dp)
            )
            Space_White()
            Text(
                text = name_sp,
                fontSize = 16.sp,
                color = Color.Black,

                modifier = Modifier.width(145.dp)
            )
            Space_White()

            Row(
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                // Nút Update
                Button(
                    onClick = { navController.navigate("Fun_Update_Product_Screen/$id_sp")},
                    modifier = Modifier.size(30.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF212121)
                    ),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Update",
                        tint = Color.White
                    )
                }

                // Nút Xóa
                Button(
                    onClick = {},
                    modifier = Modifier.size(30.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF212121)
                    ),
                    contentPadding = PaddingValues(0.dp)

                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Delete",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

