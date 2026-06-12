//package com.example.doan.Admin
//
//import android.content.Context
//import android.net.Uri
//import androidx.activity.compose.rememberLauncherForActivityResult
//import androidx.activity.result.contract.ActivityResultContracts
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.border
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.*
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Add
//import androidx.compose.material.icons.filled.Build
//import androidx.compose.material.icons.filled.Edit
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.material.icons.filled.Menu
//import androidx.compose.material.icons.filled.Notifications
//import androidx.compose.material.icons.filled.Person
//import androidx.compose.material.icons.filled.Search
//import androidx.compose.material.icons.filled.Settings
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.core.net.toUri
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.NavController
//import coil.compose.rememberAsyncImagePainter
//import com.example.doan.Api.ApiProduct
//import com.example.doan.Item.Item_ScrollBar_Type
//import com.example.doan.Notification.Bill.Add_Bill
//import com.example.doan.Notification.Product.Add_Product
//import com.example.doan.Page_Home.BottomNavigationItem
//import com.example.doan.ViewModel.TypeProductViewModel
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.launch
//import kotlinx.coroutines.withContext
//import java.io.File
//import java.io.FileOutputStream
//
//@Composable
//fun Fun_Product_Screen(
//    id_acc: String,
//    navController: NavController,
//    viewModelTypeProduct: TypeProductViewModel = viewModel()
//) {
//
//
//
//    val List_IDTYPE = viewModelTypeProduct.List_IDTYPE
//    var selectedItem by remember { mutableStateOf<String?>(null) }
//    LaunchedEffect(Unit) { viewModelTypeProduct.list_id_type() }
//
//    var thongbao by remember { mutableStateOf(false) }
//
//    val validator = Fun_Product_Admin()
//    var isLoading by remember { mutableStateOf(false) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//
//    var name_sp by remember { mutableStateOf("") }
//    var so_luong_sp by remember { mutableStateOf("") }
//    var price_sp by remember { mutableStateOf("") }
//    var price_old_sp by remember { mutableStateOf("") }
//    var xuat_xu_sp by remember { mutableStateOf("") }
//    var mota_sp by remember { mutableStateOf("") }
//    var id_type by remember { mutableStateOf("") }
//    var thongsokythuat_sp by remember { mutableStateOf("") }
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
//    var image1Uri by remember { mutableStateOf<Uri?>(null) }
//    var image2Uri by remember { mutableStateOf<Uri?>(null) }
//    var image3Uri by remember { mutableStateOf<Uri?>(null) }
//    var image4Uri by remember { mutableStateOf<Uri?>(null) }
//    var image5Uri by remember { mutableStateOf<Uri?>(null) }
//    var image6Uri by remember { mutableStateOf<Uri?>(null) }
//
//    val context = LocalContext.current
//
//    val launcher1 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image1Uri = file?.toUri()
//        }
//    }
//    val launcher2 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image2Uri = file?.toUri()
//        }
//    }
//    val launcher3 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image3Uri = file?.toUri()
//        }
//    }
//    val launcher4 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image4Uri = file?.toUri()
//        }
//    }
//    val launcher5 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image5Uri = file?.toUri()
//        }
//    }
//    val launcher6 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            val file = copyUriToInternalStorage(context, it)
//            image6Uri = file?.toUri()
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
//                        text = "Thêm sản phẩm",
//                        modifier = Modifier.fillMaxWidth(),
//                        color = Color.White
//                    )
//                },
//                navigationIcon = {
//                    IconButton(onClick = {}) {
//                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
//                    }
//                }
//            )
//        },
//        bottomBar = {
//            androidx.compose.material.BottomAppBar(
//                modifier = Modifier.height(72.dp),
//                backgroundColor = Color.Blue,
//                contentColor = Color.White
//            ) {
//                BottomNavigation(
//                    modifier = Modifier.padding(top = 5.dp, bottom = 5.dp),
//                    backgroundColor = Color.Blue,
//                    contentColor = Color.White
//                ) {
//                    BottomNavigationItem(
//                        selected = false,
//                        onClick = { navController.navigate("Page_Acc_Screen/$id_acc") },
//                        icon = {
//                            Icon(
//                                Icons.Default.Person,
//                                contentDescription = "Tài Khoản",
//                                modifier = Modifier.size(27.dp)
//                            )
//                        },
//                        label = {
//                            Text(
//                                "Tài Khoản",
//                                color = Color.White,
//                                fontSize = 14.sp
//                            )
//                        },
//                        alwaysShowLabel = true
//                    )
//                    BottomNavigationItem(
//                        selected = false,
//                        onClick = { navController.navigate("Page_Revenue_Screen/$id_acc") },
//                        icon = {
//                            androidx.compose.material.Icon(
//                                Icons.Default.Build,
//                                contentDescription = "Doanh Thu",
//                                modifier = Modifier.size(27.dp)
//                            )
//                        },
//                        label = {
//                            androidx.compose.material.Text(
//                                "Doanh Thu",
//                                color = Color.White,
//                                fontSize = 14.sp
//                            )
//                        },
//                        alwaysShowLabel = true
//                    )
//                    BottomNavigationItem(
//
//                        selected = false,
//                        onClick = {navController.navigate("Fun_Update_Delete_Product_Screen/$id_acc") },//Fun_Update_Delete_Product_Screen
//                        icon = {
//                            androidx.compose.material.Icon(
//                                Icons.Default.Edit,
//                                contentDescription = "Cập Nhật",
//                                modifier = Modifier.size(27.dp)
//                            )
//                        },
//                        label = {
//                            androidx.compose.material.Text(
//                                "Cập Nhật",
//                                color = Color.White,
//                                fontSize = 14.sp
//                            )
//                        },
//                        alwaysShowLabel = true
//                    )
//                    BottomNavigationItem(
//                        selected = false,
//                        onClick = { },
//                        icon = {
//                            androidx.compose.material.Icon(
//                                Icons.Default.Add,
//                                contentDescription = "Add",
//                                modifier = Modifier.size(27.dp)
//                            )
//                        },
//                        label = {
//                            androidx.compose.material.Text(
//                                "Cài đặt",
//                                color = Color.White,
//                                fontSize = 14.sp
//                            )
//                        },
//                        alwaysShowLabel = true
//                    )
//                }
//            }
//        }
//    ) { paddingValues ->
//
//        Column(
//            modifier = Modifier
//                .padding(paddingValues)
//                .fillMaxSize()
//                .padding(10.dp)
//                .verticalScroll(rememberScrollState())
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
//            OutlinedTextField(
//                value = name_sp,
//                onValueChange = {
//                    name_sp = it
//                    nameError = false
//                },
//                label = { Text("Tên sản phẩm") },
//                isError = nameError,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(Color.White),
//                colors = TextFieldDefaults.outlinedTextFieldColors(
//                    focusedBorderColor = Color.Black,
//                    unfocusedBorderColor = Color.Black
//                ),
//                shape = RoundedCornerShape(12.dp)
//            )
//            if (nameError) Text(
//                nameErrorMsg,
//                color = MaterialTheme.colorScheme.error,
//                fontSize = 12.sp
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row{
//                Item_ScrollBar_Type(
//                    List_IDTYPE = List_IDTYPE,
//                    onProductClick = { selected -> selectedItem = selected }
//                )
//
//            }
//            if (selectedItem.isNullOrEmpty()) {
//                Text(
//                    text = "Hãy chọn thể loại",
//                    color = MaterialTheme.colorScheme.error,
//                    fontSize = 12.sp
//                )
//            } else { id_type = selectedItem as String }
//
//            OutlinedTextField(
//                value = so_luong_sp,
//                onValueChange = {
//                    so_luong_sp = it
//                    soluongError = false
//                },
//                label = { Text("Số lượng") },
//                isError = soluongError,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(Color.White),
//                colors = TextFieldDefaults.outlinedTextFieldColors(
//                    focusedBorderColor = Color.Black,
//                    unfocusedBorderColor = Color.Black
//                ),
//                shape = RoundedCornerShape(12.dp), // Viền bo tròn
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//            )
//            if (soluongError) Text(
//                soluongErrorMsg,
//                color = MaterialTheme.colorScheme.error,
//                fontSize = 12.sp
//            )
//
//            OutlinedTextField(
//                value = price_sp,
//                onValueChange = {
//                    price_sp = it
//                    priceError = false
//                },
//                label = { Text("Giá mới") },
//                isError = priceError,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(Color.White),
//                colors = TextFieldDefaults.outlinedTextFieldColors(
//                    focusedBorderColor = Color.Black,
//                    unfocusedBorderColor = Color.Black
//                ),
//                shape = RoundedCornerShape(12.dp),
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//            )
//            if (priceError) Text(
//                priceErrorMsg,
//                color = MaterialTheme.colorScheme.error,
//                fontSize = 12.sp
//            )
//
//            OutlinedTextField(
//                value = price_old_sp,
//                onValueChange = {
//                    price_old_sp = it
//                    priceOldError = false
//                },
//                label = { Text("Giá cũ") },
//                isError = priceOldError,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(Color.White),
//                colors = TextFieldDefaults.outlinedTextFieldColors(
//                    focusedBorderColor = Color.Black,
//                    unfocusedBorderColor = Color.Black
//                ),
//                shape = RoundedCornerShape(12.dp),
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//            )
//            if (priceOldError) Text(
//                priceOldErrorMsg,
//                color = MaterialTheme.colorScheme.error,
//                fontSize = 12.sp
//            )
//
//            OutlinedTextField(
//                value = xuat_xu_sp,
//                onValueChange = {
//                    xuat_xu_sp = it
//                    xuatxuError = false
//                },
//                label = { Text("Xuất xứ") },
//                isError =  xuatxuError,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(Color.White),
//                colors = TextFieldDefaults.outlinedTextFieldColors(
//                    focusedBorderColor = Color.Black,
//                    unfocusedBorderColor = Color.Black
//                ),
//                shape = RoundedCornerShape(12.dp),
//            )
//
//            if (xuatxuError) Text(
//                xuatxuErrorMsg,
//                color = MaterialTheme.colorScheme.error,
//                fontSize = 12.sp
//            )
//
//            OutlinedTextField(
//                value = thongsokythuat_sp,
//                onValueChange = {
//                    thongsokythuat_sp = it
//                    thongsokythuatError = false
//                },
//                label = { Text("Thông số kỹ thuật") },
//                isError =  thongsokythuatError,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(200.dp)
//                    .background(Color.White),
//                colors = TextFieldDefaults.outlinedTextFieldColors(
//                    focusedBorderColor = Color.Black,
//                    unfocusedBorderColor = Color.Black
//                ),
//                shape = RoundedCornerShape(12.dp),
//            )
//
//            if (thongsokythuatError) Text(
//                thongsokythuatErrorMsg,
//                color = MaterialTheme.colorScheme.error,
//                fontSize = 12.sp
//            )
//
//            OutlinedTextField(
//                value = mota_sp,
//                onValueChange = {
//                    mota_sp = it
//                    motaError = false
//                },
//                label = { Text("Thông tin mô tả") },
//                isError =  motaError,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(200.dp)
//                    .background(Color.White),
//                colors = TextFieldDefaults.outlinedTextFieldColors(
//                    focusedBorderColor = Color.Black,
//                    unfocusedBorderColor = Color.Black
//                ),
//                shape = RoundedCornerShape(12.dp),
//            )
//            if (motaError) Text(
//                motaErrorMsg,
//                color = MaterialTheme.colorScheme.error,
//                fontSize = 12.sp
//            )
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            Button(
//                onClick = {
//                    var image1String = image1Uri.toString()
//                    var image2String = image2Uri.toString()
//                    var image3String = image3Uri.toString()
//                    var image4String = image4Uri.toString()
//                    var image5String = image5Uri.toString()
//                    var image6String = image6Uri.toString()
//
//                    if (image1Uri == null || image2Uri == null || image3Uri == null ||
//                        image4Uri == null || image5Uri == null || image6Uri == null) {
//                        errorMessage = "Vui lòng nhập đúng định dạng số cho số lượng và giá."
//                        return@Button
//                    }
//
//                    val isValid = validator.check(
//                        name_sp = name_sp,
//                        so_luong_sp = so_luong_sp,
//                        price_sp = price_sp,
//                        price_old_sp = price_old_sp,
//                        xuat_xu_sp = xuat_xu_sp,
//                        mota_sp = mota_sp,
//                        thongsokythua_sp = thongsokythuat_sp,
//                        image1String = image1String,
//                        image2String = image2String,
//                        image3String = image3String,
//                        image4String = image4String,
//                        image5String = image5String,
//                        image6String = image6String,
//
//                        setNameError = { nameError = it },
//                        setSoluongError = { soluongError = it },
//                        setPriceError = { priceError = it },
//                        setPriceoldError = { priceOldError = it },
//                        setXuatxuError = { xuatxuError = it },
//                        setMotaError = { motaError = it },
//                        setThongsokythuatError = { thongsokythuatError = it },
//
//                        setImg1Error = { img1Error = it },
//                        setImg2Error = { img2Error = it },
//                        setImg3Error = { img3Error = it },
//                        setImg4Error = { img4Error = it },
//                        setImg5Error = { img5Error = it },
//                        setImg6Error = { img6Error = it },
//
//                        setNameErrorMsg = { nameErrorMsg = it },
//                        setSoluongErrorMsg = { soluongErrorMsg = it },
//                        setPriceErrorMsg = { priceErrorMsg = it },
//                        setPriceoldErrorMsg = { priceOldErrorMsg = it },
//                        setXuatxuErrorMsg = { xuatxuErrorMsg = it },
//                        setMotaErrorMsg = { motaErrorMsg = it },
//                        setThongsokythuatErrorMsg = { thongsokythuatErrorMsg = it },
//                    )
//
//                    if (!isValid) return@Button
//
//                    // Chuyển đổi dữ liệu từ String sang số
//                    var soluongspInt = so_luong_sp.toIntOrNull()
//                    var pricespDouble = price_sp.toDoubleOrNull()
//                    var priceoldspDouble = price_old_sp.toDoubleOrNull()
//
//                    // Kiểm tra lỗi định dạng số
//                    if (soluongspInt == null || pricespDouble == null || priceoldspDouble == null) {
//                        errorMessage = "Vui lòng nhập đúng định dạng số cho số lượng và giá."
//                        navController.navigate("ErrorScreen")
//                        return@Button
//                    }
//
//                    isLoading = true
//
//                    CoroutineScope(Dispatchers.IO).launch {
//                        try {
//                            val response = ApiProduct.api.add_product(
//
//                                name_sp = name_sp,
//                                id_type = id_type,
//                                price_sp = pricespDouble!!,
//                                price_old_sp = priceoldspDouble!!,
//                                so_luong_sp = soluongspInt!!,
//                                img1 = image1String,
//                                img2 = image2String,
//                                img3 = image3String,
//                                img4 = image4String,
//                                img5 = image5String,
//                                img6 = image6String,
//                                xuat_su_sp = xuat_xu_sp,
//                                mota_sp = mota_sp,
//                                thongsokythuat_sp = thongsokythuat_sp
//                            )
//
//                            withContext(Dispatchers.Main) {
//                                isLoading = false
//
//                                if (response.isSuccessful) {
//
//                                    thongbao = true
//
//                                    name_sp = ""
//                                    id_type = ""
//                                    price_sp = ""
//                                    price_old_sp = ""
//                                    so_luong_sp = ""
//                                    image1Uri = null
//                                    image2Uri = null
//                                    image3Uri = null
//                                    image4Uri = null
//                                    image5Uri = null
//                                    image6Uri = null
//                                    xuat_xu_sp = ""
//                                    mota_sp = ""
//                                    thongsokythuat_sp = ""
//
//                                }
//                            }
//                        } catch (e: Exception) { }
//                    }
//                },
//                modifier = Modifier.fillMaxWidth().height(50.dp),
//                colors = ButtonDefaults.buttonColors(backgroundColor = Color.Black),
//                shape = RoundedCornerShape(12.dp),
//            ) {
//                Text(
//                    text = "Lưu sản phẩm",
//                    fontSize = 15.sp,
//                    color = Color.White
//                )
//            }
//        }
//        if (thongbao) { Add_Product(onTimeout = { thongbao = false }) }
//    }
//}
//
//@Composable
//fun ImagePickerBox(imageUri: Uri?, isError: Boolean, onClick: () -> Unit) {
//    Box(
//        modifier = Modifier
//            .size(128.dp)
//            .clip(RoundedCornerShape(12.dp))
//            .background(Color.LightGray)
//            .then(
//                if (imageUri == null) Modifier.border(2.dp, Color.Red, RoundedCornerShape(12.dp))
//                else Modifier
//            )
//            .clickable { onClick() },
//        contentAlignment = Alignment.Center
//    ) {
//        if (imageUri != null) {
//            Image(
//                painter = rememberAsyncImagePainter(imageUri),
//                contentDescription = "Ảnh sản phẩm",
//                contentScale = ContentScale.Crop,
//                modifier = Modifier.fillMaxSize()
//            )
//        } else {
//            Text("Chọn ảnh", fontSize = 14.sp, color = Color.DarkGray)
//        }
//    }
//}
//
//fun copyUriToInternalStorage(context: Context, uri: Uri): File? {
//    return try {
//        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
//        val file = File(context.filesDir, "image_${System.currentTimeMillis()}.jpg") // Lưu vào bộ nhớ nội bộ
//        val outputStream = FileOutputStream(file)
//        inputStream.copyTo(outputStream)
//        inputStream.close()
//        outputStream.close()
//        file
//    } catch (e: Exception) {
//        e.printStackTrace()
//        null
//    }
//}
