//package com.example.doan.Admin
//
//import androidx.activity.compose.rememberLauncherForActivityResult
//import androidx.activity.result.contract.ActivityResultContracts
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.*
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.ArrowBack
//import androidx.compose.material3.OutlinedTextFieldDefaults
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.TextStyle
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.core.net.toUri
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.NavController
//import com.example.doan.ViewModel.ProductViewModel
//import com.example.doan.ViewModel.RevenueViewModel
//import com.example.doan.ViewModel.TypeProductViewModel
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.launch
//import kotlinx.coroutines.withContext
//import java.lang.String.format
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.ui.text.input.KeyboardType
//import com.example.doan.Api.ApiSearch_PageUpdate_Admin
//import com.example.doan.Notification.Product.Update_Product
//
//
//@Composable
//fun Fun_Update_Product_Screen(
//    id_sp: String,
//    navController: NavController,
//    viewModelTypeProduct: TypeProductViewModel = viewModel(),
//    viewModelProduct: ProductViewModel = viewModel(),
//    viewModelRevenue: RevenueViewModel = viewModel()
//
//) {
//
//    var isUpdate by remember { mutableStateOf(true) }
//
//    var isLoading by remember { mutableStateOf(true) }
//    //Hiển thị thng tin sản phẩm
//    LaunchedEffect(id_sp) {
//        isLoading = true
//        viewModelProduct.fetchProduct(id_sp)
//        isLoading = false
//    }
//    val product = viewModelProduct.productMap[id_sp]
//    var id_sp = product?.id_sp ?: ""
//    var id_type = product?.id_type ?: ""
//    var name_sp = product?.name_sp ?: ""
//    var soluong = product?.soluong ?: 0
//    var xuat_su = product?.xuat_su ?: ""
//    var price = product?.price ?: 0.0
//    var price_old = product?.price_old ?: 0.0
//    var img_sp_1 = product?.img_sp_1 ?: ""
//    var img_sp_2 = product?.img_sp_2 ?: ""
//    var img_sp_3 = product?.img_sp_3 ?: ""
//    var img_sp_4 = product?.img_sp_4 ?: ""
//    var img_sp_5 = product?.img_sp_5 ?: ""
//    var img_sp_6 = product?.img_sp_6 ?: ""
//    var thongsokythuat_sp = product?.thongsokythuat_sp ?: ""
//    var mota_sp = product?.mota_sp ?: ""
//    var rating = product?.rating?: 0.0
//
//    //Hiển thị Name_Type
//    LaunchedEffect(id_type) {
//        isLoading = true
//        viewModelTypeProduct.fun_show_type(id_type)
//        isLoading = false
//    }
//    var type = viewModelTypeProduct.typeMap[id_type]
//    var name_type = type?.name_type ?: ""
//
//    //Hiển thị dang sách sa phẩm
//    val List_IDTYPE = viewModelTypeProduct.List_IDTYPE
//    LaunchedEffect(Unit) { viewModelTypeProduct.list_id_type() }
//
//    //Hiển thị số lượng đã bán
//    val revenue = viewModelRevenue.revenueMap[id_sp]
//    LaunchedEffect(id_sp) {
//        isLoading = true
//        viewModelRevenue.fetchRevenue(id_sp)
//        isLoading = false
//    }
//    val so_luong_ban = revenue?.so_luong_ban ?: 0
//
//
//    var price_sp_Double = format("%,d VND", price.toInt())
//    var price_old_sp_Double = format("%,d VND", price_old.toInt())
//
//
//    var selectedItem by remember { mutableStateOf<String?>(null) }
//
//    var thongbao by remember { mutableStateOf(false) }
//
//    val validator = Fun_Product_Admin()
////    var isLoading by remember { mutableStateOf(false) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//
////    var name_sp by remember { mutableStateOf("") }
////    var so_luong_sp by remember { mutableStateOf("") }
////    var price_sp by remember { mutableStateOf("") }
////    var price_old_sp by remember { mutableStateOf("") }
////    var xuat_xu_sp by remember { mutableStateOf("") }
////    var mota_sp by remember { mutableStateOf("") }
////    var id_type by remember { mutableStateOf("") }
////    var thongsokythuat_sp by remember { mutableStateOf("") }
//
//    var nameError by remember { mutableStateOf(false) }
//    var soluongError by remember { mutableStateOf(false) }
//    var priceError by remember { mutableStateOf(false) }
//    var priceOldError by remember { mutableStateOf(false) }
//    var xuatxuError by remember { mutableStateOf(false) }
//    var motaError by remember { mutableStateOf(false) }
//    var thongsokythuatError by remember { mutableStateOf(false) }
//
//    var img1Error by remember { mutableStateOf(false) }
//    var img2Error by remember { mutableStateOf(false) }
//    var img3Error by remember { mutableStateOf(false) }
//    var img4Error by remember { mutableStateOf(false) }
//    var img5Error by remember { mutableStateOf(false) }
//    var img6Error by remember { mutableStateOf(false) }
//
//    var nameErrorMsg by remember { mutableStateOf("") }
//    var soluongErrorMsg by remember { mutableStateOf("") }
//    var priceErrorMsg by remember { mutableStateOf("") }
//    var priceOldErrorMsg by remember { mutableStateOf("") }
//    var xuatxuErrorMsg by remember { mutableStateOf("") }
//    var motaErrorMsg by remember { mutableStateOf("") }
//    var thongsokythuatErrorMsg by remember { mutableStateOf("") }
//
//    var image1Uri = img_sp_1.toUri()
//    var image2Uri = img_sp_2.toUri()
//    var image3Uri = img_sp_3.toUri()
//    var image4Uri = img_sp_4.toUri()
//    var image5Uri = img_sp_5.toUri()
//    var image6Uri = img_sp_6.toUri()
//
//    var price_Double = String.format("%.0f", price)
//    var price_old_Double = String.format("%.0f", price_old)
//
//
//    val context = LocalContext.current
//
//    val launcher1 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image1Uri = file?.toUri()!!
//        }
//    }
//    val launcher2 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image2Uri = file?.toUri()!!
//        }
//    }
//    val launcher3 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image3Uri = file?.toUri()!!
//        }
//    }
//    val launcher4 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image4Uri = file?.toUri()!!
//        }
//    }
//    val launcher5 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image5Uri = file?.toUri()!!
//        }
//    }
//    val launcher6 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image6Uri = file?.toUri()!!
//        }
//    }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                backgroundColor = Color.Blue,
//                contentColor = Color.White,
//                title = {
//                    Text(
//                        text = "Thông tin sản phẩm",
//                        modifier = Modifier.fillMaxWidth().padding(start = 70.dp),
//                        color = Color.White,
//                        fontSize = 17.sp
//                    )
//                },
//                navigationIcon = {
//                    IconButton(onClick = { navController.popBackStack() }) {
//                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
//                    }
//                }
//            )
//        },
//    ) { paddingValues ->
//
//        Column(
//            modifier = Modifier
//                .padding(paddingValues)
//                .fillMaxSize()
//                .padding(10.dp)
//                .verticalScroll(rememberScrollState()),
//            horizontalAlignment = Alignment.CenterHorizontally
//
//        ) {
//
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
//                ImagePickerBox(image1Uri, img1Error) { launcher1.launch("image/*") }
//                ImagePickerBox(image2Uri, img2Error) { launcher2.launch("image/*") }
//                ImagePickerBox(image3Uri, img3Error) { launcher3.launch("image/*") }
//            }
//
//            Spacer(modifier = Modifier.height(10.dp))
//
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
//                ImagePickerBox(image4Uri, img4Error) { launcher4.launch("image/*") }
//                ImagePickerBox(image5Uri, img5Error) { launcher5.launch("image/*") }
//                ImagePickerBox(image6Uri, img6Error) { launcher6.launch("image/*") }
//            }
//
//            Spacer(modifier = Modifier.height(10.dp))
//
//            Edit_Product_Admin(
//                label = "ID sản phẩm",
//                value = id_sp,
//                isEditing = isUpdate,
//                isError = nameError,
//                errorString = nameErrorMsg,
//                onValueChange = { name_sp = it; nameError = false }
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Edit_Product_Admin(
//                label = "Tên sản phẩm",
//                value = name_sp,
//                isEditing = isUpdate,
//                isError = nameError,
//                errorString = nameErrorMsg,
//                onValueChange = { name_sp = it; nameError = false }
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Edit_Product_Admin(
//                label = "Thể loại",
//                value = name_type,
//                isEditing = false,
//                isError = false,
//                errorString = "",
//                onValueChange = {}
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
//                Edit_Product_Admin(
//                    label = "Số lượng còn",
//                    value = soluong.toString(),
//                    isEditing = isUpdate,
//                    isError = soluongError,
//                    errorString = soluongErrorMsg,
//                    onValueChange = { },// soluong = it; soluongError = false
//                    modifier = Modifier.weight(1f),
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//                )
//
//                Spacer(modifier = Modifier.width(8.dp))
//
//                Edit_Product_Admin(
//                    label = "Đã bán",
//                    value = so_luong_ban.toString(),
//                    isEditing = false,
//                    isError = false,
//                    errorString = "",
//                    onValueChange = {},
//                    modifier = Modifier.weight(1f),
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//                )
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Edit_Product_Admin(
//                label = "Giá mới",
//                value = price_Double,
//                isEditing = isUpdate,
//                isError = priceError,
//                errorString = priceErrorMsg,
//                onValueChange = { price_Double = it; priceError = false },//price_Double = it; priceError = false
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Edit_Product_Admin(
//                label = "Giá cũ",
//                value = price_old_Double,
//                isEditing = isUpdate,
//                isError = priceOldError,
//                errorString = priceOldErrorMsg,
//                onValueChange = {price_old_Double = it; priceError = false  },//price_old = it; priceOldError = false
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Edit_Product_Admin(
//                label = "Xuất xứ",
//                value = xuat_su,
//                isEditing = isUpdate,
//                isError = xuatxuError,
//                errorString = xuatxuErrorMsg,
//                onValueChange = { xuat_su = it; xuatxuError = false }
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Edit_Product_Admin(
//                label = "Thông số kỹ thuật",
//                value = thongsokythuat_sp,
//                isEditing = isUpdate,
//                isError = thongsokythuatError,
//                errorString = thongsokythuatErrorMsg,
//                onValueChange = { thongsokythuat_sp = it; thongsokythuatError = false }
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Edit_Product_Admin(
//                label = "Thông tin mô tả",
//                value = mota_sp,
//                isEditing = isUpdate,
//                isError = motaError,
//                errorString = motaErrorMsg,
//                onValueChange = { mota_sp = it; motaError = false }
//            )
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            Button(
//                onClick = {
//                    if (isUpdate) {
//                        isUpdate = false
//                    } else {
//                        isUpdate = true
//
//                        val isValid = validator.check(
//                            name_sp = name_sp,
//                            so_luong_sp = soluong.toString(),
//                            price_sp = price.toString(),
//                            price_old_sp = price_old.toString(),
//                            xuat_xu_sp = xuat_su,
//                            mota_sp = mota_sp,
//                            thongsokythua_sp = thongsokythuat_sp,
//                            image1String = img_sp_1?.toString() ?: "",
//                            image2String = img_sp_2?.toString() ?: "",
//                            image3String = img_sp_3?.toString() ?: "",
//                            image4String = img_sp_4?.toString() ?: "",
//                            image5String = img_sp_5?.toString() ?: "",
//                            image6String = img_sp_6?.toString() ?: "",
//                            setNameError = { nameError = it },
//                            setSoluongError = { soluongError = it },
//                            setPriceError = { priceError = it },
//                            setPriceoldError = { priceOldError = it },
//                            setXuatxuError = { xuatxuError = it },
//                            setMotaError = { motaError = it },
//                            setThongsokythuatError = { thongsokythuatError = it },
//                            setImg1Error = { img1Error = it },
//                            setImg2Error = { img2Error = it },
//                            setImg3Error = { img3Error = it },
//                            setImg4Error = { img4Error = it },
//                            setImg5Error = { img5Error = it },
//                            setImg6Error = { img6Error = it },
//                            setNameErrorMsg = { nameErrorMsg = it },
//                            setSoluongErrorMsg = { soluongErrorMsg = it },
//                            setPriceErrorMsg = { priceErrorMsg = it },
//                            setPriceoldErrorMsg = { priceOldErrorMsg = it },
//                            setXuatxuErrorMsg = { xuatxuErrorMsg = it },
//                            setMotaErrorMsg = { motaErrorMsg = it },
//                            setThongsokythuatErrorMsg = { thongsokythuatErrorMsg = it }
//                        )
//
//                        if (isValid) {
//                            isLoading = true
//                            CoroutineScope(Dispatchers.IO).launch {
//                                try {
//                                    val response = ApiSearch_PageUpdate_Admin.retrofitSearchUpdateAdmin.update_product(
//                                        id_sp = id_sp,
//                                        name_sp = name_sp,
//                                        price_sp = price,
//                                        price_old_sp = price_old,
//                                        so_luong_sp = soluong,
//                                        img1 = img_sp_1?.toString() ?: "",
//                                        img2 = img_sp_2?.toString() ?: "",
//                                        img3 = img_sp_3?.toString() ?: "",
//                                        img4 = img_sp_4?.toString() ?: "",
//                                        img5 = img_sp_5?.toString() ?: "",
//                                        img6 = img_sp_6?.toString() ?: "",
//                                        xuat_su_sp = xuat_su,
//                                        mota_sp = mota_sp,
//                                        thongsokythuat_sp = thongsokythuat_sp
//                                    )
//
//                                    withContext(Dispatchers.Main) {
//                                        isLoading = false
//                                        if (response.isSuccessful) {
//                                            thongbao = true
//                                        }
//                                    }
//                                } catch (e: Exception) {
//                                    withContext(Dispatchers.Main) {
//                                        isLoading = false
//                                    }
//                                }
//                            }
//                        }
//                    }
//                },
//                modifier = Modifier
//                    .height(45.dp)
//                    .width(250.dp),
//                shape = RoundedCornerShape(10.dp),
//                colors = ButtonDefaults.buttonColors(
//                   // containerColor = Color(0xFF212121),
//                    contentColor = Color.White
//                )
//            ) {
//                Text(
//                    text = if (isUpdate) "Chỉnh sửa" else "Lưu",
//                    color = Color.White,
//                    fontSize = 17.sp
//                )
//            }
//
//            Spacer(modifier = Modifier.height(10.dp))
//
//            if (thongbao) {
//                Update_Product(onTimeout = { thongbao = false })
//            }
//        }
//    }
//}
//
//@Composable
//fun Edit_Product_Admin(
//    label: String,
//    value: String,
//    isEditing: Boolean,
//    isError: Boolean,
//    errorString: String,
//    onValueChange: (String) -> Unit,
//    modifier: Modifier = Modifier.fillMaxWidth(),
//    keyboardOptions: KeyboardOptions = KeyboardOptions.Default
//) {
//    OutlinedTextField(
//        value = value,
//        onValueChange = onValueChange,
//        modifier = modifier.background(Color.White),
//        label = { Text(label) },
//        textStyle = TextStyle(fontSize = 19.sp),
//        readOnly = isEditing,
//        isError = isError,
//        colors = OutlinedTextFieldDefaults.colors(
//            focusedBorderColor = Color(0xFF0066FF),
//            unfocusedBorderColor = Color.LightGray,
//            focusedLabelColor = Color(0xFF0066FF),
//            cursorColor = Color(0xFF0066FF),
//            focusedTextColor = Color.Black,
//            unfocusedTextColor = Color.Black,
//            focusedContainerColor = Color.White,
//            unfocusedContainerColor = Color.White,
//            errorBorderColor = Color.Red,
//            errorLabelColor = Color.Red
//        ),
//        shape = RoundedCornerShape(12.dp),
//        keyboardOptions = keyboardOptions
//    )
//    if (isError) {
//        Text(
//            text = errorString,
//            color = Color.Red,
//            fontSize = 12.sp,
//            modifier = Modifier.padding(top = 4.dp)
//        )
//    }
//}
//
////if (isUpdate) {
////    androidx.compose.material3.Button(
////        onClick = { isUpdate = false },
////        modifier = Modifier.height(45.dp).width(250.dp),
////        shape = RoundedCornerShape(10.dp),
////        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
////            containerColor = Color(0xFF212121),
////            contentColor = Color.White
////        )
////    ) {
////        Text("Chỉnh sửa", color = Color.White, fontSize = 17.sp)
////    }
////} else {
////    androidx.compose.material3.Button(
////        onClick = {
////            isUpdate = true
////
////            var image1String = image1Uri.toString()
////            var image2String = image2Uri.toString()
////            var image3String = image3Uri.toString()
////            var image4String = image4Uri.toString()
////            var image5String = image5Uri.toString()
////            var image6String = image6Uri.toString()
////
////            if (image1Uri == null || image2Uri == null || image3Uri == null ||
////                image4Uri == null || image5Uri == null || image6Uri == null) {
////                errorMessage = "Vui lòng nhập đúng định dạng số cho số lượng và giá."
////                return@Button
////            }
////
////            val isValid = validator.check(
////                name_sp = name_sp,
////                so_luong_sp = soluong.toString(),
////                price_sp = price.toString(),
////                price_old_sp = price_old.toString(),
////                xuat_xu_sp = xuat_su,
////                mota_sp = mota_sp,
////                thongsokythua_sp = thongsokythuat_sp,
////
////                image1String = image1String,
////                image2String = image2String,
////                image3String = image3String,
////                image4String = image4String,
////                image5String = image5String,
////                image6String = image6String,
////
////                setNameError = { nameError = it },
////                setSoluongError = { soluongError = it },
////                setPriceError = { priceError = it },
////                setPriceoldError = { priceOldError = it },
////                setXuatxuError = { xuatxuError = it },
////                setMotaError = { motaError = it },
////                setThongsokythuatError = { thongsokythuatError = it },
////
////                setImg1Error = { img1Error = it },
////                setImg2Error = { img2Error = it },
////                setImg3Error = { img3Error = it },
////                setImg4Error = { img4Error = it },
////                setImg5Error = { img5Error = it },
////                setImg6Error = { img6Error = it },
////
////                setNameErrorMsg = { nameErrorMsg = it },
////                setSoluongErrorMsg = { soluongErrorMsg = it },
////                setPriceErrorMsg = { priceErrorMsg = it },
////                setPriceoldErrorMsg = { priceOldErrorMsg = it },
////                setXuatxuErrorMsg = { xuatxuErrorMsg = it },
////                setMotaErrorMsg = { motaErrorMsg = it },
////                setThongsokythuatErrorMsg = { thongsokythuatErrorMsg = it },
////            )
////
////            if (!isValid) return@Button
////
////            if (isValid) {
////                isLoading = true
////                CoroutineScope(Dispatchers.IO).launch {
////                    try {
////                        val response = ApiSearch_PageUpdate_Admin.retrofitSearchUpdateAdmin.update_product(
////                            id_sp = id_sp,
////                            name_sp = name_sp,
////                            price_sp = price,
////                            price_old_sp = price_old,
////                            so_luong_sp = soluong,
////                            img1 = image1String,
////                            img2 = image2String,
////                            img3 = image3String,
////                            img4 = image4String,
////                            img5 = image5String,
////                            img6 = image6String,
////                            xuat_su_sp = xuat_su,
////                            mota_sp = mota_sp,
////                            thongsokythuat_sp = thongsokythuat_sp
////                        )
////
////                        withContext(Dispatchers.Main) {
////                            isLoading = false
////
////                            if (response.isSuccessful) {
////
////                                thongbao = true
////
////
////                            }
////                        }
////                    } catch (e: Exception) { }
////                }
////            }
////        },
////        modifier = Modifier.height(45.dp).width(250.dp),
////        shape = RoundedCornerShape(10.dp),
////        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
////            containerColor = Color(0xFF212121),
////            contentColor = Color.White
////        )
////    ) {
////        Text("Lưu", color = Color.White, fontSize = 17.sp)
////    }
////}
////Spacer(modifier = Modifier.height(10.dp))
////
////
////}