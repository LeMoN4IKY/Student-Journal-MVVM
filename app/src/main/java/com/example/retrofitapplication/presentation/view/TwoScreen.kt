package com.example.retrofitapplication.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.retrofitapplication.domain.FilterStudentsUseCase
import com.example.retrofitapplication.domain.StudentModel
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.text.style.TextOverflow
import com.example.retrofitapplication.presentation.viewModel.StudentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TwoScreen(
    viewModel: StudentViewModel
) {
    val students by viewModel.students.collectAsStateWithLifecycle()
    val deletingId by viewModel.deleteID.collectAsStateWithLifecycle()
    val isLoad by viewModel.isLoading.collectAsStateWithLifecycle()
    val isUpdating by viewModel.isUpdating.collectAsStateWithLifecycle()

    val blue = Color(0xFF2936D9)
    val ink = Color(0xFF141B38)
    val avatarColors = listOf(
        Color(0xFF9FA8DA), Color(0xFF81D4FA), Color(0xFFA5D6A7), Color(0xFFFFCC80)
    )

    var selectStudent by remember { mutableStateOf<StudentModel?>(null) }
    var selectGrade by remember { mutableStateOf("") }
    var sortedList by remember { mutableStateOf("Все") }
    var dropMenu by rememberSaveable { mutableStateOf(false) }
    var searchStudent by rememberSaveable { mutableStateOf("") }

    val filterUsecases = remember { FilterStudentsUseCase() }
    val chooseList = filterUsecases.filter(students, searchStudent, sortedList)

    val isRefreshing by viewModel.isRefreshing.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp),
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
                    placeholder = { Text("Поиск по имени", lineHeight = 12.sp, fontSize = 13.sp) },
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
                        .height(56.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF1F1FA),
                        unfocusedContainerColor = Color(0xFFF1F1FA)
                    )
                )

                Spacer(Modifier.width(10.dp))

                Box {
                    Button(
                        onClick = { dropMenu = true },
                        modifier = Modifier.size(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(0.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = blue)
                    ) {
                        Icon(Icons.Default.FilterAlt, contentDescription = "Фильтры: $sortedList")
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

            Row(Modifier.fillMaxWidth().padding(top = 8.dp)) {
                listOf(
                    "Ученики" to Icons.Default.Groups,
                    "Статистика" to Icons.Default.BarChart,
                    "Достижения" to Icons.Default.WorkspacePremium
                ).forEachIndexed { index, (label, icon) ->
                    val tint = if (index == 0) blue else ink
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(icon, null, Modifier.padding(top = 8.dp).size(24.dp), tint = tint)
                        Text(label, Modifier.padding(vertical = 6.dp), color = tint, fontSize = 13.sp)
                        HorizontalDivider(color = if (index == 0) blue else Color.LightGray)
                    }
                }
            }

            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = { viewModel.refreshStudents() },
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                LazyColumn(Modifier.fillMaxSize()) {
                    items(chooseList) { student ->
                        val name = student.title.trim().ifBlank { "Ученик" }
                        val initials = name.split(Regex("\\s+")).take(2)
                            .joinToString("") { it.take(1).uppercase() }
                        val avatarColor = avatarColors[Math.floorMod(student.id ?: 0, avatarColors.size)]
                        Row(
                            Modifier.fillMaxWidth().padding(vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                Modifier.size(44.dp).clip(RoundedCornerShape(11.dp)).background(avatarColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(initials, color = ink, fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(name, color = ink, fontSize = 16.sp, fontWeight = FontWeight.SemiBold,
                                    maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text("Оценки: ${student.body}", color = Color(0xFF50566E), fontSize = 14.sp,
                                    maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            IconButton(onClick = {
                                selectStudent = student
                                selectGrade = student.body
                            }) {
                                Icon(Icons.Default.Edit, "Изменить оценку: $name", tint = blue)
                            }
                            IconButton(
                                enabled = deletingId == null && student.id != null,
                                onClick = { student.id?.let { viewModel.deleteStudent(it) } }
                            ) {
                                if (deletingId != null && deletingId == student.id) {
                                    CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                                } else {
                                    Icon(Icons.Default.Delete, "Удалить: $name", tint = Color(0xFFD04945))
                                }
                            }
                        }
                        HorizontalDivider(color = Color.LightGray)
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
                CircularProgressIndicator(Modifier.size(30.dp), color = blue, strokeWidth = 3.dp)
            }
        }
    }
}
