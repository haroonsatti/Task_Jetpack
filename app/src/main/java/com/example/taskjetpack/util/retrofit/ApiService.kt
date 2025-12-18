package com.example.taskjetpack.util.retrofit

import com.example.taskjetpack.util.model.User
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<User>
}