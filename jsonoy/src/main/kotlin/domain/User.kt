package domain

data class User (
    val id: Int,
    val name: String,
    val journalEntries: MutableList<JournalEntry> = mutableListOf()
){
    fun addJournalEntry(entry: JournalEntry) {
        journalEntries.add(entry)
    }
}
