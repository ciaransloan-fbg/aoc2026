private const val DAY = "02"

fun main() {
    fun part1(input: List<String>): Int {
        var prevIndex = 0
        var total = 0
        input.first().toCharArray().forEach { instruction ->
            // r, o, y, g, b, v
            // obbvb
            val instructionIndex = waypoints.indexOf(instruction)
            total += if (prevIndex >= instructionIndex) {
                val prevTrailingCount = waypoints.count() - prevIndex
                instructionIndex + prevTrailingCount
            } else {
                instructionIndex - prevIndex
            }
            prevIndex = instructionIndex
        }
        return total
    }

    fun part2(input: List<String>): Int {
        val instructions = input.first().toCharArray().toMutableList()
        val newList = mutableListOf<Char>()
        waypoints.reversed().forEach { point ->
            val instructionList = instructions.filter { it == point }
            if (point == 'r') {
                newList.addAll(0, instructionList)
            } else {
                newList.addAll(instructionList)
            }
        }
        return part1(listOf(newList.joinToString("")))
    }

    val testInput = readInput("Day${DAY}_test")
    check(part1(testInput) == 16)

    val input = readInput("Day${DAY}")
    part1(input).println()
    part2(input).println()
}

val waypoints = listOf('r', 'o', 'y', 'g', 'b', 'v')
