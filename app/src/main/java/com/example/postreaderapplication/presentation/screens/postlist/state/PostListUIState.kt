package com.example.postreaderapplication.presentation.screens.postlist.state

import com.example.postreaderapplication.common.presentation.model.ScreenState

data class PostInfo(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)

data class PostListUIState (
    val state: ScreenState = ScreenState.Loading,
    val postList: List<PostInfo> = emptyList()
)