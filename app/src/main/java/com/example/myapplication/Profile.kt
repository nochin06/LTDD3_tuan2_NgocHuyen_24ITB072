package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Profile() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDDEEDD)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.weight(1f))

        // 👉 ẢNH ĐẠI DIỆN
        Image(
            painter = painterResource(id = R.drawable.anh),   // lưu ở file app.src.main.res.draw...
            contentDescription = "Profile Image",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Đinh Trần Thị Ngọc Huyền",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E4D3D)
        )

        Text(
            text = "Mã Sinh Viên: 24ITB072",
            fontSize = 18.sp,
            color = Color(0xFF4F6F60)
        )

        Spacer(modifier = Modifier.weight(1f))

        ContactInfo()

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun ContactInfo() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("📞 0941736020", color = Color(0xFF2E4D3D))
        Text("✉ huyendttn24itb@vku.udn.vn", color = Color(0xFF2E4D3D))
    }
}
