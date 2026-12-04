fun main() {

    fun part1(input: String): Int {
        var count = 0
        return count
    }


    fun part2(input: String): Int {
        var count = 0
        return count
    }

    val testInput1 = "obbvb" //16
    val testInput2 = "roygbv" //11
    val testInput3 = "vbgyor" //30
    val testInput4 = "vvvvvv" //35
    check(part1(testInput1) == 16)
    check(part1(testInput2) == 11)
    check(part1(testInput3) == 30)
    check(part1(testInput4) == 35)

    val test1 = "rybryb" //32
    val test2 = "vrvbvg" //33
    val test3 = "groovyyoyo" //55
    val test4 = "roygbvroygbvroygbv" //103
    check(part2(test1) == 32)
    check(part2(test2) == 33)
    check(part2(test3) == 55)
    check(part2(test4) == 103)
    val input = readInputAsLines("Day06").first()
    part1(input).println()
    part2(input).println()
}
