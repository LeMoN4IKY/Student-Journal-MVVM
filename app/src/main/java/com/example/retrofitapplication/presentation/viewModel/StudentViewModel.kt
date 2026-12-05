package com.example.retrofitapplication.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitapplication.data.RetrofitHelper
import com.example.retrofitapplication.data.RetrofitHelper.api
import com.example.retrofitapplication.domain.IStudentRepository
import com.example.retrofitapplication.domain.StudentModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import kotlin.collections.filter
import kotlin.collections.map

/**
 * Описание: Класс отвечает за управление состоянием экранов журнала студентов и координации запросов (MVVM).
 * Дата создания: 30-11-2026
 * Автор: Завалюев Артем Александрович
 */
class StudentViewModel(private val repository: IStudentRepository): ViewModel(){
    private val _students = MutableStateFlow<List<StudentModel>>(emptyList())
    val students : StateFlow<List<StudentModel>> = _students.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _deleteId = MutableStateFlow<Int?>(null)
    val deleteID: StateFlow<Int?> = _deleteId.asStateFlow()

    private val _isAdd = MutableStateFlow(false)
    val isAdd: StateFlow<Boolean> = _isAdd.asStateFlow()

    private val _isUpdating = MutableStateFlow(false)
    val isUpdating: StateFlow<Boolean> = _isUpdating.asStateFlow()

    // Одна коробка для ВСЕХ тостов (и успех, и ошибка)
    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    fun clearToast() {
        _toastMessage.value = null
    }

    init {
        loadStudent()
    }

    /**
     * Назначение: Загружает актуальный список всех студентов с сервера.
     * Параметры: Нет.
     * Возвращает: Unit (обновляет StateFlow списка студентов).
     */
    fun loadStudent() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _students.value = repository.getStudents()
                Log.d("StudentViewModel", "Загрузка — Успех")
            } catch (e: IOException) {
                _toastMessage.value = "Нет интернета"
                Log.e("StudentViewModel", "Загрузка — Нет интернета", e)
            } catch (e: Exception) {
                _toastMessage.value = "Ошибка сервера"
                Log.e("StudentViewModel", "Загрузка — Ошибка", e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    fun refreshStudents() {
        if (_isRefreshing.value) return


        viewModelScope.launch {
            try {
                _isRefreshing.value = true
                _students.value = repository.getStudents()
                Log.d("StudentViewModel", "Загрузка — Успех")
            } catch (e: IOException) {
                _toastMessage.value = "Нет интернета"
                Log.e("StudentViewModel", "Загрузка — Нет интернета", e)
            } catch (e: Exception) {
                _toastMessage.value = "Ошибка сервера"
                Log.e("StudentViewModel", "Загрузка — Ошибка", e)
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    fun deleteStudent(id: Int) {
        if (_deleteId.value != null) return
        viewModelScope.launch {
            try {
                _deleteId.value = id
                // Логирование
                Log.i("StudentViewModel", "[StudentViewModel]: Удаление студента — Отправка запроса для ID=$id")
                repository.deleteStudent(id)
                _students.value = _students.value.filter { it.id != id }
                _toastMessage.value = "Ученик удалён" // Тост для успеха!
                Log.d("StudentViewModel", "Удаление — Успех ID $id")
            } catch (e: Exception) {
                _toastMessage.value = "Ошибка удаления" // Тост для ошибки!
                Log.e("StudentViewModel", "Удаление — Ошибка ID $id", e)
            } finally {
                _deleteId.value = null
            }
        }
    }

    fun addStudent(name: String, grade: String, onSuccess: () -> Unit) {
        if (_isAdd.value) return
        viewModelScope.launch {
            try {
                _isAdd.value = true
                val newStudent = StudentModel(title = name.trim(), body = grade.trim())
                val createdStudent = repository.addStudents(newStudent)
                _students.value = _students.value + createdStudent
                _toastMessage.value = "Ученик добавлен" // Тост для успеха!
                Log.d("StudentViewModel", "Добавление — Успех $name")
                onSuccess()
            } catch (e: Exception) {
                _toastMessage.value = "Ошибка добавления" // Тост для ошибки!
                Log.e("StudentViewModel", "Добавление — Ошибка", e)
            } finally {
                _isAdd.value = false
            }
        }
    }

    fun updateStudent(student: StudentModel, newGrade: String, onSuccess: () -> Unit) {
        if (_isUpdating.value) return
        viewModelScope.launch {
            try {
                _isUpdating.value = true
                student.id?.let { id ->
                    val updated = student.copy(body = newGrade.trim())
                    repository.updateStudent(id, updated)
                    _students.value = _students.value.map { if (it.id == id) updated else it }
                    _toastMessage.value = "Оценка обновлена" // Тост для успеха!
                    Log.d("StudentViewModel", "Обновление — Успех ID $id")
                    onSuccess()
                }
            } catch (e: Exception) {
                _toastMessage.value = "Ошибка обновления" // Тост для ошибки!
                Log.e("StudentViewModel", "Обновление — Ошибка", e)
            } finally {
                _isUpdating.value = false
            }
        }
    }
}

