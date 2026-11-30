package com.colman.lostfound.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.colman.lostfound.R

@Composable
fun ItemPicture(
    size: Dp,
    modifier: Modifier = Modifier,
    contentDescription: String? = stringResource(id = R.string.cd_item_picture),
) {
    Image(
        painter = painterResource(id = R.drawable.ic_item_placeholder),
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(12.dp)),
    )
}
