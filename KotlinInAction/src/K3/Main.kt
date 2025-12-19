package K3

// demo / app entry

fun main() {
    val input = """
        #elder scrolls, Oblivion, fun!, single-player, RPG, 
        Tipps
    """.trimIndent()
    println("Input: $input")
    val tags: List<Tag> = input.extractTags()
    println("Tags: $tags")
    val query = buildTagQuery(*tags.toTypedArray())
    println("Query: $query")
}