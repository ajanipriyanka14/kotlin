fun main() {
    val a = 10
    val b = 20
    val c = 15

    if (a > b) {
        if (a > c) {
            println("Maximum = $a")
        } else {
            println("Maximum = $c")
        }
    } else {
        if (b > c) {
            println("Maximum = $b")
        } else {
            println("Maximum = $c")
        }
    }
}