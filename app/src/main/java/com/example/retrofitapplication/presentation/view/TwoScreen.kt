package com.example.retrofitapplication.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key.Companion.F
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.retrofitapplication.domain.FilterStudentsUseCase
import com.example.retrofitapplication.domain.StudentModel
import com.example.retrofitapplication.presentation.view.ButtonUI
import com.example.retrofitapplication.presentation.viewModel.StudentViewModel

@Composable
fun TwoScreen(
    viewModel: StudentViewModel,

) {
    val ListStudent by viewModel.students.collectAsStateWithLifecycle()
    val DelID by viewModel.deleteID.collectAsStateWithLifecycle()
    val isLoad by viewModel.isLoading.collectAsStateWithLifecycle()
    val isUpdating by viewModel.isUpdating.collectAsStateWithLifecycle()

    val color = listOf(
        Color(0xFF9FA8DA),
        Color(0xFF81D4FA),
        Color(0xFFA5D6A7),
        Color(0xFFFFCC80)
    )

    var selectStudent by remember { mutableStateOf<StudentModel?>(null) }
    var selectGrade by remember { mutableStateOf("") }
    var sortedList by remember { mutableStateOf("Все") }
    var dropMenu by rememberSaveable { mutableStateOf(false) }
    var searchStudent by rememberSaveable { mutableStateOf("") }

    val filterUsecases = remember { FilterStudentsUseCase() }
    val chooseList = filterUsecases.filter(ListStudent, searchStudent, sortedList)

    val isRefreshing by viewModel.isRefreshing.collectAsStateWithLifecycle()



    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (!isLoad) {


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = searchStudent,
                    onValueChange = { searchStudent = it },
                    placeholder = { Text("Поиск по ученикам...", lineHeight = 12.sp, fontSize = 13.sp) },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    textStyle = TextStyle(fontSize = 13.sp, lineHeight = 13.sp),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.Black
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(47.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF1F1FA),
                        unfocusedContainerColor = Color(0xFFF1F1FA)
                    )
                )

                Spacer(Modifier.width(10.dp))

                Box {
                    Button(
                        onClick = { dropMenu = true },
                        modifier = Modifier
                            .height(40.dp)
                            .width(120.dp),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 3.dp, vertical = 0.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFDBDCFA),
                            contentColor = Color.Blue
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.FilterAlt,
                            contentDescription = null,
                            tint = Color.Blue,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(5.dp))
                        Text("Фильтры", color = Color.Blue)
                    }

                    DropdownMenu(
                        expanded = dropMenu,
                        onDismissRequest = { dropMenu = false }
                    ) {
                        listOf("Все", "Отличники (5)", "По алфавиту").forEach { value ->
                            DropdownMenuItem(
                                text = { Text(value) },
                                onClick = {
                                    sortedList = value
                                    dropMenu = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            Row(
                Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFEAEBFD)),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row {
                    Icon(
                        imageVector = Icons.Default.Groups,
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.size(30.dp)
                    )
                    Column { }
                }

                VerticalDivider(modifier = Modifier.fillMaxHeight(), thickness = 1.dp)

                Row {
                    Icon(
                        imageVector = Icons.Default.BarChart,
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.size(30.dp)
                    )
                    Column { }
                }

                VerticalDivider(modifier = Modifier.fillMaxHeight(), thickness = 1.dp)

                Row {
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.size(30.dp)
                    )
                    Column { }
                }
            }

            Spacer(Modifier.height(10.dp))

            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = { viewModel.refreshStudents() },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {

                LazyColumn(
                    Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    items(chooseList, { it.id ?: 0 }) { value ->
                        val bgColor = color[(value.id ?: 0) % color.size]
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .clip(RoundedCornerShape(15.dp))
                                .border(1.dp, color = Color.LightGray, RoundedCornerShape(15.dp))
                                .padding(horizontal = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(bgColor), contentAlignment = Alignment.Center
                            ) {
                                if (value.title.isNotBlank()) {
                                    Text(
                                        value.title.trim().take(1).uppercase(),
                                        color = Color.White
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text(
                                    "Ученик - ${value.title}",
                                    color = Color.Black,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    lineHeight = 16.sp
                                )
                                Text(
                                    "Оценки - ${value.body}",
                                    color = Color.LightGray,
                                    fontSize = 10.sp,
                                    maxLines = 1,
                                    lineHeight = 16.sp
                                )
                            }
                            ButtonUI(
                                onClick = {
                                    selectStudent = value
                                    selectGrade = value.body
                                },
                                contentColor = Color.Blue,
                                containerColor = Color(0xFFEBEBFB),
                                disabledContentColor = Color.White,
                                disabledContainerColor = Color(0xFFEBEBFB),
                                enabled = true,
                                text = {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = null,
                                        tint = Color.Blue,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(Modifier.width(3.dp))
                                    Text("Изменить")
                                },
                                modifier = Modifier
                                    .height(28.dp)
                                    .width(100.dp),
                                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            ButtonUI(
                                onClick = {
                                    value.id?.let { id ->
                                        viewModel.deleteStudent(id)
                                    }
                                },
                                containerColor = Color(0xFFF8E0E1),
                                contentColor = Color.Red,
                                disabledContentColor = Color.Red,
                                disabledContainerColor = Color(0xFFF8E0E1),
                                enabled = DelID == null,
                                text = {
                                    if (DelID == value.id) {
                                        CircularProgressIndicator(
                                            Modifier.size(10.dp),
                                            color = Color.White,
                                            strokeWidth = 2.dp
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = null,
                                            tint = Color.Red,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Spacer(Modifier.width(3.dp))
                                        Text("Удалить", color = Color.Red)
                                    }
                                },
                                modifier = Modifier
                                    .height(28.dp)
                                    .width(100.dp),
                                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
                            )
                        }
                    }
                }

            }
            selectStudent?.let { student ->
                AlertDialog(
                    onDismissRequest = { if (!isUpdating) { selectStudent = null; selectGrade = "" } },
                    title = { Text("Изменить оценку") },
                    text = {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Выберите оценку", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                                listOf("2", "3", "4", "5").forEach { grade ->
                                    Button(
                                        onClick = { selectGrade = grade },
                                        modifier = Modifier.size(50.dp),
                                        contentPadding = PaddingValues(0.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(2.dp, color = Color.LightGray),
                                        colors = ButtonDefaults.buttonColors(
                                            contentColor = Color.Black,
                                            containerColor = if (selectGrade == grade) {
                                                when (grade) {
                                                    "2" -> Color(0xFFFEE2E2)
                                                    "3" -> Color(0xFFFEF3C7)
                                                    "4" -> Color(0xFFDCFCE7)
                                                    "5" -> Color(0xFF86EFAC)
                                                    else -> Color.White
                                                }
                                            } else Color.White
                                        )
                                    ) { Text(grade) }
                                }
                            }
                        }
                    },
                    confirmButton = {
                        Button(
                            enabled = !isUpdating && selectGrade.isNotBlank(),
                            onClick = {
                                viewModel.updateStudent(student, selectGrade) {
                                    selectStudent = null
                                    selectGrade = ""
                                }
                            }
                        ) {
                            if (isUpdating) {
                                CircularProgressIndicator(Modifier.size(18.dp), color = Color.White, strokeWidth = 2.dp)
                            } else {
                                Text("Сохранить")
                            }
                        }
                    }
                )
            }
        } else {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(Modifier.size(30.dp), color = Color.Blue, strokeWidth = 3.dp)
            }
        }
    }
}
