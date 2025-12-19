package K3

// logic/utilities (helper) for the TagSanitizer challenge

// regex constants
val separator = Regex("""\s*,\s*""")

// extension function
fun String.extractTags(): List<Tag> {
    val pieces = this.split(separator).filter { it.isNotBlank() }
    return pieces.map { Tag(it) }
}

// It returns a string formatted like a query you might send to a backend:
//Example shape: "tags=kotlin&tags=android&tags=ui_ux"
fun buildTagQuery(vararg tags: Tag): String =
    tags.joinToString("&") { "tags=${it.normalized}" }
/*fun buildTagQuery(vararg tags: Tag): String {
    var string = ""
    for (tag in tags) {
        string += "tags=" + tag.normalized + "&"
    }
    return string.removeSuffix("&")
}*/
