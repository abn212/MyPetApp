package com.example.mypet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PetAppScreen()
        }
    }
}

@Composable
fun PetAppScreen() {
    var actionText by remember { mutableStateOf("待机中...") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "这是萌宠的位置（后续换成动画）", fontSize = 14.sp)
        
        Spacer(modifier = Modifier.height(20.dp))

        // 用一个方块代替萌宠
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(Color(0xFFE8F0FF))
                .clickable { actionText = "被戳了一下，招手中..." },
            contentAlignment = Alignment.Center
        ) {
            Text(text = "🐾 宠物", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "当前状态: $actionText", fontSize = 18.sp, color = Color.Blue)

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = { actionText = "开始跳舞！" }) {
            Text("命令它跳舞")
        }
    }
}
