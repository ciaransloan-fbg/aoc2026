import java.awt.Point
import kotlin.math.abs

private const val DAY = "07"

val shovelRegex = Regex("SHOVEL is between (?<a>[A-Z]+) and (?<b>[A-Z]+)")
val pointRegex = Regex("(?<point>[A-Z]+) is at (?<x>\\d+),(?<y>\\d+)")
val betweenRegex = Regex("(?<point>[A-Z]+) is between (?<a>[A-Z]+) and (?<b>[A-Z]+)")
val directionRegex = Regex("(?<point>[A-Z]+) is (?<x>[+-]\\d+),(?<y>[+-]\\d+) from (?<source>[A-Z]+)")

fun main() {
    val groups = mutableMapOf<String, Point>()

    fun part1(input: List<String>): String {
        val knownPoints = input.mapNotNull(pointRegex::find)
        val betweenPoints = input.mapNotNull(betweenRegex::find)
        val directionPoints = input.mapNotNull(directionRegex::find)
        val shovel = input.firstNotNullOf(shovelRegex::find).let { result ->
            val matches = result.groups
            Pair(matches["a"]!!.value, matches["b"]!!.value)
        }

        fun mapKnownPoints() {
            knownPoints.forEach { result ->
                val matches = result.groups
                val location = matches["point"]!!.value
                val coords = Point(matches["x"]!!.value.toInt(), matches["y"]!!.value.toInt())
                "Found location -> ${location} - ${coords}".println()
                groups[location] = coords
            }
        }

        fun Point.distanceFrom(other: Point): Point {
            return Point(
                (x + other.x) / 2,
                (y + other.y) / 2
            )
        }
        fun mapBetweenPoints() {
            betweenPoints.forEach { result ->
                val matches = result.groups
                val location = matches["point"]!!.value
                if (groups[location] == null) {
                    val pointA = matches["a"]!!.value.let { groups[it] }
                    val pointB = matches["b"]!!.value.let { groups[it] }
                    if (pointA != null && pointB != null) {
                        val point = pointA.distanceFrom(pointB)
                        "Found Between -> ${location} - ${point}".println()
                        groups[location] = point
                    }
                }
            }
        }

        fun mapDirectionPoints() {
            directionPoints.forEach { result ->
                val matches = result.groups
                val location = matches["point"]!!.value
                val source = matches["source"]!!.value.let { groups[it] }
                if (location == "X") {
                    true
                }
                if (source != null) {
                    val point = Point(
                        source.x + matches["x"]!!.value.toInt(),
                        source.y + matches["y"]!!.value.toInt()
                    )
                    "Found Direction -> ${location} - ${point}".println()
                    groups[location] = point
                }
            }
        }

        mapKnownPoints()

        fun hasShovelPoints() = groups[shovel.first] != null && groups[shovel.second] != null

        while (!hasShovelPoints()) {
            mapBetweenPoints()
            mapDirectionPoints()
        }

        "GOT POINTS - ${shovel.first},${shovel.second}".println()
        "${groups[shovel.first]},${groups[shovel.second]}".println()

        val first = groups[shovel.first]!!
        val second = groups[shovel.second]!!

        val point = first.distanceFrom(second)
        return "${point.x},${point.y}"
    }

    fun part2(input: List<String>): String {
        part1(input)
        return groups["X"]!!.let { "${it.x},${it.y}" }
    }

    val testInput = readInput("Day${DAY}_test")
    check(part1(testInput) == "10185,13797")

    val input = readInput("Day${DAY}")
    part1(input).println()
    part2(input).println()
}

sealed interface LocationInstruction {

    data class Coordinates(val point: Point) : LocationInstruction


}