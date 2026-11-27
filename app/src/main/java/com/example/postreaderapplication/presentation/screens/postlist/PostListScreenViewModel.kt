package com.example.postreaderapplication.presentation.screens.postlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postreaderapplication.common.presentation.model.ScreenState
import com.example.postreaderapplication.domain.model.Post
import com.example.postreaderapplication.domain.usecase.GetPostListUseCase
import com.example.postreaderapplication.presentation.screens.postlist.state.PostInfo
import com.example.postreaderapplication.presentation.screens.postlist.state.PostListUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostListScreenViewModel @Inject constructor(
    private val useCase: GetPostListUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(PostListUIState())
    val state: StateFlow<PostListUIState> = _state

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch(Dispatchers.IO) {
            useCase().fold(
                onSuccess = { postList ->
                    _state.update {
                        it.copy(
                            state = ScreenState.Idle,
                            postList = postList.map { post -> post.toMapPostInfo() },
                        )
                    }
                },
                onFailure = { exception ->
                    _state.update {
                        it.copy(
                            state = ScreenState.Error(exception.message ?: "Unknown error"),
                        )
                    }
                }
            )
        }
    }

    private fun Post.toMapPostInfo(): PostInfo {
        return PostInfo(
            userId = userId,
            id = id,
            title = title,
            body = body
        )
    }
}