package com.example.retrofitapplication.data


import com.example.retrofitapplication.domain.StudentModel
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("posts")
    suspend fun getAll() : List<StudentModel>

    @POST("posts")
    suspend fun insertChildren(@Body student: StudentModel): StudentModel // возвращает обратно сервер студентмодель

    @PUT("posts/{id}")
    suspend fun updateStudent(@Path("id") studentId: Int, @Body student: StudentModel): StudentModel // паф для подстановки в ссылку нужен

    @DELETE("posts/{id}")
    suspend fun deleteStudent(@Path("id") studentId: Int)
}