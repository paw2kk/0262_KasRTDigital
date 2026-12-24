package com.example.a0262_kasrtdigital.model

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import java.io.IOException
import java.util.UUID
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private const val SISI_MAKSIMAL = 1600

class PenyimpananBukti(private val context: Context) {

    private val folderBukti = File(context.filesDir, "bukti")

    fun uriKamera(): Uri {
        val folder = File(context.cacheDir, "kamera").apply { mkdirs() }
        return FileProvider.getUriForFile(
            context, "${context.packageName}.fileprovider", File(folder, "foto.jpg")
        )
    }

    // Mengecilkan foto, memperbaiki orientasi, lalu menyimpannya sebagai JPG
    suspend fun simpanSalinan(uri: Uri): File = withContext(Dispatchers.IO) {
        val ukuran = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        buka(uri).use { BitmapFactory.decodeStream(it, null, ukuran) }

        val opsi = BitmapFactory.Options().apply {
            inSampleSize = 1
            while (maxOf(ukuran.outWidth, ukuran.outHeight) / inSampleSize > SISI_MAKSIMAL) {
                inSampleSize *= 2
            }
        }
        val gambar = buka(uri).use { BitmapFactory.decodeStream(it, null, opsi) }
            ?: throw IOException("Gambar tidak valid")

        val orientasi = buka(uri).use {
            ExifInterface(it).getAttributeInt(ExifInterface.TAG_ORIENTATION, 0)
        }
        val derajat = when (orientasi) {
            ExifInterface.ORIENTATION_ROTATE_90 -> 90f
            ExifInterface.ORIENTATION_ROTATE_180 -> 180f
            ExifInterface.ORIENTATION_ROTATE_270 -> 270f
            else -> 0f
        }
        val hasil = Bitmap.createBitmap(
            gambar, 0, 0, gambar.width, gambar.height,
            Matrix().apply { postRotate(derajat) }, true
        )

        folderBukti.mkdirs()
        File(folderBukti, "${UUID.randomUUID()}.jpg").also { file ->
            file.outputStream().use { hasil.compress(Bitmap.CompressFormat.JPEG, 80, it) }
        }
    }

    fun baca(path: String?): File? =
        path?.let(::File)?.takeIf { it.parentFile == folderBukti && it.exists() }

    // Hanya menghapus berkas di dalam folder bukti milik aplikasi
    fun hapus(path: String?) {
        baca(path)?.delete()
    }

    private fun buka(uri: Uri) =
        context.contentResolver.openInputStream(uri) ?: throw IOException("Berkas tidak ditemukan")
}