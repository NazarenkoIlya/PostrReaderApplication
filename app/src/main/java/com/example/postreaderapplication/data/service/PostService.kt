package com.example.postreaderapplication.data.service

import com.example.postreaderapplication.data.model.PostDto
import retrofit2.http.GET
import retrofit2.http.Path


interface PostService {
    @GET("posts/")
    suspend fun getPosts(): List<PostDto>

    @GET("posts/{id}")
    suspend fun getPost(
        @Path("id") id: Int
    ): PostDto

}