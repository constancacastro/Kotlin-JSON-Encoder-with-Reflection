package domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.time.LocalDate

class UserTest {

    @Test
    fun `adding journal entry to user should update journalEntries list`() {
        val user = User(id = 1, name = "Constanca Castro")
        val entry = JournalEntry(id = 1, body = "Today I´m finishing my LAE work.", date = LocalDate.now(), user = user)
        user.addJournalEntry(entry)

        assertEquals(1, user.journalEntries.size)
        assertEquals(entry, user.journalEntries.first())
    }
}

