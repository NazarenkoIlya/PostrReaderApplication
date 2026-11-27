package com.example.postreaderapplication.presentation.screens.postdetail.state

import com.example.postreaderapplication.common.presentation.model.ScreenState


data class PostInfoDetail(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)


data class PostDetailUIState(
    val state: ScreenState = ScreenState.Loading,
    val post: PostInfoDetail? = null
)