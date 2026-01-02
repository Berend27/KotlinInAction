package TinyAccount

data class ProfileUpdate(val updateId: Int, val newDisplayName: String, val deltaXP: Int) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true // checks the references
        if (other !is ProfileUpdate) return false
        return updateId == other.updateId
    }

    override fun hashCode(): Int {
        return updateId.hashCode()
    }
}
