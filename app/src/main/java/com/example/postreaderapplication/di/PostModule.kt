package com.example.postreaderapplication.di

import com.example.postreaderapplication.data.repository.PostRepositoryImpl
import com.example.postreaderapplication.data.service.PostService
import com.example.postreaderapplication.domain.repository.PostRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object PostModule {

    @Provides
    @Singleton
    fun providePostRepository(
        postService: PostService
    ): PostRepository {
        return PostRepositoryImpl(
            service = postService
        )
    }
}