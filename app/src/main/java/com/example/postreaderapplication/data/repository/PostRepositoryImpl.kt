package com.example.postreaderapplication.data.repository

import com.example.postreaderapplication.data.mappers.toPost
import com.example.postreaderapplication.data.service.PostService
import com.example.postreaderapplication.domain.model.Post
import com.example.postreaderapplication.domain.repository.PostRepository
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val service: PostService
) : PostRepository {
    override suspend fun getPostDetails(id: Int): Post {
        return service.getPost(id).toPost()
    }

    override suspend fun getPostList(): List<Post> {
        return service.getPosts().map { it.toPost() }
    }
}