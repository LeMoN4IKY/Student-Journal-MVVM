package com.example.retrofitapplication.data

import com.example.retrofitapplication.domain.IStudentRepository
import com.example.retrofitapplication.domain.StudentModel

class StudentRepositoryImpl(val apiService: ApiService): IStudentRepository {
    override suspend fun getStudents(): List<StudentModel> {
        return apiService.getAll()
    }

    override suspend fun addStudents(student: StudentModel): StudentModel {
        return apiService.insertChildren(student)
    }

    override suspend fun updateStudent(
        id: Int,
        student: StudentModel
    ): StudentModel {
        return apiService.updateStudent(id, student)
    }

    override suspend fun deleteStudent(id: Int) {
        return apiService.deleteStudent(id)
    }

}