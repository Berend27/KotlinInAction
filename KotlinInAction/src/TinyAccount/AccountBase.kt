package TinyAccount

abstract class AccountBase {
    val defaultDisplayName = "Tiny App User"

    var displayName: String = defaultDisplayName
        set(value) {
            if (value.isBlank()) {
                field = defaultDisplayName
                println("The new display name must not be an empty string.")
            } else
                field = value
        }

    var xp: Int = 0
        set(value) {
            field = if (value < 0) 0 else value
        }

    val level: Int
        get() = xp / 100 + 1
}