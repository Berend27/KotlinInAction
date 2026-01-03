package Objects

fun main() {
    println("Demonstration eines Singletons")
    println(AppConfig.endpoint("my-first-trip-to-an-austrian-christmas-market/"))
    AppConfig.baseUrl = "https://gameshrew.com"
    println(AppConfig.endpoint("/profile"))
    println("Demonstration eines Companion-Objekt")
    val guestUser = User.guest()
    println(guestUser)
}