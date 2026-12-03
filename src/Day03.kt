@ExperimentalStdlibApi
fun main() {


    //How many squares can you find in the pattern
    //I remember learning about this but I can't remember it exactly

    fun part1(input: String): Int {
        return 1
    }

    fun part2(input: String): Int {
        return 1
    }

    val testInput1 = """
        #...#
        .....
        .....
        .....
        #...#
    """.trimIndent() //1
    val testInput2 = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
    """.trimIndent() //1
    val testInput3 = """
        .##..
        .##.#
        .....
        #.##.
        ..##.

    """.trimIndent() //2
    val testInput4 = """
        #####
        #####
        #####
        #####
        #####
    """.trimIndent() //30
    val testInput5 = """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
    """.trimIndent() //5
    check(part1(testInput1) == 1)
    check(part1(testInput2) == 1)
    check(part1(testInput3) == 2)
    check(part1(testInput4) == 30)
    check(part1(testInput5) == 5)


    val test1 = "rybryb" //32
    val test2 = "vrvbvg" //33
    val test3 = "groovyyoyo" //55
    val test4 = "roygbvroygbvroygbv" //103
    check(part2(test1) == 32)
    check(part2(test2) == 33)
    check(part2(test3) == 55)
    check(part2(test4) == 103)

    val input = readInput("Day03").first()
    part1(input).println()
    part2(input).println()
}
