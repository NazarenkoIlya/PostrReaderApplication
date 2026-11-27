package com.example.postreaderapplication.presentation.screens.postlist

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.postreaderapplication.R
import com.example.postreaderapplication.common.presentation.model.ScreenState
import com.example.postreaderapplication.common.presentation.components.ErrorInformationComponent
import com.example.postreaderapplication.presentation.screens.postlist.components.PostListItemCard
import com.example.postreaderapplication.presentation.screens.postlist.state.PostListUIState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostListScreen(
    navigateTo: (String) -> Unit
) {

    val viewModel: PostListViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.posts),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    scrolledContainerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
            )
        },
        content = { innerPadding ->

            PostListView(
                state = state,
                navigateTo = navigateTo,
                modifier = Modifier.padding(innerPadding)
            )
        }
    )
}


@Composable
fun PostListView(
    state: PostListUIState = PostListUIState(state = ScreenState.Idle),
    navigateTo: (String) -> Unit = {},
    @SuppressLint("ModifierParameter") modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        when (state.state) {
            is ScreenState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    ErrorInformationComponent(state.state.message)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            ScreenState.Loading -> CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(50.dp)
            )

            ScreenState.Idle -> {
                Column {

                    val listState = rememberLazyListState()

                    LazyColumn(state = listState) {
                        items(
                            items = state.postList,
                            key = { it.id },
                        )
                        { post ->
                            PostListItemCard(
                                postInfo = post,
                                navigateTo = navigateTo
                            )
                        }
                    }
                }
            }
        }

    }
}


@Composable
@Preview(showBackground = true)
fun PostListPreview() {
    PostListView()
}
