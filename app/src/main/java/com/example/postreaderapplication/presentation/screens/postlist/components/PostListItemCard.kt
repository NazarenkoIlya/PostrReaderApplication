package com.example.postreaderapplication.presentation.screens.postlist.components

import android.content.res.Resources
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.postreaderapplication.R
import com.example.postreaderapplication.presentation.navigation.Screen
import com.example.postreaderapplication.presentation.screens.postlist.state.PostInfo

@Composable
fun PostListItemCard(
    postInfo: PostInfo,
    navigateTo: (String) -> Unit = {}
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 2.dp, vertical = 5.dp)
            .fillMaxWidth()
            .clickable {
                navigateTo(
                    Screen.Post.createRoute(
                        id = postInfo.id,
                    )
                )
            },

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 8.dp
        ),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color.Gray)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
        ) {

            Row {
                Text(
                    text = stringResource(R.string.post_user, postInfo.id, postInfo.userId),
                    fontSize = 16.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Normal,
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 1.dp))
            Text(
                postInfo.title.replace("\n", " "),
                fontSize = 24.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
            Spacer(modifier = Modifier.padding(vertical = 1.dp))
            Text(
                text = postInfo.body.replace("\n", " "),
                fontSize = 18.sp,
                color = Color.Black,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PostListItemCardPreview() {
    PostListItemCard(
        PostInfo(
            0,
            1,
            "Title",
            "Description"
        )
    )
}