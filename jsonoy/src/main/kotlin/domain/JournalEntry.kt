package domain

import java.time.LocalDate

data class JournalEntry(
    val id: Int,
    val body: String,
    val date: LocalDate,
    val user: User,
    val habits: MutableList<Habit> = mutableListOf()
    ){
    //Adds a habit to this journal entry and automatically creates the bidirectional link
    fun addHabit(habit: Habit) {
        if (!habits.contains(habit)) { //avoid duplicates
            habits.add(habit)
            habit.journalEntries.add(this)
        }
    }
}
