package domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.time.LocalDate

class HabitTest {

    @Test
    fun `habit should be associated with multiple journal entries`() {
        val user = User(id = 1, name = "Constanca Casto")
        val habit = Habit(id = 1, name = "Meditation", description = "Practice meditation daily")
        val entry1 = JournalEntry(id = 1, body = "Meditated in the morning.", date = LocalDate.now(), user = user)
        val entry2 = JournalEntry(id = 2, body = "Evening meditation session.", date = LocalDate.now(), user = user)

        entry1.addHabit(habit)
        entry2.addHabit(habit)

        assertEquals(2, habit.journalEntries.size)
        assertTrue(habit.journalEntries.contains(entry1))
        assertTrue(habit.journalEntries.contains(entry2))
    }
}
