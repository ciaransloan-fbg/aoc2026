import java.awt.Point

private const val DAY = "03"

data class Square(
    val points: List<Point>
)

fun main() {
    fun part1(input: List<String>): Int {
        var count = 0
        input.forEachIndexed { yIndex, row ->
            val markersInRow = row.count { it == '#' }
            if (markersInRow < 2) return@forEachIndexed
            row.forEachIndexed { xIndex, char ->
                if (char == '#') {
                    row.mapIndexedNotNull { index, char ->
                        if (index <= xIndex) return@mapIndexedNotNull null
                        index.takeIf { char == '#' }?.let { nextIndex -> nextIndex - xIndex }
                    }.forEach { size ->
                        val rightX = xIndex + size
                        val bottomY = yIndex + size
                        // 1......2
                        // ........
                        // 3......4
                        try {
                            val bottomLeft = input[bottomY][xIndex].takeIf { it == '#' }
                            val bottomRight = input[bottomY][rightX].takeIf { it == '#' }
                            if (bottomLeft != null && bottomRight != null) {
                                count++
                            }
                        } catch (e: Exception) {
                        }
                    }
                }
            }
        }
        return count
    }

    fun part2(input: List<String>): Int {
        return 0
    }

    val testInput = readInput("Day${DAY}_test")
    check(part1(testInput) == 1)

    val input = readInput("Day${DAY}")
    part1(input).println()
    part2(input).println()
}
