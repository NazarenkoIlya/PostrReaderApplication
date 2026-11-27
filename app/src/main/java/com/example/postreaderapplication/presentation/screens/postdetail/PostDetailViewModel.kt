package com.example.postreaderapplication.presentation.screens.postdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postreaderapplication.common.presentation.model.ScreenState
import com.example.postreaderapplication.domain.model.Post
import com.example.postreaderapplication.domain.usecase.GetPostDetailUseCase
import com.example.postreaderapplication.presentation.screens.postdetail.state.PostDetailUIState
import com.example.postreaderapplication.presentation.screens.postdetail.state.PostInfoDetail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostDetailViewModel @Inject constructor(
    private val useCase: GetPostDetailUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<PostDetailUIState>(PostDetailUIState())
    val state: StateFlow<PostDetailUIState> = _state

    fun loadData(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {

            useCase(id).fold(
                onSuccess = { post ->

                    _state.update {
                        it.copy(
                            state = ScreenState.Idle,
                            post = post.toMapPostInfoDetail(),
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

    private fun Post.toMapPostInfoDetail(): PostInfoDetail {
        return PostInfoDetail(
            userId = userId,
            id = id,
            title = title,
            body = body
        )
    }
}