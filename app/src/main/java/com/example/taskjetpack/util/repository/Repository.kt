package com.example.taskjetpack.util.repository

import com.example.taskjetpack.util.model.User
import com.example.taskjetpack.util.retrofit.RetrofitUtil

class Repository {

    suspend fun fetchPosts(): Result<List<User>> {
        return try {
            val response = RetrofitUtil.api.getPosts()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}