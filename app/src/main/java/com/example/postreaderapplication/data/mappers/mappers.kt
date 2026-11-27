package com.example.postreaderapplication.data.mappers

import com.example.postreaderapplication.data.model.PostDto
import com.example.postreaderapplication.domain.model.Post


fun PostDto.toPost(): Post {
    return Post(
        userId = userId,
        id = id,
        title = title,
        body = body
    )
}