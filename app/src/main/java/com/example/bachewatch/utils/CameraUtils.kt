package com.example.bachewatch.utils

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

fun crearImagenUri(
    context: Context
): Uri {

    val imageFile = File(
        context.cacheDir,
        "bache_${System.currentTimeMillis()}.jpg"
    )

    imageFile.createNewFile()

    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.provider",
        imageFile
    )
}