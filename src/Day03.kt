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
        var count = 0
        input.forEachIndexed { yIndex, row ->
            row.forEachIndexed { xIndex, char ->
                if (char == '#') {
                    val originPoint = Point(xIndex, yIndex)
                    val possiblePoints = mutableListOf<Point>()
                    (yIndex..input.lastIndex).forEach { nextYIndex ->
                        ((xIndex + 1)..row.lastIndex).forEach { nextXIndex ->
                            val hasMark =
                                input.getOrNull(nextYIndex)?.getOrNull(nextXIndex)?.takeIf { it == '#' } != null
                            if (hasMark) {
                                possiblePoints.add(
                                    Point(nextXIndex, nextYIndex)
                                )
                            }
                        }
                    }
                    possiblePoints.forEach { point2 ->
                        val distanceFromOrigin = Point(point2.x - originPoint.x, point2.y - originPoint.y)
                        // find point3 from point2
                        val point3 = Point(point2.x - distanceFromOrigin.y, point2.y + distanceFromOrigin.x)
                        // find point4 from 3
                        val point4 = Point(point3.x -  distanceFromOrigin.x, point3.y - distanceFromOrigin.y)
                        val hasPoint3 = input.getOrNull(point3.y)?.getOrNull(point3.x)?.takeIf { it == '#' } != null
                        val hasPoint4 = input.getOrNull(point4.y)?.getOrNull(point4.x)?.takeIf { it == '#' } != null
                        if (hasPoint3 && hasPoint4) {
                            count++
                        }
                    }
                }
            }
        }
        return count
    }

    val input = readInput("Day${DAY}")
    part1(input).println()
    part2(input).println()
}
