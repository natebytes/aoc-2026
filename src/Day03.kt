fun main() {

    fun checkMatchingTrees(forrest: String, topLeft: Pair<Int, Int>, topRight: Pair<Int, Int>): Boolean {
        //The grid has to be a perfect square, so the distance between the top points gives us the target index
        //I guess I didn't need the pair, but I'll keep it in case it's useful for Part2
        val expectedRow = topLeft.first + (topRight.second - topLeft.second)
        val rows = forrest.lines()
        if (rows.size <= expectedRow) return false
        if (rows[expectedRow][topLeft.second] == '#' && rows[expectedRow][topRight.second] == '#') return true
        return false

    }

    //We call this when we find the first tree
    fun foundTree(forrest: String, index: Pair<Int,Int>): Int {
        var count = 0;
        val targetRow = index.first
        //Now we can go to the next tree we find,
        //to find it's possible top right corners
        //Then we check each top right to see if it forms a valid grid
        forrest.lines()[targetRow].withIndex().drop(index.second + 1).forEach { char ->
            if (char.value.equals('#')){
                if (checkMatchingTrees(forrest, index, Pair(targetRow, char.index))) count++
            }
        }
        return count
    }

    //How many squares can you find in the pattern
    //I remember learning about this but I can't remember it exactly

    //This might be the slowest way but it could solve it:
    //We loop through the input and on each cross we find, we start another search for it's square.
    //By going left to right top to bottom, we don't double count squares because we are always starting from the top left corner
    //Then we find it by encoding the rules
    fun part1(input: String): Int {

        var grids = 0
        //Little trick, we can skip over the bottom row because you can't start a grid from the bottom
        input.reader().readLines().dropLast(1).withIndex().forEach { row ->
            //We also can not check the last char for top left
            row.value.dropLast(1).withIndex().forEach { char ->
                if (char.value.equals('#')){
                    grids += foundTree(input, Pair(row.index, char.index))
                }
            }
        }
        return grids
    }

    fun part2(input: String): Int {
        return 1
    }

    val testInput1 = """
        #...#
        .....
        .....
        .....
        #...#""".trimIndent() //1
    val testInput2 = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#""".trimIndent() //1
    val testInput3 = """
        .##..
        .##.#
        .....
        #.##.
        ..##.""".trimIndent() //2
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


//    val test1 = "rybryb" //32
//    val test2 = "vrvbvg" //33
//    val test3 = "groovyyoyo" //55
//    val test4 = "roygbvroygbvroygbv" //103
//    check(part2(test1) == 32)
//    check(part2(test2) == 33)
//    check(part2(test3) == 55)
//    check(part2(test4) == 103)

    println("Problem Results:")
    val input = readInputAsString("Day03")
    part1(input).println()
    part2(input).println()
}
