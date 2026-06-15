package com.example.bachewatch.utils

import android.content.Context
import android.graphics.Bitmap
import java.io.File
import java.io.FileOutputStream

fun guardarImagen(
    context: Context,
    bitmap: Bitmap
): String {

    val archivo = File(
        context.filesDir,
        "bache_${System.currentTimeMillis()}.jpg"
    )

    FileOutputStream(archivo).use { output ->

        bitmap.compress(
            Bitmap.CompressFormat.JPEG,
            100,
            output
        )
    }

    return archivo.absolutePath
}