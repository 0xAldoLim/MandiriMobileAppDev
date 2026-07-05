package dev.rakamin.newsapp.ui.common

import org.junit.Assert.assertEquals
import org.junit.Test

class DateFormatterTest {
    @Test fun validIsoDateReturnsReadableDate() {
        assertEquals("10 Jan 2026", DateFormatter.format("2026-01-10T12:30:00Z"))
    }
    @Test fun missingOrInvalidDateReturnsFallback() {
        assertEquals("Tanggal tidak tersedia", DateFormatter.format(null))
        assertEquals("Tanggal tidak tersedia", DateFormatter.format(""))
        assertEquals("Tanggal tidak tersedia", DateFormatter.format("not-a-date"))
    }
}
