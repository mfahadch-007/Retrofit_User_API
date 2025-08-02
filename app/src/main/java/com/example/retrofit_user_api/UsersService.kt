package com.example.retrofit_user_api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface UsersService {

    @GET("/users")
    suspend fun getAllUsers(): Response<UsersList>

    @GET("/users")
    suspend fun getSpecificUser(@Query("lastName") lastName: String): Response<UsersList>

}