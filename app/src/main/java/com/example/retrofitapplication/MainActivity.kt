package com.example.retrofitapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import com.example.retrofitapplication.data.RetrofitHelper
import com.example.retrofitapplication.data.RetrofitHelper.api
import com.example.retrofitapplication.presentation.view.Controller

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            MaterialTheme{
                Controller()
            }
        }
    }
}

