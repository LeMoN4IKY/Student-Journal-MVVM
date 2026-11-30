package com.example.retrofitapplication.presentation.view

import android.R.attr.text
import android.net.http.SslCertificate.restoreState
import android.net.http.SslCertificate.saveState
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.ViewModelFactoryDsl
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.retrofitapplication.data.ApiService
import com.example.retrofitapplication.data.RetrofitHelper
import com.example.retrofitapplication.data.RetrofitHelper.api
import com.example.retrofitapplication.data.StudentRepositoryImpl
import com.example.retrofitapplication.presentation.TwoScreen
import com.example.retrofitapplication.presentation.viewModel.StudentViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Controller(){
    val repository = StudentRepositoryImpl(RetrofitHelper.api)



    val viewModel: StudentViewModel = viewModel(factory = viewModelFactory {
        initializer { StudentViewModel(repository) }
    })// выучить


    val context = LocalContext.current

    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()
    LaunchedEffect(toastMessage) {
        toastMessage?.let { text ->
            Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
            viewModel.clearToast()
        }

    }

    val controller = rememberNavController()

    val step1 by controller.currentBackStackEntryAsState()

    val currentScreen = step1?.destination?.route


    val students by viewModel.students.collectAsStateWithLifecycle()
    val sizeList = students.size




    Scaffold(

        topBar = {
            if (currentScreen=="TwoScreen"){
                CenterAlignedTopAppBar(
                    navigationIcon = {
                        Button(onClick = {controller.popBackStack()},modifier = Modifier.height(40.dp).width(40.dp),
                            contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp),
                            shape = RoundedCornerShape(15.dp), colors = ButtonDefaults.buttonColors(
                                contentColor = Color.Blue,
                                containerColor = Color(0xFFEBEBFB)
                            )
                        ) { Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )}

                    },
                    title = { Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically){
                        Box(modifier = Modifier.size(30.dp).clip(RoundedCornerShape(10.dp)).background(Color.Blue),
                            contentAlignment = Alignment.Center)
                        {
                            Icon(
                                imageVector = Icons.Default.School,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }


                        Spacer(Modifier.width(5.dp))
                        Column() {
                            Text("Список учеников", fontSize = 20.sp, fontWeight = FontWeight.Medium, lineHeight = 10.sp)

                            Text("Всего: $sizeList студентов", color = Color.Gray, fontSize = 12.sp, lineHeight = 5.sp, fontWeight = FontWeight.Medium)
                        }
                    } },
                    actions = {
                        Button(onClick = {},modifier = Modifier.height(40.dp).width(40.dp),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(15.dp), colors = ButtonDefaults.buttonColors(
                                contentColor = Color.Black,
                                containerColor = Color(0xFFEBEBFB)
                            )
                        ) { Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )}

                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White
                    )
                )
            }
        },
        bottomBar = {
            Column() {
                HorizontalDivider(Modifier.fillMaxWidth(), color = Color(0xFFE2E4E9), thickness = 1.dp)
                NavigationBar(
                    containerColor = Color(0xFFF7F8FC),
                    modifier = Modifier.height(100.dp)
                )
                {
                    NavigationBarItem(
                        selected = currentScreen == "Home",
                        onClick = { controller.navigate("Home"){
                         popUpTo(controller.graph.startDestinationId){
                             saveState = true // «Запомни, на чём я остановился».
                         }
                            launchSingleTop = true //«Не плоди дубликаты».
                            restoreState = true // «Верни всё как было».
                        } },
                        icon = { Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(25.dp)
                        ) },
                        label = {Text("Главная")},
                        colors = NavigationBarItemDefaults.colors(
                            selectedTextColor = Color(0xFF4350BA),
                            unselectedIconColor = Color(0xFF667085),
                            indicatorColor = Color(0xFFE8EBFF)

                            )
                    )


                    NavigationBarItem(
                        selected = currentScreen == "TwoScreen",
                        onClick = { controller.navigate("TwoScreen"){
                            popUpTo(controller.graph.startDestinationId){
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        } },
                        icon = { Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(25.dp)) },
                        label = {
                            Text("Второй экран")
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedTextColor = Color(0xFF4350BA),
                            unselectedIconColor = Color(0xFF667085),
                            indicatorColor = Color(0xFFE8EBFF)

                        )
                    )
                }
            }
        }
    )
    {innerPadding ->
        NavHost(
            navController = controller,
            startDestination = "Home",
            modifier = Modifier.padding(innerPadding)
        ){
            composable("Home") {
                HomeScreen(viewModel = viewModel)
            }

            composable(route = "TwoScreen") {
                TwoScreen(viewModel = viewModel)
            }
        }

    }
}