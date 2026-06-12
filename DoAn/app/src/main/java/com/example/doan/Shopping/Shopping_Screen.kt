package com.example.doan.Shopping

import androidx.compose.runtime.Composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Shopping.Item.Item_Shopping_Screen
import com.example.doan.ViewModel.ShoppingViewModel

@Composable
fun Shopping_Screen(
    id_acc: String,
    navController: NavController,
    viewModelShopping: ShoppingViewModel = viewModel()
) {
    val LIST_ID_SHOPPING = viewModelShopping.LIST_ID_SHOPPING
    LaunchedEffect(id_acc) {
        viewModelShopping.fun_listidshopping(id_acc, "")
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // NỘI DUNG CHÍNH
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 70.dp),
                            //contentAlignment = Alignment.Center //Câu lệnh điịnh dạng chữ vào giữa
                        ) {
                            Text(
                                text = "Giỏ hàng của bạn",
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

            val scrollState = rememberScrollState()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(scrollState)
                    .background(Color(0xE9D3D3D3))
                    .padding(15.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LIST_ID_SHOPPING.forEach { id_shopping ->
                    Item_Shopping_Screen(id_acc = id_acc, id_shopping = id_shopping, navController = navController)
                }
            }
        }
    }
}