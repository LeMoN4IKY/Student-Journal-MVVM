package com.example.retrofitapplication.domain

class FilterStudentsUseCase {

    fun filter(students: List<StudentModel>,
               searchStudent: String,
               sortedList: String) : List<StudentModel>
    {
        val searchList = if (searchStudent.isNotBlank()) {
            students.filter { it.title.contains(searchStudent, ignoreCase = true) }
        } else {
            students
        }

        val chooseList = when (sortedList) {
            "По алфавиту" -> searchList.sortedBy { it.title }
            "Отличники (5)" -> searchList.filter { it.body.trim() == "5" }
            else -> searchList
        }

        return chooseList

    }
}