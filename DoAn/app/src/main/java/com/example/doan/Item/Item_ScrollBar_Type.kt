package com.example.doan.Item

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.doan.ViewModel.ProductViewModel
import com.example.doan.ViewModel.TypeProductViewModel

@Composable
fun Item_ScrollBar_Type(
    List_IDTYPE: List<String>,
    onProductClick: (String) -> Unit,
    viewModelTypeProduct: TypeProductViewModel = viewModel(),
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    val listState = rememberLazyListState()

    // Nút chính để mở/đóng danh sách
    Box(
        modifier = Modifier
            .width(190.dp)
            .height(40.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF0054FF))
            .clickable { expanded = !expanded },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (selectedIndex != null) {
                val id = List_IDTYPE[selectedIndex!!]
                viewModelTypeProduct.typeMap[id]?.name_type ?: "Đã chọn"
            } else {
                "Chọn thể loại"
            },
            fontSize = 14.sp,
            color = Color.White
        )
    }

    // Danh sách các thể loại (hiện khi expanded = true)
    if (expanded) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .width(250.dp)
                .heightIn(max = 215.dp)
        ) {
            itemsIndexed(List_IDTYPE) { index, id_type ->
                val isSelected = selectedIndex == index
                val colorButton = if (isSelected) Color(0xFF0884E7) else Color(0xFFE0E0E0)

                val type = viewModelTypeProduct.typeMap[id_type]
                var isLoading by remember { mutableStateOf(true) }

                LaunchedEffect(id_type) {
                    isLoading = true
                    viewModelTypeProduct.fun_show_type(id_type)
                    isLoading = false
                }

                val name_type = type?.name_type

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .padding(vertical = 4.dp, horizontal = 8.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable {
                            selectedIndex = index
                            if (name_type != null) {
                                onProductClick(id_type)
                                expanded = false // ✅ Ẩn danh sách sau khi chọn
                            }
                        }
                        .background(colorButton),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = name_type ?: id_type,
                        fontSize = 14.sp,
                        color = if (isSelected) Color.White else Color.Black
                    )
                }
            }
        }
    }
}