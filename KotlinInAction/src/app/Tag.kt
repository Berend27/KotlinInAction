package app

/*
2.3 Aufgabe
Make an Enum class for days of the week in German.
Then in a main method, get the Spanish translation for at least one of the days,
using a when expression.
 */

enum class Tag {
    MONTAG, DIENSTAG, MITTWOCH, DONNERSTAG, FREITAG, SAMSTAG, SONNTAG
}

fun getDia(tag: Tag) =
    when(tag) {
        Tag.MONTAG -> "Lunes"
       Tag. DIENSTAG -> "Martes"
        Tag.MITTWOCH -> "Miércoles"
        Tag.DONNERSTAG -> "Jueves"
        Tag.FREITAG -> "Viernes"
        Tag.SAMSTAG -> "Sábado"
        Tag.SONNTAG -> "Domingo"
    }