package com.example.postreaderapplication.domain.usecase

import com.example.postreaderapplication.domain.model.Post
import com.example.postreaderapplication.domain.repository.PostRepository
import retrofit2.HttpException
import javax.inject.Inject

class GetPostDetailUseCase @Inject constructor(
    private val repository: PostRepository
) {
    suspend operator fun invoke(id: Int): Result<Post> {
        return try {
            Result.success(repository.getPostDetails(id))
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