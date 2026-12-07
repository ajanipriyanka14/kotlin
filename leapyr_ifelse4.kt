fun main() {
    val year = 2024

    if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
        println("$year is a Leap Year")
    } else {
        println("$year is not a Leap Year")
    }
}