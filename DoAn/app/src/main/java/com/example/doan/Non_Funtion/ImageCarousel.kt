package com.example.doan.Non_Funtion

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import com.example.doan.R
import com.google.accompanist.pager.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalPagerApi::class)
@Composable
fun ImageCarousel() {
    val imageList = listOf(
        R.drawable.img_qc_1,
        R.drawable.img_qc_2,
        R.drawable.img_qc_3,
        R.drawable.img_qc_4,
        R.drawable.img_qc_5,
        R.drawable.img_qc_6
    )

    val pagerState = rememberPagerState()
    val coroutineScope = rememberCoroutineScope()

    // Tự động cuộn
    LaunchedEffect(pagerState.currentPage) {
        delay(3000)
        val nextPage = (pagerState.currentPage + 1) % imageList.size
        pagerState.animateScrollToPage(nextPage)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
            .background(Color(0xFF003FB2))
    ) {
        HorizontalPager(
            count = imageList.size,
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            itemSpacing = 0.dp, // Ngăn chặn scroll nửa ảnh
        ) { page ->
            Image(
                painter = painterResource(id = imageList[page]),
                contentDescription = "Banner $page",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
        }

        // Indicator tròn
        HorizontalPagerIndicator(
            pagerState = pagerState,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(8.dp)
        )

        Icon_Fun_Design()
    }
}
