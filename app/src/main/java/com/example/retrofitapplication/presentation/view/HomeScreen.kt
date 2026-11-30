package com.example.retrofitapplication.presentation.view

import android.R.attr.enabled
import android.R.attr.text
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.retrofitapplication.data.ApiService
import com.example.retrofitapplication.data.RetrofitHelper.api
import com.example.retrofitapplication.domain.StudentModel
import com.example.retrofitapplication.presentation.viewModel.StudentViewModel
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(viewModel: StudentViewModel){
    var name by rememberSaveable { mutableStateOf("") }
    var grade by rememberSaveable { mutableStateOf("") }

    val isLoading by viewModel.isAdd.collectAsStateWithLifecycle()


    Column(Modifier.fillMaxSize().background(Color(0xFFF7F8FC)).padding(horizontal = 40.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
       Text("Ваш личный журнал.\nВведите ФИО ученика и его\nоценку",
           Modifier.fillMaxWidth(), color = Color(0xFF202536), fontSize = 21.sp,
           textAlign = TextAlign.Center, lineHeight = 25.sp, fontWeight = FontWeight.Medium)

        Spacer(Modifier.height(28.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = {Text("Введите ФИО ученика:")},
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedLabelColor = Color(0xFF667085),
                unfocusedLabelColor = Color(0xFF667085),
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor = Color.Gray
            )


        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = grade,
            onValueChange = { grade = it },
            label = {Text("Введите оценку:")},
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedLabelColor = Color(0xFF667085),
                unfocusedLabelColor = Color(0xFF667085),
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor = Color.Gray
            )
            )


        Spacer(Modifier.height(20.dp))

        ButtonUI(
            modifier =
            Modifier.height(52.dp).fillMaxWidth(),
            contentColor = Color.White,
            containerColor = Color(0xFF4F5BD5),
            disabledContentColor = Color.White,
            disabledContainerColor = Color(0xFF4F5BD5),
            onClick = {
                if (name.isNotBlank() && grade.isNotBlank() && !isLoading) {

                    viewModel.addStudent(name, grade)
                    {
                        name = ""
                        grade = ""
                    }

                }
            },
            text = {
                if (isLoading) CircularProgressIndicator(
                    Modifier.size(20.dp),
                    color = Color.White
                ) else Text("Сохранить")
            },
            enabled = !isLoading
        )


    }
}