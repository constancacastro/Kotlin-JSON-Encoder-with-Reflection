package domain

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.time.LocalDate

class JournalEntryTest {

    @Test
    fun `adding habit to journal entry should establish bidirectional association`() {
        val user = User(id = 1, name = "Joao Silva")
        val entry = JournalEntry(id = 1, body = "Be proactive", date = LocalDate.now(), user = user)
        val habit = Habit(id = 1, name = "Exercise", description = "Daily exercise routine")

        entry.addHabit(habit)
        assertTrue(entry.habits.contains(habit))
        assertTrue(habit.journalEntries.contains(entry))
    }

    @Test
    fun `adding habit to journal entry should avoid duplicates`() {
        val user = User(id = 1, name = "Joao Silva")
        val entry = JournalEntry(id = 1, body = "Be proactive", date = LocalDate.now(), user = user)
        val habit = Habit(id = 1, name = "Exercise", description = "Daily exercise routine")

        entry.addHabit(habit)
        entry.addHabit(habit)
        assertTrue(entry.habits.size == 1)
        assertTrue(habit.journalEntries.size == 1)
    }
}
