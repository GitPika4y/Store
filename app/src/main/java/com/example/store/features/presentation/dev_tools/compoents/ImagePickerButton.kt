package com.example.store.features.presentation.dev_tools.compoents

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import java.io.File

@Composable
fun ImagePickerButton(
    onImageSelected: (String)->Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let{
            val savedFile = copyUriToInternalStorage(context, it)
            onImageSelected(savedFile.absolutePath)
        }
    }

    Button(onClick = {launcher.launch("image/*")}) {
        Text("Выбрать картинку")
    }
}

fun copyUriToInternalStorage(context: Context, uri: Uri): File {
    val inputStream = context.contentResolver.openInputStream(uri)!!
    val file = File(context.filesDir, "dish_${System.currentTimeMillis()}.jpg")
    inputStream.use { input ->
        file.outputStream().use {output ->
            input.copyTo(output)
        }
    }
    return file
}