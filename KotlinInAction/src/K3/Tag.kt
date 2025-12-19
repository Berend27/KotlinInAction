package K3
// the model for the TagSanitizer challenge
data class Tag(val raw: String) {
    val normalized: String
        get() {
            var processed = raw.trim().lowercase()
            processed = processed.replace(Regex("""^#+"""), "")
            processed = processed.replace(Regex("[^A-Za-z0-9]+"), "_")
            processed = processed.replace(Regex("""^_+|_+$"""), "")
            return processed
        }
}
