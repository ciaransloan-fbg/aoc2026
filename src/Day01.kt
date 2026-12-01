private const val DAY = "01"

fun main() {
    fun part1(input: List<String>): Int {
        return input.mapAndSortSupplyItems()
            .takeLast(3)
            .multiply()
    }

    fun part2(input: List<String>): Int {
        return input.mapAndSortSupplyItems()
            .take(3)
            .multiply()
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day${DAY}_test")
    check(part1(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day${DAY}")
    part1(input).println()
    part2(input).println()

}

private fun List<String>.mapAndSortSupplyItems(): List<SupplyItem> {
    return groupBy { it }
        .map { (key, items) -> SupplyItem(key.toInt(), items.count()) }
        .sortedBy { it.count }
}

private fun List<SupplyItem>.multiply(): Int {
    return foldRight(0) { item, acc ->
        if (acc == 0) {
            item.code
        } else {
            item.code * acc
        }
    }
}

private data class SupplyItem(
    val code: Int,
    val count: Int,
)