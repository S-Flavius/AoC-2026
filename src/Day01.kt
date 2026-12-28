fun main() {
    fun part1(input: List<String>): Int {
        val numbersWithCount = mutableMapOf<Int, Int>()

        for (num in input) {
            val numberToInt = num.toInt()
            numbersWithCount[numberToInt] = numbersWithCount.getOrDefault(numberToInt, 0) + 1
        }

        return numbersWithCount.toList()
            .sortedByDescending { (key, value) -> value }.subList(0,3).toMap().keys.reduce { acc, i -> acc * i }
    }

    fun part2(input: List<String>): Int {
        val numbersWithCount = mutableMapOf<Int, Int>()

        for (num in input) {
            val numberToInt = num.toInt()
            numbersWithCount[numberToInt] = numbersWithCount.getOrDefault(numberToInt, 0) + 1
        }

        return numbersWithCount.toList()
            .sortedBy { (key, value) -> value }.subList(0,3).toMap().keys.reduce { acc, i -> acc * i }
    }

    val testInput = readInput("day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    val input = readInput("day01")
    println(part1(input))
    println(part2(input))

}
