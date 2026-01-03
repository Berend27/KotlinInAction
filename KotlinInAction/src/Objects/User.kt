package Objects

class User(val id: String, val displayName: String) {
    companion object {
        fun guest(): User = User("guest", "Guest")
    }

    override fun toString() = "id: ${id}, displayName: ${displayName}"
}