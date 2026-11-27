package com.example.postreaderapplication.domain.repository

import com.example.postreaderapplication.domain.model.Post

interface PostRepository {
    suspend fun getPostDetails(id: Int): Post
    suspend fun getPostList(): List<Post>
}