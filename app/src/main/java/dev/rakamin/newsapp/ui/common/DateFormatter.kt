package dev.rakamin.newsapp.ui.common

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

object DateFormatter {
    private const val FALLBACK = "Tanggal tidak tersedia"
    fun format(value: String?): String {
        if (value.isNullOrBlank()) return FALLBACK
        return try {
            val input = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply { timeZone = TimeZone.getTimeZone("UTC") }
            val output = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
            input.parse(value)?.let(output::format) ?: FALLBACK
        } catch (_: Exception) { FALLBACK }
    }
}
