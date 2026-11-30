package com.example.retrofitapplication.domain

interface IStudentRepository {
    suspend fun getStudents(): List<StudentModel>
    suspend fun addStudents(student: StudentModel): StudentModel
    suspend fun updateStudent(id: Int, student: StudentModel) : StudentModel
    suspend fun deleteStudent(id: Int)
}