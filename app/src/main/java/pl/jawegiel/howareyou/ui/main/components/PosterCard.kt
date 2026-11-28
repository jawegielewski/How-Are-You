package pl.jawegiel.howareyou.ui.main.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import pl.jawegiel.howareyou.R
import pl.jawegiel.howareyou.core.util.toFormattedDateTime
import pl.jawegiel.howareyou.data.model.Post
import pl.jawegiel.howareyou.ui.theme.PurpleGrey40
import pl.jawegiel.howareyou.ui.theme.StarDust

@Composable
fun PosterCard(post: Post) {
    Row(modifier = Modifier.padding(all = 8.dp)) {
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = "Contact profile picture",
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column {
            Text(text = post.title!!, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = post.publishDate.toFormattedDateTime(), color = StarDust)
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = post.text)
//            Spacer(modifier = Modifier.height(4.dp))
//            Text(text = "#, #, #")
        }
    }
}