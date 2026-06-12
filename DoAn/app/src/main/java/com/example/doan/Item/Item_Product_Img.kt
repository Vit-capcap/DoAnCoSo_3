package com.example.doan.Item

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter

@Composable
fun Item_Product_Img(
    img_sp_1: String?,
    img_sp_2: String?,
    img_sp_3: String?,
    img_sp_4: String?,
    img_sp_5: String?,
    img_sp_6: String?
) {

//    val imgUri_1: Uri? = try { img_sp_1?.takeIf { it.isNotBlank() }?.let { Uri.parse(it) }
//    } catch (e: Exception) { null }

//    val imgUri_2: Uri? = try { img_sp_2?.takeIf { it.isNotBlank() }?.let { Uri.parse(it) }
//    } catch (e: Exception) { null }
//
//    val imgUri_3: Uri? = try { img_sp_3?.takeIf { it.isNotBlank() }?.let { Uri.parse(it) }
//    } catch (e: Exception) { null }
//
//    val imgUri_4: Uri? = try { img_sp_4?.takeIf { it.isNotBlank() }?.let { Uri.parse(it) }
//    } catch (e: Exception) { null }
//
//    val imgUri_5: Uri? = try { img_sp_5?.takeIf { it.isNotBlank() }?.let { Uri.parse(it) }
//    } catch (e: Exception) { null }
//
//    val imgUri_6: Uri? = try { img_sp_6?.takeIf { it.isNotBlank() }?.let { Uri.parse(it) }
//    } catch (e: Exception) { null }
    // Chuyển đổi String thành Uri, lọc các giá trị hợp lệ

    val img_sp_1 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp_1"
    val img_sp_2 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp_2"
    val img_sp_3 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp_3"
    val img_sp_4 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp_4"
    val img_sp_5 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp_5"
    val img_sp_6 ="http://10.50.162.33/LapTrinhDiDong_CuoiKy/IMG_Product/$img_sp_6"



    val thumbnailImages = listOfNotNull(
        img_sp_1, img_sp_2, img_sp_3, img_sp_4, img_sp_5, img_sp_6
    )

    // Nếu không có ảnh hợp lệ, sử dụng ảnh mặc định
    val defaultImage = "https://via.placeholder.com/150"
    var selectedImage by remember { mutableStateOf(thumbnailImages.firstOrNull() ?: Uri.parse(defaultImage)) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 14.dp)
            .background(Color(0xE9DEDEDE))


    ) {
        // Ảnh chính sản phẩm
        Image(
            painter = rememberAsyncImagePainter(
                model = selectedImage,
                placeholder = null,
                error = rememberAsyncImagePainter(defaultImage)
            ),
            contentDescription = "Ảnh chính sản phẩm",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.LightGray)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Danh sách ảnh nhỏ
        if (thumbnailImages.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .fillMaxWidth()
                    .padding(end = 10.dp)
            ) {
                thumbnailImages.forEach { imageUri ->
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = imageUri,
                            placeholder = null,
                            error = rememberAsyncImagePainter(defaultImage)
                        ),
                        contentDescription = "Ảnh nhỏ",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .width(105.dp)
                            .height(80.dp)
                            .padding(end = 10.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color.Gray)
                            .clickable { selectedImage = imageUri }
                    )
                }
            }
        } else {
            // Hiển thị thông báo nếu không có ảnh
            Text(
                text = "Không có ảnh sản phẩm",
                color = Color.Gray,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}