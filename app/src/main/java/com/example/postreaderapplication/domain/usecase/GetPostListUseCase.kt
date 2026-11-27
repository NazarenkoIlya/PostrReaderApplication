package com.example.postreaderapplication.domain.usecase

import com.example.postreaderapplication.domain.model.Post
import com.example.postreaderapplication.domain.repository.PostRepository
import retrofit2.HttpException
import javax.inject.Inject

class GetPostListUseCase @Inject constructor(
    private val repository: PostRepository
) {
    suspend operator fun invoke(): Result<List<Post>> {
        return try {
            Result.success(repository.getPostList())
        } catch (e: HttpException) {
            val message = when (e.code()) {
                500 -> "Error on the server side"
                404 -> "Not Found"
                else -> "Unknown error"
            }
            Result.failure(Exception(message))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}