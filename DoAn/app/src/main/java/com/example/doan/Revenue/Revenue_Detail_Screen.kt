package com.example.doan.Revenue

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.doan.Revenue.Item_Revenue.Item_Data_Detail_Screen
import com.example.doan.Revenue.Item_Revenue.Item_Data_Revenue_Screen
import com.example.doan.Revenue.Item_Revenue.Item_Topic_Detail_Screen
import com.example.doan.Revenue.Item_Revenue.Item_Topic_TableRevenue_Screen
import com.example.doan.ViewModel.BillViewModel
import com.example.doan.ViewModel.RevenueViewModel
import com.example.doan.ViewModel.Revenue_CalculateViewModel
import com.example.doan.login_register.Enter_Information_New_User.Funtion_Testing
import kotlinx.coroutines.launch

@Composable
fun Revenue_Detail_Screen(
    id_acc: String,
    navController: NavController,
    viewModelRevenue_Calculate: Revenue_CalculateViewModel = viewModel(),
    viewModelBill: BillViewModel = viewModel(),
    viewModelRevenue: RevenueViewModel = viewModel()

    ) {
    //Lớp chức năng kiểm tra dữ liệu nhập
    val checkData = Fun_Check_Data()

    //Kiểm tra trạng thái tìm kiếm và tìm kiếm gì
    var isSearch by remember { mutableStateOf(false) }//Tìm kếm
    var search by remember { mutableStateOf("") }//Tìm kếm

    //Kiểm tra trạng thái lô và bị lỗi gì
    var isError by remember { mutableStateOf(false) }//Tìm kếm
    var error by remember { mutableStateOf("") }
    var isErrorSearch by remember { mutableStateOf(false) }//Tìm kếm
    var errorsearch by remember { mutableStateOf("") }

    val scaffoldState = rememberScaffoldState()
    val drawerState = scaffoldState.drawerState
    val coroutineScope = rememberCoroutineScope()

    //Giá trị nhập ngày tháng năm
    var day by remember { mutableStateOf("") }
    var month by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }

    //Gán gí trị cho danh sách id, soluong, price (Kết quả của việ tìm kiếm)
    var errorSearchAPI = viewModelRevenue_Calculate.error//Thật chất đây là danh sách Id_Bill (Tìm kiếm)

    var List_IDBILL = viewModelRevenue_Calculate.List_IDBILL//Thật chất đây là danh sách Id_Bill (Tìm kiếm)
    var List_SOLUONG = viewModelRevenue_Calculate.List_SOLUONG
    var List_PRICE = viewModelRevenue_Calculate.List_PRICE


    //Danh sách List All ID_SP ở trong Bill
//    val nqh = viewModel.listIdRevenue
//    LaunchedEffect(Unit) {
//        viewModelRevenue.loadListIdRevenue()
//    }


    //In ta dạnh sách All Id_bill
    val list_allidbill = viewModelBill.list_allidbill
    val list_idrevenue_search = viewModelBill.list_all_idsp_in_bill
    LaunchedEffect(Unit) {
        viewModelBill.listidallbill()
        viewModelBill.list_all_idsp_in_bill()
    }

    //In ra danh sách Id_bill mà có thông tin hợp lệ (Tìm kiếm)
    LaunchedEffect(day, month, year, search) {
        viewModelRevenue_Calculate.fun_search_revenue(day, month, year, search)
    }

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            TopAppBar(
                backgroundColor = Color.Blue,
                contentColor = Color.White,
                title = {
                    Box(modifier = Modifier.padding(start = 60.dp)) {
                        Text("Chi tiết doanh thu", color = Color.White)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                }
            )
        },
        drawerContent = {
            DrawerMenu(id_acc, navController, onClose = {
                coroutineScope.launch { drawerState.close() }
            })
        },
        bottomBar = {
            BottomAppBar(
                contentColor = Color.White,
                backgroundColor = Color.Blue
            ) {

            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                //.verticalScroll(scrollState)//Câu lệnh thanh cuộn
                .background(Color(0xFFD9D9D9))
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(15.dp))
                    .background(Color(0xFFFFFFFF))
                    .padding(10.dp),

            ) {
                Box(
                    modifier = Modifier.padding(top = 10.dp)
                ){
                    Text(
                        text = "Chọn thời gian",
                        fontSize = 18.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold//list_allidbill
                    )
                }
                Divider()

                Spacer(modifier = Modifier.height(5.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    OutlinedTextField(
                        value = day,
                        onValueChange = { day = it },
                        label = { Text("Ngày", fontSize = 15.sp) },
                        placeholder = { Text("dd", fontSize = 15.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        textStyle = TextStyle(fontSize = 16.sp),
                        modifier = Modifier.weight(1f).padding(horizontal = 5.dp),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = month,
                        onValueChange = { month = it },
                        label = { Text("Tháng", fontSize = 15.sp) },
                        placeholder = { Text("mm", fontSize = 15.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        textStyle = TextStyle(fontSize = 16.sp),
                        modifier = Modifier.weight(1f).padding(horizontal = 5.dp),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)

                    )

                    OutlinedTextField(
                        value = year,
                        onValueChange = { year = it },
                        label = { Text("Năm", fontSize = 15.sp) },
                        placeholder = { Text("yyyy", fontSize = 15.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        textStyle = TextStyle(fontSize = 16.sp),
                        modifier = Modifier.weight(1f).padding(horizontal = 5.dp),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)

                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                if(isError){
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(5.dp)
                    ){
                        Text(
                            text = "$error",
                            fontSize = 13.sp,
                            color = Color.Red,
                        )

                    }
                }

                Spacer(modifier = Modifier.height(15.dp))

                Box(
                    modifier = Modifier.padding(top = 10.dp)
                ){
                    Text(
                        text = "Nhập thông tin",
                        fontSize = 18.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )

                }
                Divider()

                Spacer(modifier = Modifier.height(5.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    OutlinedTextField(
                        value = search,
                        onValueChange = {
                            search = it
                            isSearch = it.isNotEmpty() },
                        label = { Text("Tìm kiếm (nhập ID)", fontSize = 15.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        textStyle = TextStyle(fontSize = 16.sp),
                        trailingIcon = {
                            IconButton(onClick = { search = ""; })
                            {
                                Icon(Icons.Default.Clear, contentDescription = "Clear", modifier = Modifier.size(20.dp))
                            }
                        },
                        modifier = Modifier.weight(1f).padding(horizontal = 5.dp),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                if(isErrorSearch){
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(5.dp)
                    ){
                        Text(
                            text = "$errorsearch",
                            fontSize = 13.sp,
                            color = Color.Red,
                        )

                    }
                }

            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    isSearch = true
                    viewModelRevenue_Calculate.fun_search_revenue(day, month, year, search)
                },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFF212121),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(Icons.Default.Search, contentDescription = "Tìm kiếm")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Tìm kiếm", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(10.dp))

//            Composable_Search_RevenueDetail(list_IDSP = list_IDSP, navController = navController)

//            if(isSearch){
//
//                if(day.isNotEmpty() && month.isNotEmpty() && year.isNotEmpty() && search.isNotEmpty()){
//                    if(checkData.check_Day_Month_Year(day, month, year) && (search in list_idrevenue_search)){
//                        isError = false
//                        error = ""
//                        Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
//                    }else if(!checkData.check_Day_Month_Year(day, month, year)){
//                        isError = true
//                        error = "Lội nhập dữ liệu"
//                    } else if(!(search in list_idrevenue_search)){//Câu lệnh kiểm tra Id_sp có trong danh sách hay không
//                        isError = false
//                        error = ""
//                        Composable_SearchNot(id_sp = search)
//                    }
//
//                }else if(day.isNotEmpty() && month.isNotEmpty() && year.isNotEmpty() && !search.isNotEmpty()){
//                    if(checkData.check_Day_Month_Year(day, month, year)){
//                        isError = false
//                        error = ""
//                        Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
//                    }else if(!checkData.check_Day_Month_Year(day, month, year)){
//                        isError = true
//                        error = "Lội nhập dữ liệu"
//                    }
//                }else if(!day.isNotEmpty() && !month.isNotEmpty() && !year.isNotEmpty() && !search.isNotEmpty()){
//                    isError = false
//                    error = ""
//                    Composable_All_RevenueDetail( List_ALLIDBILL = list_allidbill, navController = navController)
//                }
//
//                //Bắt đầu từ đoạn này lôỗi nè
//                else if(!day.isNotEmpty() && !month.isNotEmpty() && !year.isNotEmpty() && search.isNotEmpty()){
//
//                    isError = false
//                    error = ""
//                    if(search in list_idrevenue_search){
//                        Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
//                    }else{
//                        Composable_SearchNot(id_sp = search)
//
//                    }
//
//                }
                //

                if (isSearch) {
                    // Trường hợp 1: Nhập cả day, month, year và search
                    if (day.isNotEmpty() && month.isNotEmpty() && year.isNotEmpty() && search.isNotEmpty()) {
                        if (checkData.check_Day_Month_Year(day, month, year) && (search in list_idrevenue_search)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{
                                Error()
                            }
                        } else if (!checkData.check_Day_Month_Year(day, month, year)) {
                            isError = true
                            error = "Lỗi nhập dữ liệu"
                        } else if (search !in list_idrevenue_search) {
                            isError = false
                            error = ""
                            Composable_SearchNot(id_sp = search)
                        }
                    }
                    // Trường hợp 2: Nhập day, month, year nhưng không nhập search
                    else if (day.isNotEmpty() && month.isNotEmpty() && year.isNotEmpty() && search.isEmpty()) {
                        if (checkData.check_Day_Month_Year(day, month, year)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{
                                Error()
                            }
                        } else if (!checkData.check_Day_Month_Year(day, month, year)) {
                            isError = true
                            error = "Lỗi nhập dữ liệu"
                        }
                    }
                    // Trường hợp 3: Không nhập gì
                    else if (day.isEmpty() && month.isEmpty() && year.isEmpty() && search.isEmpty()) {
                        isError = false
                        error = ""
                        if(errorSearchAPI.isEmpty()){
                            Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                        }else{
                            Error()
                        }                    }
                    // Trường hợp 4: Không nhập day, month, year nhưng nhập search
                    else if (day.isEmpty() && month.isEmpty() && year.isEmpty() && search.isNotEmpty()) {
                        isError = false
                        error = ""
                        if (search in list_idrevenue_search) {
                            Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                        } else {
                            Composable_SearchNot(id_sp = search)
                        }
                    }
                    // Trường hợp 5: Nhập day, không nhập month, year, search
                    else if (day.isNotEmpty() && month.isEmpty() && year.isEmpty() && search.isEmpty()) {

                        if (checkData.check_Day(day)) { // check ngày
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else {
                            isError = true
                            error = "Lỗi nhập dữ liệu ngày"
                        }
                    }
                    // Trường hợp 6: Nhập month, không nhập day, year, search
                    else if (day.isEmpty() && month.isNotEmpty() && year.isEmpty() && search.isEmpty()) {
                        if (checkData.check_Month(month)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else {
                            isError = true
                            error = "Lỗi nhập dữ liệu tháng"
                        }
                    }
                    // Trường hợp 7: Nhập year, không nhập day, month, search
                    else if (day.isEmpty() && month.isEmpty() && year.isNotEmpty() && search.isEmpty()) {
                        if (checkData.check_Year(year)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else {
                            isError = true
                            error = "Lỗi nhập dữ liệu năm"
                        }
                    }
                    // Trường hợp 8: Nhập day, month, không nhập year, search
                    else if (day.isNotEmpty() && month.isNotEmpty() && year.isEmpty() && search.isEmpty()) {
                        if (checkData.check_Day_Month(day, month)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else {
                            isError = true
                            error = "Lỗi nhập dữ liệu Ngày hoặc Tháng"
                        }
                    }
                    // Trường hợp 9: Nhập day, year, không nhập month, search
                    else if (day.isNotEmpty() && month.isEmpty() && year.isNotEmpty() && search.isEmpty()) {
                        if (checkData.check_Day(day) && checkData.check_Year(year)) {
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else {
                            isError = true
                            error = "Lỗi nhập dữ liệu Ngày hoặc Năm"
                        }
                    }
                    // Trường hợp 10: Nhập month, year, không nhập day, search
                    else if (day.isEmpty() && month.isNotEmpty() && year.isNotEmpty() && search.isEmpty()) {
                        if (checkData.check_Month(month) && checkData.check_Year(year)) {
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else {
                            isError = true
                            error = "Lỗi nhập dữ liệu Tháng hoặc Năm"
                        }
                    }
                    // Trường hợp 11: Nhập day, không nhập month, year, nhưng nhập search
                    else if (day.isNotEmpty() && month.isEmpty() && year.isEmpty() && search.isNotEmpty()) {
                        if (checkData.check_Day(day) && (search in list_idrevenue_search)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else if (!checkData.check_Day(day)) {
                            isError = true
                            error = "Lỗi nhập dữ liệu ngày"
                        } else if (!(search in list_idrevenue_search)) {
                            isError = false
                            error = ""
                            Composable_SearchNot(id_sp = search)
                        }
                    }
                    // Trường hợp 12: Nhập month, không nhập day, year, nhưng nhập search
                    else if (day.isEmpty() && month.isNotEmpty() && year.isEmpty() && search.isNotEmpty()) {
                        if (checkData.check_Month(month) && (search in list_idrevenue_search)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else if (!checkData.check_Month(month)) {
                            isError = true
                            error = "Lỗi nhập dữ liệu tháng"
                        } else if (search !in list_idrevenue_search) {
                            isError = false
                            error = ""
                            Composable_SearchNot(id_sp = search)
                        }
                    }
                    // Trường hợp 13: Nhập year, không nhập day, month, nhưng nhập search
                    else if (day.isEmpty() && month.isEmpty() && year.isNotEmpty() && search.isNotEmpty()) {
                        if (checkData.check_Year(year) && (search in list_idrevenue_search)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else if (!checkData.check_Year(year)) {
                            isError = true
                            error = "Lỗi nhập dữ liệu năm"
                        } else if (search !in list_idrevenue_search) {
                            isError = false
                            error = ""
                            Composable_SearchNot(id_sp = search)
                        }
                    }
                    // Trường hợp 14: Nhập day, month, không nhập year, nhưng nhập search
                    else if (day.isNotEmpty() && month.isNotEmpty() && year.isEmpty() && search.isNotEmpty()) {
                        if (checkData.check_Day_Month(day, month) && (search in list_idrevenue_search)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else if (!checkData.check_Day_Month(day, month)) {
                            isError = true
                            error = "Lỗi nhập dữ liệu ngày và tháng"
                        } else if (search !in list_idrevenue_search) {
                            isError = false
                            error = ""
                            Composable_SearchNot(id_sp = search)
                        }
                    }
                    // Trường hợp 15: Nhập day, year, không nhập month, nhưng nhập search
                    else if (day.isNotEmpty() && month.isEmpty() && year.isNotEmpty() && search.isNotEmpty()) {
                        if (checkData.check_Day(day) && checkData.check_Year(year) && (search in list_idrevenue_search)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else if (!checkData.check_Day(day) || !checkData.check_Year(year)) {
                            isError = true
                            error = "Lỗi nhập dữ liệu Ngày hoặc Năm"
                        } else if (search !in list_idrevenue_search) {
                            isError = false
                            error = ""
                            Composable_SearchNot(id_sp = search)
                        }
                    }
                    // Trường hợp 16: Nhập month, year, không nhập day, nhưng nhập search
                    else if (day.isEmpty() && month.isNotEmpty() && year.isNotEmpty() && search.isNotEmpty()) {
                        if (checkData.check_Month(month) && checkData.check_Year(year) && (search in list_idrevenue_search)) {
                            isError = false
                            error = ""
                            if(errorSearchAPI.isEmpty()){
                                Composable_Search_RevenueDetail(List_IDBILL = List_IDBILL, navController = navController)
                            }else{ Error() }
                        } else if (!checkData.check_Month(month) || !checkData.check_Year(year)) {
                            isError = true
                            error = "Lỗi nhập dữ liệu tháng hoặc năm"
                        } else if (search !in list_idrevenue_search) {
                            isError = false
                            error = ""
                            Composable_SearchNot(id_sp = search)
                        }
                    }
                } else {
                    Composable_All_RevenueDetail(List_ALLIDBILL = list_allidbill, navController = navController)
                }
        }
    }
}

@Composable
fun Composable_Search_RevenueDetail(
    List_IDBILL: List<String>,
    navController: NavController
) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE9E0E0E0))
            .verticalScroll(scrollState)) {
        Item_Topic_Detail_Screen(navController = navController)
        List_IDBILL.forEach { id_bill ->
            Item_Data_Detail_Screen(id_bill = id_bill, navController = navController)
        }
    }
}


@Composable
fun Error() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE9E0E0E0))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Không có đơn hàng trong thời gian này",
            fontSize = 25.sp,
            color = Color.Red,

        )
    }
}



@Composable
fun Composable_All_RevenueDetail(
    List_ALLIDBILL: List<String>,
    navController: NavController
) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE9E0E0E0))
            .verticalScroll(scrollState)
//            .padding(10.dp)
    ) {
        Item_Topic_Detail_Screen(navController = navController)
        List_ALLIDBILL.forEach { id_bill ->
            Item_Data_Detail_Screen(id_bill = id_bill, navController = navController)
        }
    }
}

