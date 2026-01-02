package TinyAccount

class UserAccount(override val userId: Int) : AccountBase(), Identifiable {
    fun apply(update: ProfileUpdate) {
        this.displayName = update.newDisplayName
        this.xp += update.deltaXP
    }

    fun summarize() {
        println("Display Name: $displayName\nLevel: $level")
    }
}