package com.example.ui.components

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import java.io.File
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * On-device ML Kit OCR helper (100% offline, zero API key, zero broad storage permissions).
 * Reuses system Photo Picker (PickVisualMedia) and FileProvider TakePicture camera capture.
 */
object ReceiptScannerHelper {

    fun createTempCaptureUri(context: Context): Uri {
        val dir = File(context.cacheDir, "receipt_scans").apply { mkdirs() }
        // Keep cache tiny by removing old temp scans
        dir.listFiles()?.forEach { file ->
            if (System.currentTimeMillis() - file.lastModified() > 3600_000L) {
                file.delete()
            }
        }
        val imageFile = File(dir, "receipt_${System.currentTimeMillis()}.jpg")
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            imageFile
        )
    }

    suspend fun recognizeTextFromUri(context: Context, imageUri: Uri): Result<String> {
        return try {
            val image = InputImage.fromFilePath(context, imageUri)
            val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
            val text = suspendCancellableCoroutine { cont ->
                recognizer.process(image)
                    .addOnSuccessListener { visionText ->
                        // Preserve horizontal receipt rows by sorting lines top-to-bottom
                        val orderedLines = visionText.textBlocks
                            .flatMap { it.lines }
                            .sortedBy { it.boundingBox?.top ?: 0 }
                            .map { it.text }
                        val merged = if (orderedLines.isNotEmpty()) {
                            orderedLines.joinToString("\n")
                        } else {
                            visionText.text
                        }
                        if (cont.isActive) cont.resume(merged)
                    }
                    .addOnFailureListener { error ->
                        if (cont.isActive) cont.resumeWithException(error)
                    }
                cont.invokeOnCancellation {
                    runCatching { recognizer.close() }
                }
            }
            runCatching { recognizer.close() }
            Result.success(text)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
