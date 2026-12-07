fun main() {
    val cities = mapOf(
        1 to "Amreli",
        2 to "Rajkot",
        3 to "Surat"
    )

    for ((key, value) in cities) {
        println("$key = $value")
    }
}