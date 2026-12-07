fun main() {
    val numbers = mutableSetOf(10, 20, 30)

    numbers.add(40)
    numbers.add(50)

    for (num in numbers) {
        println(num)
    }
}