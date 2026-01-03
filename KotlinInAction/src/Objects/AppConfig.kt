package Objects

object AppConfig {
    var baseUrl: String = "https://austrianarmadillo.com"
    var debug: Boolean = false

    fun endpoint(path: String): String {
        val basis = baseUrl.removeSuffix("/")
        val weg = path.removePrefix("/")
        return "$basis/$weg"
    }
}