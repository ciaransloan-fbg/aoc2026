import java.awt.Point

private const val DAY = "04"

fun main() {

    fun String.canBePrintedWith(instructionCount: Int): Boolean {
        return withIndex()
            .filter { (_, color) -> color != '?' }
            .groupBy(
                keySelector = { (index, ) -> index % instructionCount } ,
                valueTransform = { (_, color) -> color }
            )
            .values
            .all { colors -> colors.toSet().size == 1 }
    }

    fun part1(input: List<String>): Int {
        return input.sumOf { instruction ->
            (1..instruction.length).first {
                instruction.canBePrintedWith(it)
            }
        }
    }

    fun part2(input: List<String>): Int {
        return input.joinToString().sumOf { instruction ->
            (1..instruction.toString().length).first {
                instruction.toString().canBePrintedWith(it)
            }
        }
    }

    val testInput = readInput("Day${DAY}_test")
    check(part1(testInput) == 16)

    val input = readInput("Day${DAY}")
    part1(input).println()
    part2(input).println()
}
