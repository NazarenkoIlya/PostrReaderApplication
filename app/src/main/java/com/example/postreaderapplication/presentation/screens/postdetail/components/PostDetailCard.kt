package com.example.postreaderapplication.presentation.screens.postdetail.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.postreaderapplication.R
import com.example.postreaderapplication.presentation.screens.postdetail.state.PostInfoDetail

@Composable
fun PostDetailCard(postInfoDetail: PostInfoDetail){
    Card(
        modifier = Modifier
            .padding(horizontal = 2.dp, vertical = 5.dp)
            .fillMaxSize(),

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

            Text(
                text = stringResource(R.string.post,postInfoDetail.id),
                color = Color.Gray,
                fontSize = 20.sp,
                fontWeight = FontWeight.Normal,
            )
            Spacer(modifier = Modifier.padding(vertical = 5.dp))

            Text(
                postInfoDetail.title,
                fontSize = 28.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.padding(vertical = 5.dp))
            Text(
                text = stringResource(R.string.posted_user, postInfoDetail.userId),
                color = Color.Gray,
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal,
            )


            Spacer(modifier = Modifier.padding(vertical = 24.dp))
            Text(
                text = stringResource(R.string.description),
                fontSize = 24.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.padding(vertical = 4.dp))

            Text(
                text = postInfoDetail.body,
                fontSize = 22.sp,
                color = Color.Black,
            )
        }
    }


}

@Composable
@Preview(showBackground = true)
fun PostDetailCardPreview() {
    PostDetailCard(
        PostInfoDetail(
            0,
            1,
            "Title",
            "Description"
        )
    )
}