package com.example.store.features.presentation.dev_tools.compoents

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.internal.composableLambdaNInstance
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.request.error
import com.example.store.R
import java.io.File

@Composable
fun LoadImage(
    model: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val data = if (model.startsWith("http")) model else Uri.parse(model)

    SubcomposeAsyncImage(
        modifier = modifier,
        model = ImageRequest.Builder(context)
            .data(data)
            .crossfade(true)
            .error(R.drawable.ic_launcher_foreground)
            .build(),
        loading = {
            CircularProgressIndicator()
        },
        contentDescription = null,
        contentScale = ContentScale.Crop
    )
}