package dev.rakamin.newsapp.ui.main

import org.junit.Assert.*
import org.junit.Test

class PaginationControllerTest {
    @Test fun pageAdvancesOnlyAfterCompletePageAndPreventsDuplicateLoad() {
        val controller = PaginationController()
        assertEquals(1, controller.begin())
        assertNull(controller.begin())
        controller.complete(20, 20)
        assertEquals(2, controller.begin())
        controller.complete(4, 20)
        assertTrue(controller.lastPage)
        assertNull(controller.begin())
    }
}
