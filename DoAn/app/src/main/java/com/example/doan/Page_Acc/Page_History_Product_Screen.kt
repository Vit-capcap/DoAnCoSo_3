package com.example.doan.Page_Acc

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Page_Acc.Item_History.Item_History_Screen
import com.example.doan.ViewModel.BillViewModel
import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text



@Composable
fun Page_History_Product_Screen(

    id_acc: String,
    navController: NavController,
    viewModelBill: BillViewModel = viewModel()

    ) {

    var search by remember { mutableStateOf("") }//Tìm kếm
    var isSearch by remember { mutableStateOf(true) }//Trạng thái tìm kiếm
    var isNotice by remember { mutableStateOf(false) }//Trạng thái thông báo

    //Tìm ra danh sách Id_bill bằng Id_acc
    val LIST_BILL = viewModelBill.LIST_BILL
    LaunchedEffect(id_acc) { viewModelBill.fun_listidbill(id_acc, "", search) }

    Box(modifier = Modifier.fillMaxSize()) {
        // NỘI DUNG CHÍNH
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Box(modifier = Modifier.fillMaxWidth().padding(start = 70.dp)) {
                            Text(
                                text = "Lịch sử mua hàng",
                                color = Color.White,
                                fontSize = 20.sp
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    backgroundColor = Color.Blue
                )
            }
        ) { padding ->

            if (isNotice) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }

            } else {

                val scrollState = rememberScrollState()

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(scrollState)
                        .background(Color(0xE9D3D3D3)),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth().background(Color(0xFFFFFFFF)),
                        contentAlignment = Alignment.TopCenter // hiển thị phía trên màn hình
                    ) {

                        Row(modifier = Modifier.fillMaxWidth().padding(top = 15.dp, start = 10.dp, end = 10.dp, bottom = 15.dp)) {
                            // TextField for Search
                            OutlinedTextField(
                                value = search,
                                onValueChange = {
                                    search = it
                                    isSearch = it.isNotEmpty()  // Set isSearch true if search text is not empty
                                },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 30.dp),
                                placeholder = { Text("Tìm kiếm", fontSize = 17.sp) },
                                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon", modifier = Modifier.size(30.dp)) },
                                trailingIcon = {
                                    // Clear icon when search text is not empty
                                    if (search.isNotEmpty()) {
                                        IconButton(onClick = {
                                            search = "";
                                            viewModelBill.fun_listidbill(id_acc, "", search)
                                        }) {
                                            Icon(Icons.Default.Clear, contentDescription = "Clear Search", modifier = Modifier.size(24.dp))
                                        }
                                    }
                                },
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true,
                                textStyle = TextStyle(fontSize = 17.sp),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color.DarkGray,
                                    unfocusedBorderColor = Color.DarkGray,
                                    cursorColor = Color.DarkGray
                                )
                            )

                            Button(
                                onClick = { viewModelBill.fun_listidbill(id_acc, "", search) },
                                modifier = Modifier
                                    .padding(start = 16.dp)
                                    .defaultMinSize(minHeight = 54.dp)
                                    .align(Alignment.CenterVertically),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF212121),
                                    contentColor = Color.White
                                )
                            ) { Text(text = "Tìm kiếm", fontSize = 17.sp) }
                        }
                    }

                    Divider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(15.dp)
                            .clip(RoundedCornerShape(0.dp)),
                        color = Color(0xFF0048FF)
                    )

                    Column(
                        modifier = Modifier.fillMaxSize().background(Color(0xE9D3D3D3)),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        LIST_BILL.forEach { id_bill ->
                            Item_History_Screen( id_acc = id_acc, id_bill = id_bill, navController = navController)
                        }
                    }
                }
            }
        }
    }
}


