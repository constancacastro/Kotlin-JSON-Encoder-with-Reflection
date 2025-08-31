package domain

data class Habit(
    val id: Int,
    val name: String,
    val description: String,
    val journalEntries: MutableList<JournalEntry> = mutableListOf()
)
