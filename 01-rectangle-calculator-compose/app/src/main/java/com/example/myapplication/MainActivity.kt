package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HinhChuNhatApp()
        }
    }
}

@Composable
fun HinhChuNhatApp() {

    var chieuDai by remember {
        mutableStateOf("")
    }

    var chieuRong by remember {
        mutableStateOf("")
    }

    var ketQua by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "HÌNH CHỮ NHẬT"
        )

        OutlinedTextField(
            value = chieuDai,
            onValueChange = {
                chieuDai = it
            },
            label = {
                Text("Nhập chiều dài")
            }
        )

        OutlinedTextField(
            value = chieuRong,
            onValueChange = {
                chieuRong = it
            },
            label = {
                Text("Nhập chiều rộng")
            },
            modifier = Modifier.padding(top = 10.dp)
        )

        Button(
            onClick = {

                val dai = chieuDai.toDoubleOrNull()
                val rong = chieuRong.toDoubleOrNull()

                if (dai != null && rong != null) {

                    val chuVi = (dai + rong) * 2
                    val dienTich = dai * rong

                    ketQua = "Chu vi: $chuVi\nDiện tích: $dienTich"

                } else {

                    ketQua = "Vui lòng nhập đúng số!"

                }
            },
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Text("TÍNH TOÁN")
        }

        Text(
            text = ketQua,
            modifier = Modifier.padding(top = 20.dp)
        )
    }
}